
include neutrino-lua-plugins-target-pattern.inc
LICENSE = "BSD-2-Clause-Views"

SUMMARY = "Image-management for flash, backup, restore or move images"
SRC_NAME = "stb_plugins"
PR = "r3"

RDEPENDS:${PN} += " \
			stb-backup \
			stb-flash \
			stb-flash-local \
			stb-move \
			stb-restore \
"
