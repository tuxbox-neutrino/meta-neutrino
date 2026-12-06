include neutrino-lua-plugins-target-pattern.inc
LICENSE = "BSD-2-Clause-Views"

SRC_NAME = "stb_move"
PR = "r3"

RDEPENDS:${PN}:append = " util-linux-mountpoint"
