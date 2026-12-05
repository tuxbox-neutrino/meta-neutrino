include neutrino-plugins-tuxbox-env.inc

DESCRIPTION = "Plugin for weather data and forecast known as Tuxwetter."

PR = "r3"

DEPENDS += "neutrino-fonts-extra"

# "bindir" will never installed
do_install:prepend () {
	install -d ${D}${bindir}
}
