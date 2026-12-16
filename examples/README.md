# nf-eessi Example

This example demonstrates how to use the `nf-eessi` plugin to automatically initialize the [EESSI](https://www.eessi.io/) environment and load software modules in Nextflow processes.

## Prerequisites

* EESSI CVMFS repository mounted at `/cvmfs/software.eessi.io/`.
* Nextflow installed (version `>= 25.10.0`).
* `nf-eessi` plugin built and installed locally (`./gradlew install`) or published to the plugin registry.

## Files

* [`main.nf`](main.nf): A Nextflow pipeline containing a process that loads the `Python/3.10.8-GCCcore-12.2.0` module from EESSI.
* [`eessi.config`](eessi.config): Configuration enabling `nf-eessi` and specifying the EESSI version.

## Usage

From within this `examples/` directory (or pointing to these files):

```bash
nextflow run main.nf -c eessi.config
```

### Expected Output

If EESSI is available where the task is run, the output should be similar to
```text
Loaded Python path:
/cvmfs/software.eessi.io/versions/2023.06/software/linux/x86_64/intel/haswell/software/Python/3.10.8-GCCcore-12.2.0/bin/python3
- Test for checking nf-eessi environment variables -
NF_EESSI_VERSION=2023.06
NF_EESSI_SOFTWARE_PATH=/cvmfs/software.eessi.io/versions/2025.06/software/linux/aarch64/neoverse_n1

- Test for checking nf-eessi python module for 2025.06 -
Loaded Python path:
/cvmfs/software.eessi.io/versions/2025.06/software/linux/aarch64/neoverse_n1/software/Python/3.13.5-GCCcore-14.3.0/bin/python3
NF_EESSI_VERSION=2023.06
NF_EESSI_SOFTWARE_PATH=/cvmfs/software.eessi.io/versions/2025.06/software/linux/aarch64/neoverse_n1

- Test for checking nf-eessi python module for 2023.06 -
Loaded Python path:
/cvmfs/software.eessi.io/versions/2023.06/software/linux/aarch64/neoverse_n1/software/Python/3.10.8-GCCcore-12.2.0/bin/python3
NF_EESSI_VERSION=2023.06
NF_EESSI_SOFTWARE_PATH=/cvmfs/software.eessi.io/versions/2025.06/software/linux/aarch64/neoverse_n1
```
