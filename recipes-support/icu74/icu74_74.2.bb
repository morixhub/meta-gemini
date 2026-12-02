SUMMARY = "Legacy support for ICU 74.2 (backward compatibility for applications compiled for Qt 6.7.x)"
DESCRIPTION = "Adds the ICU 74.2 libraries to the image"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"
PR = "r1"

INSANE_SKIP:${PN} += "already-stripped"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

S = "${UNPACKDIR}"

SRC_URI = " \
    file://libicudata.so.74.2 \
    file://libicui18n.so.74.2 \
    file://libicuio.so.74.2 \
    file://libicutest.so.74.2 \
    file://libicutu.so.74.2 \
    file://libicuuc.so.74.2 \
"

FILES:${PN} += " \
    ${libdir}/libicudata.so.74.2 \
    ${libdir}/libicui18n.so.74.2 \
    ${libdir}/libicuio.so.74.2 \
    ${libdir}/libicutest.so.74.2 \
    ${libdir}/libicutu.so.74.2 \
    ${libdir}/libicuuc.so.74.2 \
"

do_install () {
    install -d ${D}${libdir}

    install -m 0755 ${S}/libicudata.so.74.2 ${D}${libdir}/
    ln -s -f  -r ${D}${libdir}/libicudata.so.74.2 ${D}${libdir}/libicudata.so.74

    install -m 0755 ${S}/libicui18n.so.74.2 ${D}${libdir}/
    ln -s -f -r ${D}${libdir}/libicui18n.so.74.2 ${D}${libdir}/libicui18n.so.74

    install -m 0755 ${S}/libicuio.so.74.2 ${D}${libdir}/
    ln -s -f -r ${D}${libdir}/libicuio.so.74.2 ${D}${libdir}/libicuio.so.74

    install -m 0755 ${S}/libicutest.so.74.2 ${D}${libdir}/
    ln -s -f -r ${D}${libdir}/libicutest.so.74.2 ${D}${libdir}/libicutest.so.74

    install -m 0755 ${S}/libicutu.so.74.2 ${D}${libdir}/
    ln -s -f -r ${D}${libdir}/libicutu.so.74.2 ${D}${libdir}/libicutu.so.74

    install -m 0755 ${S}/libicuuc.so.74.2 ${D}${libdir}/
    ln -s -f -r ${D}${libdir}/libicuuc.so.74.2 ${D}${libdir}/libicuuc.so.74
}
