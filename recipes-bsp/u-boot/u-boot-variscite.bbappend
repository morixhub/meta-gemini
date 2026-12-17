FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

# Core patches
SRC_URI += " file://0001-Added-Gemini-UBoot-Env.patch"

# Copy additional stuff to working copy after patching
COPYSOURCE := "${THISDIR}/${PN}"
do_after_patch() {

	# COMMON
	cp "${COPYSOURCE}/include/configs/gemini_env.h" "${S}/include/configs/"

	# AESYS 2328
	cp "${COPYSOURCE}/aesys_2328.dts" "${S}/arch/arm/dts/"
	cp "${COPYSOURCE}/aesys_2328-u-boot.dtsi" "${S}/arch/arm/dts/"
	cp "${COPYSOURCE}/configs/aesys_2328_defconfig" "${S}/configs/"
}

addtask after_patch after do_patch before do_configure

