include neutrino-plugins-ni-env.inc

DESCRIPTION = "Terminal controlled menu manager known as Flexmenu."

DEPENDS += "neutrino-fonts-extra"

PR = "r5"

## Hack: make install is doing strange things, try to fix it here
do_install () {
	install -d ${D}${bindir}
	install -d ${D}${N_PLUGIN_DIR}
	oe_runmake install DESTDIR=${D}

	# The installed user menu is flex_usr.conf; shellexec.conf still
	# includes it under its former name.
	sed -i 's#/flex/flex_user\.conf#/flex/flex_usr.conf#' \
		${D}${N_CONFIG_DIR}/shellexec.conf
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
