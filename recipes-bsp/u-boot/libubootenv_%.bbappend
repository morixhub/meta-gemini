do_install:append() {
    install -d ${D}/${sysconfdir}
    ln -s -r ${D}/initram/fw_env.config ${D}${sysconfdir}/fw_env.config
}

# Do not execute for Aesys 2328, since for that board the fw_env.config is already
# included by recipe u-boot-variscite-env
do_install:append:aesys-2328() {
    rm -f ${D}${sysconfdir}/fw_env.config
}