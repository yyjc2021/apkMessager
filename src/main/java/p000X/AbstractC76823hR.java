package p000X;

/* renamed from: X.3hR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC76823hR {
    public static C1MC A00;
    public static C1MD A01;
    public static C1MD A02;

    static {
        C1MC c1mc = new C1MC("com.samsung.android.os.SemPerfManager");
        A00 = c1mc;
        Class cls = Boolean.TYPE;
        A01 = c1mc.A02("onScrollEvent", cls);
        A02 = A00.A03("onSmoothScrollEvent", cls);
    }

    public static boolean A00() {
        return A02.A00 != null;
    }

    public static boolean A01() {
        return A00.A05(null);
    }
}
