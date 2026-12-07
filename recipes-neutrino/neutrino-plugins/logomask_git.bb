include neutrino-plugins-tuxbox-env.inc

DESCRIPTION = "Hide channellogos."

PR = "r3"

# Relax warnings to avoid -Werror breaks
TARGET_CFLAGS:append = " -Wno-shadow -Wno-array-bounds -Wno-unused-parameter -Wno-unused-variable"
