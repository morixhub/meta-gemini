FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI += "file://term.conf"

FILES:${PN} += "${sysconfdir}/systemd/system/serial-getty@.service.d/term.conf"

# Remove systemd-networkd (we'd rather use /etc/network/interfaces)
PACKAGECONFIG:remove = "networkd"
PACKAGECONFIG:remove = "timesyncd"

do_install:append(){

    # Configure default terminal emulation for serial-getty service
    install -d ${D}${sysconfdir}/systemd/system/serial-getty@.service.d
    install -m 0644 ${UNPACKDIR}/term.conf ${D}${sysconfdir}/systemd/system/serial-getty@.service.d/

    # Configure systemd-resolved for having a bind mount on /data for drop-in files
    install -m 0755 -d ${D}${sysconfdir}/systemd/resolved.conf.d/
    sed -i -e "/^\[Service\]/a ExecStartPre=-/bin/mkdir -m 755 -p /data/etcrw/systemd/resolved.conf.d /etc/systemd/resolved.conf.d" ${D}${systemd_unitdir}/system/systemd-resolved.service
    sed -i -e "/^\[Service\]/a BindPaths=-/data/etcrw/systemd/resolved.conf.d:/etc/systemd/resolved.conf.d" ${D}${systemd_unitdir}/system/systemd-resolved.service

    # Adjust journald.conf for OS hardening purposes
    echo "ForwardToSyslog=yes" >> ${D}${sysconfdir}/systemd/journald.conf
    echo "Compress=yes" >> ${D}${sysconfdir}/systemd/journald.conf
    echo "Storage=persistent" >> ${D}${sysconfdir}/systemd/journald.conf
}

