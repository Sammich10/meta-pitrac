require pitrac-image-base.inc

BOOT_MEDIA = "mmc"

IMAGE_BOOT_FILES:append = " cmdline-sd.txt;cmdline.txt"
do_image_wic[depends] += "rpi-cmdline:do_deploy"

ROOTFS_POSTPROCESS_COMMAND:append = " install_target_fstab ;"

install_target_fstab() {
    echo "/dev/mmcblk0p2  /  ext4  defaults,noatime  0  1" >> ${IMAGE_ROOTFS}/etc/fstab
    echo "/dev/mmcblk0p1  /boot/firmware  vfat  defaults,noatime  0  2" >> ${IMAGE_ROOTFS}/etc/fstab
}