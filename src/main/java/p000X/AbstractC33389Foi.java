package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Foi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33389Foi {
    public static C34041G1k A00(H5E h5e) {
        if (h5e == null) {
            return C34041G1k.A02;
        }
        Boolean bool = h5e.skipBumpThread;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        EnumC32552FPc enumC32552FPc = h5e.threadReadStateEffect;
        EnumC32552FPc enumC32552FPc2 = enumC32552FPc != null ? enumC32552FPc : null;
        C34041G1k c34041G1k = new C34041G1k();
        c34041G1k.A00 = enumC32552FPc2;
        c34041G1k.A01 = zBooleanValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c34041G1k;
    }
}
