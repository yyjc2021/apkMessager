package p000X;

import android.iawareperf.UniPerf;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.3rN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82063rN {
    public static C1MC A02;
    public static C1MD A03;
    public static C1MD A04;
    public final UniPerf A00;
    public final Object A01;

    static {
        C1MC c1mc = new C1MC("android.iawareperf.UniPerf");
        A02 = c1mc;
        A03 = c1mc.A02("getInstance", new Class[0]);
        A04 = A02.A02("uniPerfEvent", Integer.TYPE, String.class, int[].class);
    }

    public C82063rN() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (A02.A03) {
            this.A00 = UniPerf.getInstance();
            return;
        }
        C1MD c1md = A03;
        Object[] objArrA1Z = C18N.A1Z();
        Method method = c1md.A00;
        Object objInvoke = null;
        if (method != null) {
            try {
                objInvoke = method.invoke(null, objArrA1Z);
            } catch (Exception unused) {
            }
        }
        this.A01 = objInvoke;
    }

    @NeverInline
    public static boolean A00() {
        return A02.A05(null);
    }

    public int A01(int i, int... iArr) {
        UniPerf uniPerf = this.A00;
        if (uniPerf != null) {
            return uniPerf.uniPerfEvent(i, "", iArr);
        }
        return A04.A00(new Object[]{Integer.valueOf(i), "", iArr}, this.A01);
    }
}
