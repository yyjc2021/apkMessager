package p000X;

import android.content.Context;
import dalvik.system.PathClassLoader;
import java.io.File;

/* renamed from: X.3nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80223nx {
    public static C55292da A01;
    public static C1MD A02;
    public static C1MD A03;
    public static C1MC A04;
    public Object A00;

    static {
        C1MC c1mc = new C1MC("com.qualcomm.qti.Performance");
        A04 = c1mc;
        C1MC.A00(c1mc, new Class[0], false);
        A01 = C1MC.A00(A04, new Class[]{Context.class}, true);
        A02 = A04.A02("perfLockAcquire", Integer.TYPE, int[].class);
        A03 = A04.A02("perfLockRelease", new Class[0]);
    }

    public static boolean A00() {
        return A01.A00 != null;
    }

    public static boolean A01() {
        if (!new File("/system/framework/QPerformance.jar").exists()) {
            return false;
        }
        return A04.A05(new PathClassLoader("/system/framework/QPerformance.jar", ClassLoader.getSystemClassLoader()));
    }
}
