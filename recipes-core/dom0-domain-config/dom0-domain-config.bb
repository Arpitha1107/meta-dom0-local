SUMMARY = "Xen guest configuration files for Dom0"
LICENSE = "CLOSED"
inherit allarch

SRC_URI = "file://dom1.cfg"

S = "${WORKDIR}"

do_install() {
    install -d ${D}${sysconfdir}/xen
    install -d ${D}${sysconfdir}/xen/auto

    install -m 0644 ${WORKDIR}/dom1.cfg \
        ${D}${sysconfdir}/xen/dom1.cfg

    install -m 0644 ${WORKDIR}/dom1.cfg \
        ${D}${sysconfdir}/xen/auto/dom1.cfg
}

FILES:${PN} += " \
    ${sysconfdir}/xen/dom1.cfg \
    ${sysconfdir}/xen/auto/dom1.cfg \
"
