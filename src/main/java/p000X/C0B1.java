package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.0B1, reason: invalid class name */
/* loaded from: classes.dex */
public abstract /* synthetic */ class C0B1 {
    public static final InterfaceC880948m A03(C4D0 c4d0, InterfaceC17500kW interfaceC17500kW) {
        return AbstractC42681u7.A02(null, null, new C0O8(null, interfaceC17500kW), c4d0, 3);
    }

    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, Function2 function2, InterfaceC17500kW interfaceC17500kW) {
        int i = AbstractC07300Ae.A00;
        Object objA01 = A01(interfaceC09350Kg, C0B4.A00(C0RG.A00, AbstractC07300Ae.A02(new C0B3(null, function2), interfaceC17500kW), 0));
        return objA01 != C0AY.A02 ? C0Es.A00 : objA01;
    }

    public static final Object A01(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW) {
        Object objCollect = interfaceC17500kW.collect(C0B6.A00, interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }

    public static final Object A02(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW, InterfaceC17470kT interfaceC17470kT) {
        if (interfaceC17470kT instanceof C0B5) {
            throw ((C0B5) interfaceC17470kT).A00;
        }
        Object objCollect = interfaceC17500kW.collect(interfaceC17470kT, interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}
