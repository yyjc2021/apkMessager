package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TIb {
    public static final InterfaceC60140UAg A00;

    static {
        U93 u93 = TRh.A05;
        InterfaceC60084U7b interfaceC60084U7b = C58514TKj.A01;
        C58702TbE c58702TbE = new C58702TbE();
        c58702TbE.A00 = u93;
        c58702TbE.A01 = interfaceC60084U7b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c58702TbE;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC60140UAg A00(U93 u93, InterfaceC10960Sg interfaceC10960Sg, InterfaceC60084U7b interfaceC60084U7b, int i) {
        boolean z;
        Object obj;
        if (C24750yX.areEqual(u93, TRh.A05) && C24750yX.areEqual(interfaceC60084U7b, C58514TKj.A01)) {
            interfaceC10960Sg.DCf(-1446569784);
            AbstractC56225RyY.A1H(interfaceC10960Sg);
            return A00;
        }
        interfaceC10960Sg.DCf(-1446515937);
        if (((i & 14) ^ 6) <= 4 || !interfaceC10960Sg.AEg(u93)) {
            z = (i & 6) == 4;
        }
        boolean z2 = z | ((((i & 112) ^ 48) > 32 && interfaceC10960Sg.AEg(interfaceC60084U7b)) || (i & 48) == 32);
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (!z2) {
            obj = objA0G;
            if (objA0G == C10950Sf.A00) {
                C58702TbE c58702TbE = new C58702TbE();
                c58702TbE.A00 = u93;
                c58702TbE.A01 = interfaceC60084U7b;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C11000Sk.A0n(c11000Sk, c58702TbE);
                obj = c58702TbE;
            }
        }
        C58702TbE c58702TbE2 = (C58702TbE) obj;
        C11000Sk.A0p(c11000Sk, false);
        return c58702TbE2;
    }
}
