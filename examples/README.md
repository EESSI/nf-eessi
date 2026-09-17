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

```text
executor >  local (1)
[dd/cf132f] testEessi | 1 of 1 ✔
Loaded Python path:
/cvmfs/software.eessi.io/versions/2023.06/software/linux/x86_64/intel/haswell/software/Python/3.10.8-GCCcore-12.2.0/bin/python3
```
