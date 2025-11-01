package p000X;

/* renamed from: X.0AQ */
/* loaded from: classes.dex */
public abstract class C0AQ {
    public static C0LZ A00(C0LZ c0lz, C0LO c0lo) {
        C24750yX.A0G(c0lo, 1);
        if (C24750yX.areEqual(c0lz.getKey(), c0lo)) {
            return c0lz;
        }
        return null;
    }

    public static InterfaceC09530Lf A01(C0LZ c0lz, C0LO c0lo) {
        C24750yX.A0G(c0lo, 1);
        boolean zAreEqual = C24750yX.areEqual(c0lz.getKey(), c0lo);
        InterfaceC09530Lf interfaceC09530Lf = c0lz;
        if (zAreEqual) {
            interfaceC09530Lf = C0AR.A00;
        }
        return interfaceC09530Lf;
    }

    public static InterfaceC09530Lf A02(C0LZ c0lz, InterfaceC09530Lf interfaceC09530Lf) {
        C24750yX.A0G(interfaceC09530Lf, 1);
        return interfaceC09530Lf == C0AR.A00 ? c0lz : (InterfaceC09530Lf) interfaceC09530Lf.fold(c0lz, new C18K(1));
    }
}
