include neutrino-plugins-ni-env.inc

DESCRIPTION = "STP-Update"

PR = "r3"

# Relax warnings to avoid -Werror breaks
TARGET_CFLAGS:append = " -Wno-format-security -Wno-format-overflow -Wno-sign-compare -Wno-pointer-sign"

SRC_URI += " \
    file://0001-format-security.patch \
"

# File the user edits; an upgrade must not replace it.
CONFFILES:${PN} += "${sysconfdir}/stbup.conf"
