# `nf-eessi` - A Nextflow plugin for EESSI

A Nextflow plugin to seamlessly integrate the [European Environment for Scientific Software Installations (EESSI)](https://www.eessi.io/) with Nextflow pipelines.

## Summary

`nf-eessi` enables Nextflow processes to load scientific software modules directly from the EESSI CVMFS repository (`/cvmfs/software.eessi.io/`) without requiring manual environment initialization in task scripts.

When enabled, the plugin automatically:
- Initializes the EESSI environment (`source /cvmfs/software.eessi.io/versions/<version>/init/lmod/bash`) in each process's `beforeScript` hook.
- Enables native Nextflow `module` directives (e.g. `module 'Python/3.10.8-GCCcore-12.2.0'`) to resolve modules provided by EESSI across all supported Nextflow executors (Local, Slurm, PBS, AWS Batch, etc.).

## Prerequisites

* **Native EESSI Installation**: An active [EESSI native installation](https://www.eessi.io/docs/getting_access/native_installation/) with the CVMFS filesystem mounted at `/cvmfs/software.eessi.io/` on the execution host and compute nodes.
* **Nextflow**: Version `25.10.0` or later.

## Get Started

Enable the plugin and configure EESSI in your `nextflow.config`:

```groovy
plugins {
    id 'nf-eessi@0.1.0'
}

eessi {
    enabled = true
    version = '2023.06' // default: '2025.06'
}
```

## Examples

Define a standard Nextflow process using the `module` directive:

```nextflow
process testEessi {
    module 'EESSI/2023.06', 'Python/3.10.8-GCCcore-12.2.0'

    output:
    stdout

    script:
    '''
    echo "Loaded Python path:"
    which python3
    '''
}

workflow {
    testEessi() | view
}
```

Run the pipeline:

```bash
nextflow run main.nf -c nextflow.config
```

For more details and runnable files, see the [`examples/`](examples/) directory.

## Contributing & Development

For instructions on building, running unit tests, and publishing the plugin, see [DEVELOPMENT.md](DEVELOPMENT.md).

## License

Apache License 2.0. See the [`COPYING`](COPYING) file for details.
