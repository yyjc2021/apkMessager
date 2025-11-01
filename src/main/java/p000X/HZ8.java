package p000X;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class HZ8 implements InterfaceC44808L6n {
    public final C48M A02 = new C42911uX();
    public final C0WC A01 = AbstractC22352AkD.A10(false);
    public final AtomicBoolean A00 = AbstractC36435HSq.A1K(false);

    /* JADX WARN: Removed duplicated region for block: B:54:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object A00(InterfaceC09350Kg interfaceC09350Kg, Function0 function0, HZ8 hz8) throws Throwable {
        C43304Kcm c43304Kcm;
        C48M c48m;
        if (C43304Kcm.A00(5, interfaceC09350Kg)) {
            c43304Kcm = (C43304Kcm) interfaceC09350Kg;
            int i = c43304Kcm.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43304Kcm.A00 = i - Integer.MIN_VALUE;
            } else {
                c43304Kcm = new C43304Kcm(hz8, interfaceC09350Kg, 5);
            }
        }
        Object obj = c43304Kcm.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c43304Kcm.A00;
        try {
            if (i2 == 0) {
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                if (hz8.A00.get()) {
                    return function0.invoke();
                }
                c48m = hz8.A02;
                c43304Kcm.A01 = hz8;
                c43304Kcm.A02 = function0;
                c43304Kcm.A03 = c48m;
                c43304Kcm.A00 = 1;
                if (c48m.Bej(c43304Kcm) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    c48m = (C48M) c43304Kcm.A02;
                    function0 = (Function0) c43304Kcm.A01;
                    try {
                        C0AX.A01(obj);
                        Object objInvoke = function0.invoke();
                        c48m.DGa(null);
                        return objInvoke;
                    } catch (Throwable th) {
                        th = th;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                c48m = (C48M) c43304Kcm.A03;
                function0 = (Function0) c43304Kcm.A02;
                hz8 = (HZ8) c43304Kcm.A01;
                C0AX.A01(obj);
            }
            C0WC c0wc = hz8.A01;
            HZC hzc = new HZC(1, null);
            c43304Kcm.A01 = function0;
            c43304Kcm.A02 = c48m;
            c43304Kcm.A03 = null;
            c43304Kcm.A00 = 2;
            if (AbstractC12960b4.A00(c43304Kcm, hzc, c0wc) == c0ay) {
                return c0ay;
            }
            Object objInvoke2 = function0.invoke();
            c48m.DGa(null);
            return objInvoke2;
        } catch (Throwable th2) {
            th = th2;
            c48m.DGa(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object A01(InterfaceC09350Kg interfaceC09350Kg, HZ8 hz8) throws Throwable {
        boolean z;
        HZF hzf;
        C48M c48m;
        if (interfaceC09350Kg instanceof HZF) {
            z = ((HZF) interfaceC09350Kg).f2156$t == 1;
        }
        if (z) {
            hzf = (HZF) interfaceC09350Kg;
            int i = hzf.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hzf.A00 = i - Integer.MIN_VALUE;
            } else {
                hzf = new HZF(hz8, interfaceC09350Kg, 1);
            }
        }
        Object obj = hzf.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = hzf.A00;
        try {
            if (i2 == 0) {
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                c48m = hz8.A02;
                hzf.A01 = hz8;
                hzf.A02 = c48m;
                hzf.A00 = 1;
                if (c48m.Bej(hzf) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    c48m = (C48M) hzf.A01;
                    try {
                        if (obj instanceof C0AK) {
                            C0AX.A01(obj);
                        }
                        c48m.DGa(null);
                        return C0Es.A00;
                    } catch (Throwable th) {
                        th = th;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                c48m = (C48M) hzf.A02;
                hz8 = (HZ8) hzf.A01;
                C0AX.A01(obj);
            }
            C0WC c0wc = hz8.A01;
            HZC hzc = new HZC(0, null);
            hzf.A01 = c48m;
            hzf.A02 = null;
            hzf.A00 = 2;
            if (AbstractC12960b4.A00(hzf, hzc, c0wc) == c0ay) {
                return c0ay;
            }
            c48m.DGa(null);
            return C0Es.A00;
        } catch (Throwable th2) {
            th = th2;
            c48m.DGa(null);
            throw th;
        }
    }

    @Override // p000X.InterfaceC55850Rr1
    public Object DLK(InterfaceC09350Kg interfaceC09350Kg) {
        return A01(interfaceC09350Kg, this);
    }

    @Override // p000X.InterfaceC55850Rr1
    public Object DLL(Function0 function0) {
        return AbstractC102924rJ.A00(C0AR.A00, new C36551HYe(function0, this, null, 2));
    }
}
