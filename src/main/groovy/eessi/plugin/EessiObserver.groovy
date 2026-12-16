/*
 * Copyright 2025, Seqera Labs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package eessi.plugin

import groovy.transform.CompileStatic
import nextflow.Session
import nextflow.processor.TaskHandler
import nextflow.trace.TraceObserver
import nextflow.trace.TraceRecord

@CompileStatic
class EessiObserver implements TraceObserver {

    private Session session
    private String eessiVersion

    EessiObserver(Session session) {
        this.session = session
        // Read version from nextflow.config, defaulting to 2025.06
        this.eessiVersion = (session?.config?.navigate('eessi.version') ?: '2025.06') as String
    }

    @Override
    void onProcessPending(TaskHandler handler, TraceRecord trace) {
        def task = handler.task
        
        String initScript = """\
            export EESSI_SILENT=1
            if [ -f /cvmfs/software.eessi.io/versions/${eessiVersion}/init/lmod/bash ]; then
                source /cvmfs/software.eessi.io/versions/${eessiVersion}/init/lmod/bash
            fi
            export NF_EESSI_VERSION="${eessiVersion}"
            export NF_EESSI_SOFTWARE_PATH="\$EESSI_SOFTWARE_PATH"
            """.stripIndent()

        if (task.config.beforeScript) {
            task.config.beforeScript = "${initScript}\n${task.config.beforeScript}"
        } else {
            task.config.beforeScript = initScript
        }
    }
}
