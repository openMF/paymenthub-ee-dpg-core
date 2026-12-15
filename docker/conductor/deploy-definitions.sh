#!/bin/sh
# Registers task and workflow definitions with the Conductor server (idempotent, safe to re-run).
#
#   /definitions/taskdefs.json  -> POST /api/metadata/taskdefs   (JSON array, create-or-update)
#   /definitions/*.json (rest)  -> PUT  /api/metadata/workflow   (upsert), once per DFSP id;
#                                  every "{{dfspid}}" in the file is replaced by that id.
#
# Env: CONDUCTOR_API (e.g. http://conductor:8080/api), DFSPIDS (comma separated, e.g. gorilla,rhino,lion)
set -eu

API="${CONDUCTOR_API:-http://conductor:8080/api}"
DIR="${DEFINITIONS_DIR:-/definitions}"
DFSPIDS="${DFSPIDS:-gorilla,rhino,lion}"

call() { # method path  (body on stdin)
    curl -fsS --retry 10 --retry-delay 3 --retry-all-errors \
        -X "$1" -H 'Content-Type: application/json' --data-binary @- "$API$2"
    echo
}

if [ -f "$DIR/taskdefs.json" ]; then
    echo "Registering task definitions from taskdefs.json"
    call POST /metadata/taskdefs < "$DIR/taskdefs.json"
fi

for file in "$DIR"/*.json; do
    [ "$(basename "$file")" = "taskdefs.json" ] && continue
    for dfspid in $(echo "$DFSPIDS" | tr ',' ' '); do
        echo "Deploying $(basename "$file") for dfspid '$dfspid'"
        # PUT takes a list of workflow definitions and creates or updates them
        { printf '['; sed "s/{{dfspid}}/$dfspid/g" "$file"; printf ']'; } | call PUT /metadata/workflow
    done
done

echo "Conductor definitions deployed."
