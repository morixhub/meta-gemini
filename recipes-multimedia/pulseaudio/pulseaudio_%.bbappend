PACKAGECONFIG:append = " systemd "

do_install:append() {

    # Set proper configuration for sampling method and rate
    if [ -f "${D}${sysconfdir}/pulse/daemon.conf" ]; then
        sed -i -e 's|^.*resample-method.*|resample-method = speex-float-1|' ${D}${sysconfdir}/pulse/daemon.conf
        sed -i -e 's|^.*default-sample-rate.*|default-sample-rate = 48000|' ${D}${sysconfdir}/pulse/daemon.conf
        sed -i -e 's|^.*alternate-sample-rate.*|alternate-sample-rate = 48000|' ${D}${sysconfdir}/pulse/daemon.conf
    fi

    # Disable module-suspend-suspend-on-idle (otherwise the audio output gets stuck in some cases)
    # Do it in default profile...
    if [ -f "${D}${sysconfdir}/pulse/default.pa" ]; then
        sed -i -e 's|^.*load-module module-suspend-on-idle.*|#load-module module-suspend-on-idle|' ${D}${sysconfdir}/pulse/default.pa
    fi
    # ...and also if pulseaudio is started as system
    if [ -f "${D}${sysconfdir}/pulse/system.pa" ]; then
        sed -i -e 's|^.*load-module module-suspend-on-idle.*|#load-module module-suspend-on-idle|' ${D}${sysconfdir}/pulse/system.pa
    fi
}
