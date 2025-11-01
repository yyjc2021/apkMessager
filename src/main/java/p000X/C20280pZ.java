package p000X;

import android.os.Environment;
import android.os.StatFs;

/* renamed from: X.0pZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20280pZ {
    public static long A00 = 1;

    public static synchronized long A01() {
        long jA03;
        jA03 = A00;
        if (jA03 == 1) {
            jA03 = A03(new StatFs(Environment.getDataDirectory().getPath()));
            A00 = jA03;
        }
        return jA03;
    }

    public static long A00() {
        return Math.max(0L, A02(new StatFs(Environment.getDataDirectory().getPath())));
    }

    public static long A02(StatFs statFs) {
        return statFs.getAvailableBytes();
    }

    public static long A03(StatFs statFs) {
        return statFs.getTotalBytes();
    }
}
