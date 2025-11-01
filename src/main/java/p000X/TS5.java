package p000X;

import com.hisi.perfhub.PerfHub;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes11.dex */
public final class TS5 {
    public static C1MC A02;
    public static C1MD A03;
    public final PerfHub A00;
    public final Object A01;

    static {
        C1MC c1mc = new C1MC("com.hisi.perfhub.PerfHub");
        A02 = c1mc;
        A03 = c1mc.A02("perfEvent", Integer.TYPE, String.class, int[].class);
    }

    public TS5() {
        C1MC c1mc = A02;
        if (c1mc.A03) {
            this.A00 = new PerfHub();
            return;
        }
        Class cls = c1mc.A01;
        Object objNewInstance = null;
        if (cls != null) {
            try {
                objNewInstance = cls.newInstance();
            } catch (Throwable unused) {
            }
        }
        this.A01 = objNewInstance;
    }

    @NeverInline
    public static boolean A00() {
        return A02.A05(null);
    }

    public int A01(int i, int... iArr) {
        PerfHub perfHub = this.A00;
        if (perfHub != null) {
            return perfHub.perfEvent(i, "", iArr);
        }
        return A03.A00(new Object[]{Integer.valueOf(i), "", iArr}, this.A01);
    }
}
