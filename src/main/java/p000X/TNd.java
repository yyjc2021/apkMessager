package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TNd {
    @NeverInline
    public static final UCC A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc) {
        if (ucc.A8A(U2E.A00)) {
            return ucc;
        }
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        C11000Sk.A0o(c11000Sk, null, null, 1219399079, 0);
        UCC ucc2 = (UCC) ucc.AVB(UCC.A00, new HTW(interfaceC10960Sg, 0));
        C11000Sk.A0p(c11000Sk, false);
        return ucc2;
    }

    public static final UCC A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc) {
        interfaceC10960Sg.DCf(439770924);
        UCC uccA00 = A00(interfaceC10960Sg, ucc);
        AbstractC56225RyY.A1H(interfaceC10960Sg);
        return uccA00;
    }

    public static final UCC A02(UCC ucc, Function1 function1, Function3 function3) {
        S89 s89 = new S89();
        ((AbstractC57100Sdr) s89).A00 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        s89.A00 = function3;
        return AbstractC56225RyY.A0X(ucc, s89);
    }
}
