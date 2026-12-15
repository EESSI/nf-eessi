# Local plugin registry

The local registry provides discovery metadata for the locally built plugin.
It is needed for testing plugin-specific CLI commands such as `hello`.

Build the plugin from the project root:

```bash
micromamba run -n nf-env ./gradlew assemble
```

If the plugin ZIP changed, refresh its checksum in `plugins.json`:

```bash
micromamba run -n nf-env sha512sum build/distributions/nf-eessi-0.1.0.zip
```

Copy the resulting SHA-512 value into the `sha512sum` field in
`local-registry/plugins.json`.

Serve the repository root from the project directory in a separate terminal:

```bash
micromamba run -n nf-env python3 -m http.server 8765 --bind 127.0.0.1
```

Run the plugin command using the local registry and an isolated Nextflow home:

```bash
micromamba run -n nf-env bash -lc \
	'NXF_PLUGINS_TEST_REPOSITORY=http://127.0.0.1:8765/local-registry/plugins.json \
	 NXF_HOME=$(mktemp -d) \
	 nextflow plugin nf-eessi:hello test-arg'
```

Expected output:

```text
Hello! You gave me these arguments: test-arg
```
