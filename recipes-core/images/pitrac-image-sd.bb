require pitrac-image-base.inc

BOOT_MEDIA = "mmc"
CMDLINE_ROOT_PARTITION= "/dev/mmcblk0p2"

ROOTFS_POSTPROCESS_COMMAND:append = " install_target_fstab ;"

install_target_fstab() {
    echo "/dev/mmcblk0p2  /  ext4  defaults,noatime  0  1" >> ${IMAGE_ROOTFS}/etc/fstab
    echo "/dev/mmcblk0p1  /boot/firmware  vfat  defaults,noatime  0  2" >> ${IMAGE_ROOTFS}/etc/fstab
}