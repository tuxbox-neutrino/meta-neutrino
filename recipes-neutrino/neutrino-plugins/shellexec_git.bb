include neutrino-plugins-tuxbox-env.inc

DESCRIPTION = "Terminal controlled menu manager known as Flexmenu."

DEPENDS += "neutrino-fonts-extra"

PR = "r6"

## Hack: make install is doing strange things, try to fix it here
do_install () {
	install -d ${D}${bindir}
	install -d ${D}${N_PLUGIN_DIR}
	oe_runmake install DESTDIR=${D}
}

FILES:${PN} += " \
	/share \
	/var \
"

# Files the user edits; an upgrade must not replace them.
CONFFILES:${PN} += " \
	${N_CONFIG_DIR}/shellexec.conf \
	${N_DATADIR_VAR}/flex/flex_usr.conf \
"
