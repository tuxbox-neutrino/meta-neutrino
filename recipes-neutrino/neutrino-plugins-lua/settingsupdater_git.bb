SUMMARY = "Neutrino Lua Plugin: Settings Updater"
DESCRIPTION = "Downloads ready-made channel lists and installs them."
HOMEPAGE = "https://github.com/tuxbox-neutrino/plugin-lua-settingsupdater"

# Neutrino's package manager lists the packages of this section as plugins.
SECTION = "neutrino-plugin"

# The plugin's file header carries the two-clause BSD text with the closing
# sentence on views and conclusions. The checksum covers the common text
# of that license, so that an edit of the repository's LICENSE file cannot
# stop a build that follows the head of the branch.
LICENSE = "BSD-2-Clause-Views"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-2-Clause-Views;md5=adacc2c4dd508d9986cfd9465317cd6a"

# Versions come from the repository's tags; the epoch ranks them above
# versions that are plain commit counts.
PE = "1"
PR = "r4"

inherit gitpkgv
PKGV = "${GITPKGVTAG}"

# The background image of the plugin's window comes from the repository of
# the channel lists, at a fixed commit so that its checksum keeps matching.
SRC_URI = " \
	git://github.com/tuxbox-neutrino/plugin-lua-settingsupdater.git;protocol=https;branch=master \
	https://raw.githubusercontent.com/horsti58/lua-data/98e1674ddf3bd62bb3838820c8fb1cba3ed8db86/lua/settingupdater_1.png \
"
SRC_URI[sha256sum] = "f642d48bf0b2e98498ee0fa7cf1a5c3062f5eef601f87a815c8d7a4b65eced93"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

inherit allarch

# for common neutrino paths (plugin dirs, prefix, ...)
include ../neutrino/neutrino-common-vars.inc

# The plugin looks for an update with curl. It fetches the lists with curl
# and unzip, where it uses the Lua module posix, or with git when that way
# is chosen in its menu.
RDEPENDS:${PN} = "curl ca-certificates unzip luaposix git"

do_compile[noexec] = "1"

do_install () {
	oe_runmake \
		DESTDIR=${D} \
		PREFIX=${N_PREFIX}${N_DATADIR}/neutrino \
		PLUGIN_SUBDIR=$(basename ${N_PLUGIN_DIR}) \
		LUAPLUGIN_SUBDIR=$(basename ${N_LUAPLUGIN_DIR}) \
		install

	# The plugin looks for the image next to itself.
	install -m 0644 ${WORKDIR}/settingupdater_1.png ${D}${N_LUAPLUGIN_DIR}/settingsupdater.png
}

FILES:${PN} += " \
	${N_PLUGIN_DIR} \
	${N_LUAPLUGIN_DIR} \
"
