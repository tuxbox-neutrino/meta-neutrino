include neutrino-lua-plugins-target-pattern.inc
LICENSE = "BSD-2-Clause-Views"

SRC_NAME = "stb_backup"
PR = "r4"

RDEPENDS:${PN}:append = " ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', 'systemd', '', d)}"
