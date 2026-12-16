package eessi.plugin

import groovy.transform.CompileStatic
import nextflow.config.spec.ConfigOption
import nextflow.config.spec.ConfigScope
import nextflow.config.spec.ScopeName
import nextflow.script.dsl.Description

/**
 * Configuration scope for the nf-eessi plugin.
 */
@ScopeName('eessi')
@Description('Configuration options for the nf-eessi plugin.')
@CompileStatic
class EessiConfig implements ConfigScope {

    @ConfigOption
    @Description('Enable or disable EESSI environment initialization.')
    final boolean enabled

    @ConfigOption
    @Description('EESSI software stack version to initialize (default: 2025.06).')
    final String version

    EessiConfig() {
        this.enabled = true
        this.version = '2025.06'
    }

    EessiConfig(Map opts) {
        this.enabled = opts?.enabled != null ? opts.enabled as boolean : true
        this.version = (opts?.version ?: '2025.06') as String
    }
}
