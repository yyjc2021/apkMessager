package p000X;

import com.mediatek.powerhalmgr.PowerHalMgr;
import com.mediatek.powerhalmgr.PowerHalMgrFactory;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.2dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55312dc {
    public static C1MC A02;
    public static C1MD A03;
    public static C1MD A04;
    public static C1MD A05;
    public static C1MD A06;
    public static C1MD A07;
    public static C1MD A08;
    public static C1MC A09;
    public final PowerHalMgr A00;
    public final Object A01;

    static {
        C1MC c1mc = new C1MC("com.mediatek.powerhalmgr.PowerHalMgrFactory");
        A09 = c1mc;
        A06 = c1mc.A02("getInstance", new Class[0]);
        A07 = A09.A02("makePowerHalMgr", new Class[0]);
        C1MC c1mc2 = new C1MC("com.mediatek.powerhalmgr.PowerHalMgr");
        A02 = c1mc2;
        Class cls = Integer.TYPE;
        A03 = c1mc2.A02("scnConfig", cls, cls, cls, cls, cls, cls);
        A05 = A02.A02("scnEnable", cls, cls);
        A04 = A02.A02("scnDisable", cls);
        A08 = A02.A02("scnReg", new Class[0]);
    }

    public C55312dc() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (A02.A03) {
            this.A00 = PowerHalMgrFactory.getInstance().makePowerHalMgr();
            return;
        }
        Object[] objArr = new Object[0];
        Method method = A06.A00;
        Object objInvoke = null;
        if (method != null) {
            try {
                objInvoke = method.invoke(null, objArr);
            } catch (Exception unused) {
            }
        }
        Object[] objArr2 = new Object[0];
        Method method2 = A07.A00;
        Object objInvoke2 = null;
        if (method2 != null && objInvoke != null) {
            try {
                objInvoke2 = method2.invoke(objInvoke, objArr2);
            } catch (Exception unused2) {
            }
        }
        this.A01 = objInvoke2;
    }

    public static boolean A00() {
        return A09.A05(null) && A02.A05(null);
    }

    public int A01() {
        PowerHalMgr powerHalMgr = this.A00;
        if (powerHalMgr != null) {
            return powerHalMgr.scnReg();
        }
        return A08.A00(C18N.A1Z(), this.A01);
    }

    public void A02(int i) {
        PowerHalMgr powerHalMgr = this.A00;
        if (powerHalMgr != null) {
            powerHalMgr.scnDisable(i);
            return;
        }
        A04.A00(AnonymousClass001.A1Z(i), this.A01);
    }

    public void A03(int i, int i2) {
        PowerHalMgr powerHalMgr = this.A00;
        if (powerHalMgr != null) {
            powerHalMgr.scnEnable(i, i2);
            return;
        }
        A05.A00(AnonymousClass001.A1a(Integer.valueOf(i), i2), this.A01);
    }

    public void A04(int i, int i2, int i3, int i4) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        PowerHalMgr powerHalMgr = this.A00;
        if (powerHalMgr != null) {
            powerHalMgr.scnConfig(i, i2, i3, i4, 0, 0);
            return;
        }
        C1MD c1md = A03;
        Object obj = this.A01;
        Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), 0, 0};
        Method method = c1md.A00;
        if (method == null || obj == null) {
            return;
        }
        try {
            method.invoke(obj, objArr);
        } catch (Exception unused) {
        }
    }
}
