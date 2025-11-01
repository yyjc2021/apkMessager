package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TId {
    public static final InterfaceC60140UAg A00;

    static {
        U92 u92 = TRh.A01;
        U64 u64 = C58514TKj.A03;
        C58703TbF c58703TbF = new C58703TbF();
        c58703TbF.A00 = u92;
        c58703TbF.A01 = u64;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c58703TbF;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC60140UAg A00(U92 u92, InterfaceC10960Sg interfaceC10960Sg, U64 u64, int i) {
        boolean z;
        Object obj;
        if (C24750yX.areEqual(u92, TRh.A01) && C24750yX.areEqual(u64, C58514TKj.A03)) {
            interfaceC10960Sg.DCf(-1073795767);
            AbstractC56225RyY.A1H(interfaceC10960Sg);
            return A00;
        }
        interfaceC10960Sg.DCf(-1073744896);
        if (((i & 14) ^ 6) <= 4 || !interfaceC10960Sg.AEg(u92)) {
            z = (i & 6) == 4;
        }
        boolean z2 = z | ((((i & 112) ^ 48) > 32 && interfaceC10960Sg.AEg(u64)) || (i & 48) == 32);
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (!z2) {
            obj = objA0G;
            if (objA0G == C10950Sf.A00) {
                C58703TbF c58703TbF = new C58703TbF();
                c58703TbF.A00 = u92;
                c58703TbF.A01 = u64;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C11000Sk.A0n(c11000Sk, c58703TbF);
                obj = c58703TbF;
            }
        }
        C58703TbF c58703TbF2 = (C58703TbF) obj;
        C11000Sk.A0p(c11000Sk, false);
        return c58703TbF2;
    }
}
