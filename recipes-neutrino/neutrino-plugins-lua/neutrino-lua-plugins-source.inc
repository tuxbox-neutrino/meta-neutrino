SRC_DEST_SUFFIX = "src"

SRC_NAME = "${BPN}"

SRC_URI = " \
	git://github.com/tuxbox-neutrino/plugin-scripts-lua.git;protocol=https;branch=master \
"

# A plugin of the collection names its license in its own files, and its
# recipe sets LICENSE to it after including this file. The value here is for
# a plugin that names none. The checksum of the common license text comes
# from the table below.
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=${@d.getVarFlag('PLUGIN_LICENSE_MD5', d.getVar('LICENSE'))}"
PLUGIN_LICENSE_MD5[GPL-2.0-only] = "801f80980d171dd6425610833a22dbe6"
PLUGIN_LICENSE_MD5[GPL-2.0-or-later] = "fed54355545ffd980b814dab4a3b312c"
PLUGIN_LICENSE_MD5[BSD-2-Clause-Views] = "adacc2c4dd508d9986cfd9465317cd6a"
PLUGIN_LICENSE_MD5[MIT] = "0835ade698e0bcf8506ecda2f7b4f302"
PLUGIN_LICENSE_MD5[WTFPL] = "7993e3336259bdb618ad5a1afc872165"

inherit neutrino-migit

# Extract a single plugin from the monorepo via migit.
MIGIT_ENABLED = "1"
MIGIT_SUBDIR = "plugins/${SRC_NAME}"
MIGIT_REPO_NAME = "${SRC_NAME}"

SRCREV = "${AUTOREV}"
PKGV = "${MIGIT_PKGV}"
PR = "r3"

S = "${WORKDIR}/git"
