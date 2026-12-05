include neutrino-plugins-ni-env.inc

DESCRIPTION = "Start or stop collect of EPG-data."

PLUGIN_NAME = "EPGscan"

PR = "r3"

SUB_PATH = "scripts-sh/plugins/${PLUGIN_NAME}"

# File the user edits; an upgrade must not replace it.
CONFFILES:${PN} += "${N_CONFIG_DIR}/EPGscan.conf"
