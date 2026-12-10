do_deploy:append() {
    for entry in "sd:/dev/mmcblk0p2" "usb:/dev/sda2"; do
        name="${entry%%:*}"
        root="${entry#*:}"
        awk -v root="$root" '{
            for (i = 1; i <= NF; i++) {
                if ($i ~ /^root=/) {
                    $i = "root=" root
                    count++
                }
            }
            print
        } END {
            if (count != 1) exit 1
        }' "${WORKDIR}/cmdline.txt" > "${DEPLOYDIR}/cmdline-$name.txt" \
            || bbfatal "Expected exactly one root= argument in cmdline.txt"
    done
}