include neutrino-plugins-tuxbox-env.inc

DESCRIPTION = "Hide channellogos."

PR = "r4"

SRC_URI += "file://logomask.service"

# Relax warnings to avoid -Werror breaks
TARGET_CFLAGS:append = " -Wno-shadow -Wno-array-bounds -Wno-unused-parameter -Wno-unused-variable"

# The unit starts logomask at boot once key 0 in logoset has enabled it. It
# is installed without the systemd class: the post-install script of that
# class applies the preset of the unit again on every update of the package,
# and with the unit shipped disabled that would switch the autostart off.
do_install:append() {
	if ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', 'true', 'false', d)}; then
		install -d ${D}${systemd_system_unitdir}
		install -m 0644 ${WORKDIR}/logomask.service ${D}${systemd_system_unitdir}/
	fi
}

FILES:${PN} += "${systemd_system_unitdir}/logomask.service"

# A running system reads a new or changed unit file with a reload.
pkg_postinst:${PN}() {
	if [ -z "$D" ] && [ -d /run/systemd/system ]; then
		systemctl daemon-reload
	fi
}

# When the package is removed, not when it is updated, stop the unit and
# take the autostart back. logoset starts logomask outside the unit: end
# such a process as well.
pkg_prerm:${PN}() {
	if [ -z "$D" ] && [ "$1" = "remove" ]; then
		if [ -d /run/systemd/system ]; then
			systemctl stop logomask.service || true
			systemctl disable logomask.service || true
		fi
		killall logomask 2>/dev/null || true
	fi
}
