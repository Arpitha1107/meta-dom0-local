FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"
SRC_URI:append = " file://xen-grant.scc"
KERNEL_FEATURES:append = " xen-grant.scc"
