# Copy additional stuff to working copy after patching
COPYSOURCE := "${THISDIR}/${PN}"
FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI += " file://0001-Add-Support-For-Audio-TAS2563.patch"
SRC_URI += " file://0002-Fix-TAS2563-Resume.patch"
SRC_URI += " file://Aesys-Kernel-Config-Fragment.cfg"

# Manage kernel configuration fragments
DELTA_KERNEL_DEFCONFIG:append = "Aesys-Kernel-Config-Fragment.cfg"

# Remove the commit ID string from kernel version
SCMVERSION = "n"
LOCAL_VERSION = ""
LINUX_VERSION_EXTENSION = "+gemini-2027.1"

# Ensure proper dependency
DEPENDS += "firmware-imx"

do_after_patch() {

	# AESYS 2328
	cp "${COPYSOURCE}/aesys_2328a.dts" "${S}/arch/arm/boot/dts/nxp/imx/aesys_2328a.dts"
}

do_configure:prepend() {

	# SDMA firmware
	install -d ${S}/firmware/imx/sdma
    install -m 0644 ${STAGING_DIR_HOST}${nonarch_base_libdir}/firmware/imx/sdma/sdma-imx6q.bin ${S}/firmware/imx/sdma/
}

addtask after_patch after do_patch before do_configure