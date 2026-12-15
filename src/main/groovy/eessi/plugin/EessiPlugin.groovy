package eessi.plugin

import groovy.transform.CompileStatic
import nextflow.plugin.BasePlugin
import org.pf4j.PluginWrapper

/**
 * The nf-eessi plugin entry point.
 */
@CompileStatic
class EessiPlugin extends BasePlugin {

    EessiPlugin(PluginWrapper wrapper) {
        super(wrapper)
    }
}
