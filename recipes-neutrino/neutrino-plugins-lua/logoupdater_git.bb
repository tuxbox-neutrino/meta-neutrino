SUMMARY = "Neutrino Lua Plugin: Logo Updater"
DESCRIPTION = "Standalone logoupdater plugin for channel logo updates."
HOMEPAGE = "https://github.com/tuxbox-neutrino/plugin-lua-logoupdater"

# Neutrino's package manager lists the packages of this section as plugins.
SECTION = "neutrino-plugin"

# The plugin's file header carries the two-clause BSD text with the closing
# sentence on views and conclusions. The checksum covers the common text
# of that license, so that an edit of the repository's LICENSE file cannot
# stop a build that follows the head of the branch.
LICENSE = "BSD-2-Clause-Views"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-2-Clause-Views;md5=adacc2c4dd508d9986cfd9465317cd6a"

# Recipe metadata update (install style migration from makeit to oe_runmake).
PE = "1"
PR = "r8"

inherit gitpkgv
PKGV = "${GITPKGV}"

SRC_URI = "git://github.com/tuxbox-neutrino/plugin-lua-logoupdater.git;protocol=https;branch=master"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

# for common neutrino paths (icons, plugin dirs, etc.)
include ../neutrino/neutrino-common-vars.inc

# The plugin exposes a git download mode in its UI, so git must be present for
# the default-installed package as well as feed installations.
RDEPENDS:${PN} = "lua-feedparser lua-expat lua-json luaposix curl rsync unzip ca-certificates git"

do_compile[noexec] = "1"

do_install () {
	oe_runmake \
		DESTDIR=${D} \
		PREFIX=${N_PREFIX}${N_DATADIR}/neutrino \
		PLUGIN_SUBDIR=$(basename ${N_PLUGIN_DIR}) \
		install
}

FILES:${PN} += " \
	${datadir}/tuxbox/neutrino \
	${N_PLUGIN_DIR} \
"
