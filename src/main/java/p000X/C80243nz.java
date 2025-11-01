package p000X;

import dalvik.annotation.optimization.NeverInline;
import org.codeaurora.Performance;

/* renamed from: X.3nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80243nz {
    public static C1MC A02;
    public static C1MD A03;
    public static C1MD A04;
    public final Object A00;
    public final Performance A01;

    static {
        C1MC c1mc = new C1MC("org.codeaurora.Performance");
        A02 = c1mc;
        C1MC.A00(c1mc, new Class[0], false);
        A03 = A02.A02("perfLockAcquire", Integer.TYPE, int[].class);
        A04 = A02.A02("perfLockRelease", new Class[0]);
    }

    public C80243nz() {
        C1MC c1mc = A02;
        if (c1mc.A03) {
            this.A01 = new Performance();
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
        this.A00 = objNewInstance;
    }

    @NeverInline
    public static boolean A00() {
        return A02.A05(null);
    }

    public int A01(int i, int... iArr) {
        Performance performance = this.A01;
        if (performance != null) {
            return performance.perfLockAcquire(i, iArr);
        }
        return A03.A00(new Object[]{Integer.valueOf(i), iArr}, this.A00);
    }

    public void A02() {
        Performance performance = this.A01;
        if (performance != null) {
            performance.perfLockRelease();
            return;
        }
        A04.A00(C18N.A1Z(), this.A00);
    }
}
