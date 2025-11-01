package p000X;

import android.os.Process;

/* renamed from: X.0dZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC14420dZ {
    public static final int[] A00 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 8224, 8224, 8224, 8224, 32, 32, 32, 32, 32, 32, 8224, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 8224, 32, 32, 32};

    public static final long[] A01(String str) {
        long[] jArr = {-1, -1, -1, -1, -1, -1};
        AbstractC17930lJ.A01(str, A00, jArr);
        return jArr;
    }

    public static final long A00() {
        return A01(AbstractC10760Rg.A0i("/proc/self/task/", "/stat", Process.myTid()))[4];
    }
}
