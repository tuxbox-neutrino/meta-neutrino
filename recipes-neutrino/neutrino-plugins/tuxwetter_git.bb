include neutrino-plugins-tuxbox-env.inc

DESCRIPTION = "Plugin for weather data and forecast known as Tuxwetter."

PR = "r3"

DEPENDS += "neutrino-fonts-extra"

# "bindir" will never installed
do_install:prepend () {
	install -d ${D}${bindir}
}

# Files the user edits; an upgrade must not replace them.
CONFFILES:${PN} += " \
	${N_CONFIG_DIR}/tuxwetter/tuxwetter.conf \
	${N_CONFIG_DIR}/tuxwetter/tuxwetter.mcfg \
	${N_CONFIG_DIR}/tuxwetter/convert.list \
"
