include neutrino-plugins-tuxbox-env.inc
include neutrino-plugins-shared-include.inc

DESCRIPTION = "Graphical calendar known as Tuxcal."

PR = "r3"

DEPENDS += "neutrino-fonts-extra"

## Hack: make install is doing strange things, try to fix it here
do_install () {
	install -d ${D}${bindir}
	install -d ${D}${N_PLUGIN_DIR}
	oe_runmake install DESTDIR=${D}
}

# Files the user edits; an upgrade must not replace them.
CONFFILES:${PN} += " \
	${N_CONFIG_DIR}/tuxcal/tuxcal.conf \
	${N_CONFIG_DIR}/tuxcal/tuxcal.notify \
"
