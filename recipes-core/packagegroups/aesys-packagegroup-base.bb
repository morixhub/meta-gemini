DESCRIPTION = "Aesys base packagegroup"
SUMMARY = "Aesys packagegroup - base"

inherit packagegroup

# Add backward support for applications compiled for gemini 2024.x
# ATTENTION: add exceptions for aesys-2328 (since that board was not available in 2024.x)
EXTRA_GEMINI_2024x_RDEPENDS = "icu74 libnetsnmp-40"
EXTRA_GEMINI_2024x_RDEPENDS:aesys-2328 = ""
RDEPENDS:${PN}:append = " ${EXTRA_GEMINI_2024x_RDEPENDS} "

# Add support for U-Boot tools
RDEPENDS:${PN}:append = " u-boot-fw-utils "

# Add support for /etc/network/interfaces-based networking manager
NETSUPPORT_TOOLS = "ifupdown init-ifupdown ifplugd net-tools"
NETSUPPORT_TOOLS:aesys-2328 = ""
RDEPENDS:${PN}:append = " ${NETSUPPORT_TOOLS} "

# Add DHCP manager
RDEPENDS:${PN}:append = " dhcpcd dhcpcd-recheck "

# Add firewall
FIREWALL_TOOLS = "ufw"
FIREWALL_TOOLS:aesys-2328 = ""
RDEPENDS:${PN}:append = " ${FIREWALL_TOOLS} "

# Add basic utils
RDEPENDS:${PN}:append = " pv alsa-utils alsa-tools openssh-misc sshpass xdelta3 dos2unix debianutils ncurses e2fsprogs e2fsprogs-e2fsck e2fsprogs-mke2fs e2fsprogs-resize2fs parted dosfstools htop ethtool i2c-tools iperf3 util-linux minicom nano devmem2 libgpiod-tools spidev-test nmap tcpdump evtest memtester rsync zip unzip stress-ng strace screen bc curl "

# Request by OS harderning scripts
RDEPENDS:${PN}:append = " dialog iproute2-ss rsyslog cronie "