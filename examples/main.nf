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
