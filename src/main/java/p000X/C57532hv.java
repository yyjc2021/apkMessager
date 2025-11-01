package p000X;

import android.content.Context;
import android.util.BoostFramework;
import java.lang.reflect.Constructor;

/* renamed from: X.2hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57532hv {
    public static C1MC A02;
    public static C55292da A03;
    public static C1MD A04;
    public static C1MD A05;
    public final BoostFramework A00;
    public final Object A01;

    static {
        C1MC c1mc = new C1MC("android.util.BoostFramework");
        A02 = c1mc;
        C1MC.A00(c1mc, new Class[0], false);
        A03 = C1MC.A00(A02, new Class[]{Context.class}, true);
        A04 = A02.A02("perfLockAcquire", Integer.TYPE, int[].class);
        A05 = A02.A02("perfLockRelease", new Class[0]);
    }

    public C57532hv(Context context) throws IllegalAccessException, InstantiationException {
        Object objNewInstance;
        C1MC c1mc = A02;
        boolean z = c1mc.A03;
        C55292da c55292da = A03;
        if (z) {
            this.A00 = c55292da.A00 != null ? new BoostFramework(context) : new BoostFramework();
            return;
        }
        Constructor constructor = c55292da.A00;
        if (constructor != null) {
            objNewInstance = null;
            try {
                objNewInstance = constructor.newInstance(context);
            } catch (Throwable unused) {
            }
        } else {
            Class cls = c1mc.A01;
            objNewInstance = null;
            if (cls != null) {
                objNewInstance = cls.newInstance();
            }
        }
        this.A01 = objNewInstance;
    }

    public static boolean A00() {
        return A03.A00 != null;
    }

    public static boolean A01() {
        return A02.A05(null);
    }

    public int A02(int i, int... iArr) {
        BoostFramework boostFramework = this.A00;
        if (boostFramework != null) {
            return boostFramework.perfLockAcquire(i, iArr);
        }
        return A04.A00(new Object[]{Integer.valueOf(i), iArr}, this.A01);
    }

    public void A03() {
        BoostFramework boostFramework = this.A00;
        if (boostFramework != null) {
            boostFramework.perfLockRelease();
            return;
        }
        A05.A00(C18N.A1Z(), this.A01);
    }
}
