DESCRIPTION = "Aesys base packagegroup"
SUMMARY = "Aesys packagegroup - base"

inherit packagegroup

# Add backward support for applications compiled for gemini 2024.x
RDEPENDS:${PN}:append = " icu74 "
RDEPENDS:${PN}:append = " libnetsnmp-40 "

# Add support for U-Boot tools
RDEPENDS:${PN}:append = " u-boot-fw-utils "

# Add support for /etc/network/interfaces-based networking manager
RDEPENDS:${PN}:append = " ifupdown init-ifupdown ifplugd net-tools "

# Add DHCP manager
RDEPENDS:${PN}:append = " dhcpcd dhcpcd-recheck "

# Add firewall
RDEPENDS:${PN}:append = " ufw "

# Add basic utils
RDEPENDS:${PN}:append = " pv alsa-utils alsa-tools openssh-misc sshpass xdelta3 dos2unix debianutils ncurses e2fsprogs e2fsprogs-e2fsck e2fsprogs-mke2fs e2fsprogs-resize2fs parted dosfstools htop ethtool i2c-tools iperf3 util-linux minicom nano devmem2 libgpiod-tools spidev-test nmap tcpdump evtest memtester rsync zip unzip stress-ng strace screen bc curl "

# Request by OS harderning scripts
RDEPENDS:${PN}:append = " dialog iproute2-ss rsyslog cronie "