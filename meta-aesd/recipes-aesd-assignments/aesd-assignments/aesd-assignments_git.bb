# See https://git.yoctoproject.org/poky/tree/meta/files/common-licenses
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://git@github.com/cu-ecen-aeld/assignments-3-and-later-ahmedwefky.git;protocol=ssh;branch=main"

PV = "1.0+git${SRCPV}"
SRCREV = "277c4f130a6c6c56b8fda9701ea52b15bf777884"

# This sets your staging directory based on WORKDIR, where WORKDIR is defined at 
# https://docs.yoctoproject.org/ref-manual/variables.html?highlight=workdir#term-WORKDIR
# We reference the "server" directory here to build from the "server" directory
# in your assignments repo
S = "${WORKDIR}/git/server"

# Add management of SysV init scripts
inherit update-rc.d
# Tell Yocto the name of the script installed in /etc/init.d
INITSCRIPT_NAME = "aesdsocket-start-stop"
# Configure the script to start and stop with default parameters.
INITSCRIPT_PARAMS = "defaults"

FILES:${PN} += "${bindir}/aesdsocket"
TARGET_LDFLAGS += "-pthread -lrt"

do_configure () {
	:
}

do_compile () {
	rm -f ${S}/aesdsocket
	oe_runmake CC="${CC}" LDFLAGS="${LDFLAGS}"
}

do_install () {
	install -d ${D}${bindir}
	install -m 0755 ${S}/aesdsocket ${D}${bindir}/
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${S}/aesdsocket-start-stop ${D}${sysconfdir}/init.d/aesdsocket-start-stop
}
