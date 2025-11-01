package p000X;

import android.content.Context;
import com.mediatek.perfservice.PerfServiceWrapper;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.2dY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55272dY {
    public static C1MC A02;
    public static C55292da A03;
    public static C1MD A04;
    public static C1MD A05;
    public static C1MD A06;
    public static C1MD A07;
    public final PerfServiceWrapper A00;
    public final Object A01;

    static {
        C1MC c1mc = new C1MC("com.mediatek.perfservice.PerfServiceWrapper");
        A02 = c1mc;
        A03 = C1MC.A00(c1mc, new Class[]{Context.class}, false);
        C1MC c1mc2 = A02;
        Class cls = Integer.TYPE;
        A05 = c1mc2.A02("userEnable", cls);
        A04 = A02.A02("userDisable", cls);
        A07 = A02.A02("userReg", cls, cls);
        A06 = A02.A03("userRegBigLittle", cls, cls, cls, cls);
    }

    public C55272dY() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (A02.A03) {
            this.A00 = new PerfServiceWrapper((Context) null);
            return;
        }
        Object[] objArr = {null};
        Constructor constructor = A03.A00;
        Object objNewInstance = null;
        if (constructor != null) {
            try {
                objNewInstance = constructor.newInstance(objArr);
            } catch (Exception unused) {
            }
        }
        this.A01 = objNewInstance;
    }

    @NeverInline
    public static boolean A00() {
        return A06.A00 != null;
    }

    public static boolean A01() {
        return A02.A05(null);
    }

    public int A02(int i, int i2) {
        PerfServiceWrapper perfServiceWrapper = this.A00;
        if (perfServiceWrapper != null) {
            return perfServiceWrapper.userReg(i, i2);
        }
        return A07.A00(AnonymousClass001.A1a(Integer.valueOf(i), i2), this.A01);
    }

    public int A03(int i, int i2, int i3, int i4) {
        PerfServiceWrapper perfServiceWrapper = this.A00;
        if (perfServiceWrapper != null) {
            return perfServiceWrapper.userRegBigLittle(i, i2, i3, i4);
        }
        return A06.A00(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}, this.A01);
    }

    public void A04(int i) {
        PerfServiceWrapper perfServiceWrapper = this.A00;
        if (perfServiceWrapper != null) {
            perfServiceWrapper.userDisable(i);
            return;
        }
        A04.A00(AnonymousClass001.A1Z(i), this.A01);
    }

    public void A05(int i) {
        PerfServiceWrapper perfServiceWrapper = this.A00;
        if (perfServiceWrapper != null) {
            perfServiceWrapper.userEnable(i);
            return;
        }
        A05.A00(AnonymousClass001.A1Z(i), this.A01);
    }
}
