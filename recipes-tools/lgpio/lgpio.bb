SUMMARY = "Install the lgpio library"

LICENSE = "Unlicense"
LIC_FILES_CHKSUM = "file://UNLICENCE;md5=61287f92700ec1bdf13bc86d8228cd13"

SRC_URI = "http://abyz.me.uk/lg/lg.zip;downloadfilename=lg.zip;unpack=1 \
           file://0001-disable-host-python-install.patch \
          "
SRC_URI[sha256sum] = "bb31c6031b632911a4cbbd1d47ea326f1249b9f9efe1504eca83d1e0ef0394af"

inherit pkgconfig python3-dir

S = "${WORKDIR}/lg"
B = "${S}"

DEPENDS_${PN} = " native-unzip"
DEPENDS += "python3 swig-native"

CFLAGS += " -fPIC"
EXTRA_OEMAKE = " \
        CROSS_PREFIX=aarch64-pitrac-linux- \
        CC="${CC}" \
        CXX="${CXX}" \
        LD="${LD}" \
        AR="${AR}" \
        RANLIB="${RANLIB}" \
        CFLAGS="${CFLAGS}" \
        CXXFLAGS="${CXXFLAGS}" \
        LDFLAGS="${LDFLAGS}" \
        STRIP=true \
        DESTDIR=${D} \
        prefix=/usr \
        "

do_compile:append() {
   cd ${S}/PY_LGPIO
   swig -python lgpio.i
   ${CC} ${CFLAGS} ${CPPFLAGS} ${LDFLAGS} -shared \
       -I${STAGING_INCDIR}/python${PYTHON_BASEVERSION} -I${S} \
       -o _lgpio.so lgpio_wrap.c -L${B} -llgpio
}

do_install() {
    oe_runmake install ${EXTRA_OEMAKE}
   install -d ${D}${PYTHON_SITEPACKAGES_DIR}
   install -m 0644 ${S}/PY_LGPIO/lgpio.py ${S}/PY_RGPIO/rgpio.py ${D}${PYTHON_SITEPACKAGES_DIR}/
   install -m 0755 ${S}/PY_LGPIO/_lgpio.so ${D}${PYTHON_SITEPACKAGES_DIR}/
    rm -rf ${D}/tmp
}

FILES:${PN} += "${mandir}"
PACKAGES =+ "${PN}-py"
FILES:${PN}-py = "${PYTHON_SITEPACKAGES_DIR}/lgpio.py \
                 ${PYTHON_SITEPACKAGES_DIR}/rgpio.py \
                 ${PYTHON_SITEPACKAGES_DIR}/_lgpio.so \
                "
RDEPENDS:${PN}-py = "python3-core python3-io"