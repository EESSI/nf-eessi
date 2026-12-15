# Developing nf-eessi

This guide covers building, testing, publishing, and the architecture behind the `nf-eessi` Nextflow plugin.

---

## Architecture & Lifecycle Interception

1. **Uses Native Extension Hooks Instead of Overrides**:
   * It implements `TraceObserver` (`onProcessPending`), which is Nextflow's official event-driven lifecycle API to prepends a shell snippet to `task.config.beforeScript`.

2. **Universal Executor Compatibility**:
   * Because `beforeScript` is natively supported across all Nextflow executors (Local, Slurm, PBS, AWS Batch, Kubernetes, etc.), this single hook works universally without executor-specific code.

3. **Zero Custom DSL Boilerplate for Users**:
   * Users continue writing standard Nextflow code:
     ```nextflow
     process foo {
         module 'Python/3.10.8-GCCcore-12.2.0'
         ...
     }
     ```
   * Nextflow's built-in `nxf_module_load` handles the module loading; the plugin simply ensures the EESSI environment/Lmod is initialized before `nxf_module_load` is called.

---

## Prerequisites

* `micromamba` with the `nf-env` environment configured (or Java 17+ and Nextflow 25.10.0+).
* Access to `/cvmfs/software.eessi.io/` for running end-to-end integration workflows.

## Building and Testing

### Unit Tests

Run the Spock test suite:

```bash
micromamba run -n nf-env ./gradlew test
```

### Build Plugin Distribution

Build the plugin JAR and distribution ZIP:

```bash
micromamba run -n nf-env ./gradlew assemble
```

Artifacts will be generated in `build/distributions/nf-eessi-<version>.zip` and `build/libs/`.

### Local Installation

Install the compiled plugin directly into your local Nextflow plugins cache (`~/.nextflow/plugins`):

```bash
micromamba run -n nf-env ./gradlew install
```

Once installed, Nextflow can use `id 'nf-eessi@<version>'` without contacting an external registry.

## Local Registry Workflow (Optional)

To test remote plugin discovery, downloading, and checksum validation locally:

1. Build the distribution ZIP:
   ```bash
   micromamba run -n nf-env ./gradlew assemble
   ```

2. Compute SHA-512 checksum:
   ```bash
   micromamba run -n nf-env sha512sum build/distributions/nf-eessi-0.1.0.zip
   ```
   Update the `sha512sum` value in `local-registry/plugins.json`.

3. Start the local registry server from the repo root in a separate terminal:
   ```bash
   micromamba run -n nf-env python3 -m http.server 8765 --bind 127.0.0.1
   ```

4. Run Nextflow with an isolated environment pointing to the local registry:
   ```bash
   micromamba run -n nf-env bash -lc \
       'NXF_PLUGINS_TEST_REPOSITORY=http://127.0.0.1:8765/local-registry/plugins.json \
        NXF_HOME=$(mktemp -d) \
        nextflow run examples/main.nf -c examples/eessi.config'
   ```

## Publishing to Nextflow Registry

1. Configure your Nextflow Registry access token in `$HOME/.gradle/gradle.properties`:
   ```properties
   npr.apiKey=YOUR_REGISTRY_ACCESS_TOKEN
   ```

2. Publish the release:
   ```bash
   make release
   ```
