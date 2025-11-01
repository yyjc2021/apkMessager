package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.common.base.Preconditions;

/* renamed from: X.Qh6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53840Qh6 {
    public static final byte[] A02 = A01("ff4c000215");
    public static final byte[] A00 = A01("16aafe");
    public static final byte[] A01 = A01("17ffab01");

    public static void A00(Context context) throws C52305PkK {
        PackageManager packageManager = context.getPackageManager();
        Preconditions.checkNotNull(packageManager);
        if (!packageManager.hasSystemFeature("android.hardware.bluetooth")) {
            throw new C52305PkK(EnumC52186Per.BLUETOOTH_NOT_SUPPORTED);
        }
        PackageManager packageManager2 = context.getPackageManager();
        Preconditions.checkNotNull(packageManager2);
        if (!packageManager2.hasSystemFeature("android.hardware.bluetooth_le")) {
            throw new C52305PkK(EnumC52186Per.BLE_NOT_SUPPORTED);
        }
        if (C5VI.A00()) {
            if (context.checkCallingOrSelfPermission("android.permission.BLUETOOTH_ADVERTISE") != 0 || context.checkCallingOrSelfPermission("android.permission.BLUETOOTH_SCAN") != 0) {
                throw new C52305PkK(EnumC52186Per.BLUETOOTH_PERMISSION_DENIED);
            }
        } else if (context.checkCallingOrSelfPermission(AbstractC36434HSp.A00(93)) != 0 || context.checkCallingOrSelfPermission("android.permission.BLUETOOTH_ADMIN") != 0) {
            throw new C52305PkK(EnumC52186Per.BLUETOOTH_PERMISSION_DENIED);
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        String strA00 = AnonymousClass000.A00(38);
        if (i >= 26) {
            if (context.checkCallingOrSelfPermission(strA00) != 0) {
                throw new C52305PkK(EnumC52186Per.LOCATION_PERMISSION_DENIED);
            }
        } else if (context.checkCallingOrSelfPermission(AnonymousClass000.A00(13)) != 0 && context.checkCallingOrSelfPermission(strA00) != 0) {
            throw new C52305PkK(EnumC52186Per.LOCATION_PERMISSION_DENIED);
        }
    }

    public static byte[] A01(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw AnonymousClass001.A0L("Unable to convert hexString since length is not even sized");
        }
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }
}
