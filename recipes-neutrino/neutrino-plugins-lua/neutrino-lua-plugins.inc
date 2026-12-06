include ../../recipes-devtools/lua/lua.inc

# The local include above is optional in this layer layout. Keep a stable Lua
# module target path even when that include is not resolved from meta-tuxbox.
LUA_VER ?= "5.1"

# for some common variables, e.g. plugin paths
include ../neutrino/neutrino-common-vars.inc

include neutrino-lua-plugins-source.inc

SECTION = "neutrino-plugin"
MAINTAINER = "tuxbox"
PRE_DESCRIPTION ?= "Neutrino Lua plugin: ${SRC_NAME}"
HOMEPAGE = "https://github.com/tuxbox-neutrino/plugin-scripts-lua.git"
SUMMARY = "${PRE_DESCRIPTION} by ${MAINTAINER}"

RDEPENDS:${PN} = "lua-feedparser lua-expat lua-json luaposix"

# A change to the settings in this file needs a higher PR in
# neutrino-lua-plugins-source.inc and in every recipe that sets its own.
# A value appended to PR here would sort below the number a PR service
# appends: r2.7 is higher than r2.2.0.

do_install:prepend () {
	install -d ${D}${N_LUAPLUGIN_DIR}
	install -d ${D}/share/tuxbox/neutrino
#	ln -sf ${N_LUAPLUGIN_DIR} ${D}/share/tuxbox/neutrino/plugins
}

FILES:${PN} += " \
	/usr \
	/share \
	${N_LUAPLUGIN_DIR} \
"
