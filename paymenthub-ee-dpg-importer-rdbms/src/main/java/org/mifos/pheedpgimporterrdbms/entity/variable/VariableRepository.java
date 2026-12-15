/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.pheedpgimporterrdbms.entity.variable;

import java.util.List;
import org.springframework.data.repository.CrudRepository;

public interface VariableRepository extends CrudRepository<Variable, String> {

    List<Variable> findByWorkflowInstanceKey(String workflowInstanceKey);

}
