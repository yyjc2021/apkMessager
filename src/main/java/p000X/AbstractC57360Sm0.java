package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Sm0 */
/* loaded from: classes11.dex */
public abstract class AbstractC57360Sm0 {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc) {
        C58699TbB c58699TbB = C58699TbB.A00;
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        int iA0J = AbstractC56225RyY.A0J(c11000Sk);
        UCC uccA01 = TNd.A01(interfaceC10960Sg, ucc);
        UE0 ue0A09 = C11000Sk.A09(c11000Sk);
        Function0 function0 = C58513TKi.A00;
        if (c11000Sk.A06 == null) {
            AbstractC57372SmC.A00();
            throw C0RU.createAndThrow();
        }
        AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
        TNb.A01(interfaceC10960Sg, c58699TbB, ue0A09);
        TNb.A00(interfaceC10960Sg, uccA01);
        Function2 function2 = C58513TKi.A01;
        if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
            AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
        }
        C11000Sk.A0p(c11000Sk, true);
    }
}
