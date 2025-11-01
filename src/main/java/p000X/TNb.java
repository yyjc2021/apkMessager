package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public abstract class TNb {
    public static void A00(InterfaceC10960Sg interfaceC10960Sg, Object obj) {
        A02(interfaceC10960Sg, obj, C58513TKi.A03);
    }

    public static void A01(InterfaceC10960Sg interfaceC10960Sg, Object obj, Object obj2) {
        A02(interfaceC10960Sg, obj, C58513TKi.A02);
        A02(interfaceC10960Sg, obj2, C58513TKi.A04);
    }

    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, Object obj, Function2 function2) {
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        if (c11000Sk.A0W || !C24750yX.areEqual(C11000Sk.A0G(c11000Sk), obj)) {
            C11000Sk.A0n(c11000Sk, obj);
            interfaceC10960Sg.A8r(obj, function2);
        }
    }
}
