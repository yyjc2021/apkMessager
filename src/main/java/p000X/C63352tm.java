package p000X;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.2tm */
/* loaded from: classes2.dex */
public class C63352tm extends C4UZ implements Serializable {
    public static final long serialVersionUID = 2;
    public static final C38421lP A04 = new C38421lP(new C38151ky(null, null, String.class, null, null, null, false), null, new C38381lL(String.class), Collections.emptyList());
    public static final C38421lP A00 = A02(Boolean.TYPE);
    public static final C38421lP A01 = A02(Integer.TYPE);
    public static final C38421lP A02 = A02(Long.TYPE);
    public static final C38421lP A03 = A02(Object.class);

    public static C38421lP A00(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to) {
        if (!abstractC38111ku.A0c() || abstractC38111ku.A0W()) {
            return null;
        }
        Class cls = abstractC38111ku._class;
        if (!C38991mN.A0L(cls)) {
            return null;
        }
        if ((Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls)) && cls.toString().indexOf(36) <= 0) {
            return new C38421lP(abstractC38111ku, abstractC63372to, C83133tJ.A00(abstractC38111ku, abstractC63372to, abstractC63372to), Collections.emptyList());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0053 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C38421lP A01(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to) {
        Class<Boolean> cls;
        Class<Boolean> cls2 = abstractC38111ku._class;
        if (cls2.isPrimitive()) {
            if (cls2 != Integer.TYPE) {
                if (cls2 != Long.TYPE) {
                    cls = Boolean.TYPE;
                    if (cls2 != cls) {
                        return A00;
                    }
                    return null;
                }
                return A02;
            }
            return A01;
        }
        if (!C38991mN.A0L(cls2)) {
            if (AbstractC38141kx.class.isAssignableFrom(cls2)) {
                return new C38421lP(abstractC38111ku, abstractC63372to, new C38381lL(cls2), Collections.emptyList());
            }
            return null;
        }
        if (cls2 == Object.class) {
            return A03;
        }
        if (cls2 == String.class) {
            return A04;
        }
        if (cls2 != Integer.class) {
            if (cls2 != Long.class) {
                cls = Boolean.class;
                if (cls2 != cls) {
                }
            }
            return A02;
        }
        return A01;
    }

    public static C38421lP A02(Class cls) {
        return new C38421lP(new C38151ky(null, null, cls, null, null, null, false), null, new C38381lL(cls), Collections.emptyList());
    }

    public static C61082po A03(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, InterfaceC76043eP interfaceC76043eP, boolean z) {
        AbstractC70093Je c83153tL;
        C38381lL c38381lLA00 = C83133tJ.A00(abstractC38111ku, abstractC63372to, interfaceC76043eP);
        boolean zA0b = abstractC38111ku.A0b();
        AbstractC72673Vr abstractC72673Vr = abstractC63372to._base._accessorNaming;
        if (zA0b) {
            c83153tL = abstractC72673Vr.A00(abstractC63372to, c38381lLA00);
        } else {
            C38341lH c38341lH = (C38341lH) abstractC72673Vr;
            c83153tL = new C83153tL(abstractC63372to, c38381lLA00, c38341lH._setterPrefix, c38341lH._getterPrefix, c38341lH._isGetterPrefix);
        }
        return new C61082po(abstractC38111ku, abstractC63372to, c83153tL, c38381lLA00, z);
    }

    @Override // p000X.C4UZ
    /* renamed from: A06 */
    public C38421lP A04(C38921mD c38921mD, AbstractC38111ku abstractC38111ku, InterfaceC76043eP interfaceC76043eP) {
        C38421lP c38421lPA01 = A01(abstractC38111ku, c38921mD);
        if (c38421lPA01 != null) {
            return c38421lPA01;
        }
        C38421lP c38421lPA00 = A00(abstractC38111ku, c38921mD);
        return c38421lPA00 == null ? new C38421lP(A03(abstractC38111ku, c38921mD, interfaceC76043eP, false)) : c38421lPA00;
    }

    @Override // p000X.C4UZ
    /* renamed from: A07 */
    public C38421lP A05(AbstractC38111ku abstractC38111ku, C38791m0 c38791m0, InterfaceC76043eP interfaceC76043eP) {
        C38421lP c38421lPA01 = A01(abstractC38111ku, c38791m0);
        if (c38421lPA01 != null) {
            return c38421lPA01;
        }
        C38421lP c38421lPA00 = A00(abstractC38111ku, c38791m0);
        return c38421lPA00 == null ? new C38421lP(A03(abstractC38111ku, c38791m0, interfaceC76043eP, true)) : c38421lPA00;
    }

    public C38421lP A08(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, InterfaceC76043eP interfaceC76043eP) {
        C38421lP c38421lPA01 = A01(abstractC38111ku, abstractC63372to);
        if (c38421lPA01 == null) {
            return new C38421lP(abstractC38111ku, abstractC63372to, (abstractC38111ku.A0W() && abstractC63372to.AUU(abstractC38111ku._class) == null) ? new C38381lL(abstractC38111ku._class) : C83133tJ.A02(new C83133tJ(abstractC38111ku, abstractC63372to, interfaceC76043eP)), Collections.emptyList());
        }
        return c38421lPA01;
    }
}
