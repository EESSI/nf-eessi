process testNfEessi {
    output:
    stdout

    script:
    '''
    echo "- Test for checking nf-eessi environment variables -"
    echo NF_EESSI_VERSION="$NF_EESSI_VERSION"
    echo NF_EESSI_SOFTWARE_PATH="$NF_EESSI_SOFTWARE_PATH"
    '''
}

process testEessi2023 {
    module 'EESSI/2026.06', 'Python/3.14.2-GCCcore-15.2.0'

    output:
    stdout

    script:
    '''
    echo "- Test for checking nf-eessi python module for 2026.06 -"
    echo "Loaded Python path:"
    which python3
    echo NF_EESSI_VERSION="$NF_EESSI_VERSION"
    echo NF_EESSI_SOFTWARE_PATH="$NF_EESSI_SOFTWARE_PATH"
    '''
}

process testEessi2025 {
    module 'EESSI/2025.06', 'Python/3.13.5-GCCcore-14.3.0'

    output:
    stdout

    script:
    '''
    echo "- Test for checking nf-eessi python module for 2025.06 -"
    echo "Loaded Python path:"
    which python3
    echo NF_EESSI_VERSION="$NF_EESSI_VERSION"
    echo NF_EESSI_SOFTWARE_PATH="$NF_EESSI_SOFTWARE_PATH"
    '''
}

workflow {
    testNfEessi() | view
    testEessi2023() | view
    testEessi2025() | view
}
