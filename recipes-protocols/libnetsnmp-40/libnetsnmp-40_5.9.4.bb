SUMMARY = "Legacy support for libnetsnmp 40 (backward compatibility for applications compiled against netsnmp 5.9.4)"
DESCRIPTION = "Adds the netsnmp 40 libraries to the image"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"
PR = "r1"

INSANE_SKIP:${PN} += "already-stripped"

RDEPENDS:libnetsnmp-40 += "libcrypto libpci"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

S = "${UNPACKDIR}"

SRC_URI = " \
    file://libnetsnmp.so.40.2.1 \
    file://libnetsnmpagent.so.40.2.1 \
    file://libnetsnmphelpers.so.40.2.1 \
    file://libnetsnmpmibs.so.40.2.1 \
    file://libnetsnmptrapd.so.40.2.1 \
"

FILES:${PN} += " \
    ${libdir}/libnetsnmp.so.40.2.1 \
    ${libdir}/libnetsnmpagent.so.40.2.1 \
    ${libdir}/libnetsnmphelpers.so.40.2.1 \
    ${libdir}/libnetsnmpmibs.so.40.2.1 \
    ${libdir}/libnetsnmptrapd.so.40.2.1 \
"

do_install () {
    install -d ${D}${libdir}

    install -m 0755 ${S}/libnetsnmp.so.40.2.1 ${D}${libdir}/
    ln -s -f -r ${D}${libdir}/libnetsnmp.so.40.2.1 ${D}${libdir}/libnetsnmp.so.40
    ln -s -f -r ${D}${libdir}/libnetsnmp.so.40.2.1 ${D}${libdir}/libnetsnmp.so

    install -m 0755 ${S}/libnetsnmpagent.so.40.2.1 ${D}${libdir}/
    ln -s -f -r ${D}${libdir}/libnetsnmpagent.so.40.2.1 ${D}${libdir}/libnetsnmpagent.so.40
    ln -s -f -r ${D}${libdir}/libnetsnmpagent.so.40.2.1 ${D}${libdir}/libnetsnmpagent.so

    install -m 0755 ${S}/libnetsnmphelpers.so.40.2.1 ${D}${libdir}/
    ln -s -f -r ${D}${libdir}/libnetsnmphelpers.so.40.2.1 ${D}${libdir}/libnetsnmphelpers.so.40
    ln -s -f -r ${D}${libdir}/libnetsnmphelpers.so.40.2.1 ${D}${libdir}/libnetsnmphelpers.so

    install -m 0755 ${S}/libnetsnmpmibs.so.40.2.1 ${D}${libdir}/
    ln -s -f -r ${D}${libdir}/libnetsnmpmibs.so.40.2.1 ${D}${libdir}/libnetsnmpmibs.so.40
    ln -s -f -r ${D}${libdir}/libnetsnmpmibs.so.40.2.1 ${D}${libdir}/libnetsnmpmibs.so

    install -m 0755 ${S}/libnetsnmptrapd.so.40.2.1 ${D}${libdir}/
    ln -s -f -r ${D}${libdir}/libnetsnmptrapd.so.40.2.1 ${D}${libdir}/libnetsnmptrapd.so.40
    ln -s -f -r ${D}${libdir}/libnetsnmptrapd.so.40.2.1 ${D}${libdir}/libnetsnmptrapd.so
}
