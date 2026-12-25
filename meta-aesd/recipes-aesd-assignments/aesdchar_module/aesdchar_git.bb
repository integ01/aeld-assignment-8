# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# WARNING: the following LICENSE and LIC_FILES_CHKSUM values are best guesses - it is
# your responsibility to verify that the values are complete and correct.
#
# The following license files were not able to be identified and are
# represented as "Unknown" below, you will need to check them yourself:
#   LICENSE
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"




SRC_URI = "git://git@github.com/integ01/aeld-assignment-7.git;protocol=ssh;branch=kernel-6.18-updates"
SRC_URI[sha256sum] = "4dba36dc72296105c8d91c908b6e8efed85b934028c7424bfdfec4012141239e"


# Modify these as desired
PV = "1.0+git"
SRCREV = "25b603bf7355104ffffab4db1f48d5c8f1ee48b0"

inherit module

#EXTRA_OEMAKE:append:task-install = " -C ${STAGING_KERNEL_DIR} M=${S}"
#Cluade fix:
#RPROVIDES:${PN} += "kernel-module-scull kernel-module-faulty kernel-module-hello"
#KERNEL_MODULE_AUTOLOAD += "scull faulty"
EXTRA_OEMAKE += " -C ${STAGING_KERNEL_DIR} M=${S}/aesd-char-driver"


# Unable to find means of passing kernel path into install makefile - if kernel path is hardcoded you will need to patch the makefile. Note that the variable KERNEL_SRC will be passed in as the kernel source path.
SRC_URI += "file://aesdchar_start_stop"

inherit update-rc.d
INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "aesdchar_start_stop"
INITSCRIPT_PARAMS:${PN} = "defaults 96"

FILES:${PN} += "${sysconfdir}/init.d/aesdchar_start_stop"

do_install:append () {
        install -d ${D}${sysconfdir}/init.d
        install -m 0755 ${UNPACKDIR}/aesdchar_start_stop ${D}${sysconfdir}/init.d/
}


