package p000X;

/* loaded from: classes9.dex */
public abstract class NHU {
    public static C45036LLe A00(C0L8 c0l8, N2K n2k, NCU ncu, C46905MVr c46905MVr) {
        N0O n0o = n2k.A02;
        M7S m7sA01 = A01(c0l8, n2k.A01, n0o, ncu, c46905MVr);
        NKp.A03(m7sA01);
        C45036LLe c45036LLe = ((NKp) m7sA01).A03;
        N2K.A00(c45036LLe, n0o);
        return c45036LLe;
    }

    public static final M7S A01(C0L8 c0l8, NOo nOo, N0O n0o, NCU ncu, C46905MVr c46905MVr) {
        C24750yX.A0G(ncu, 0);
        AbstractC22363AkO.A1U(c0l8, n0o, c46905MVr, nOo);
        return new M7S(c0l8, nOo, n0o, ncu, c46905MVr, 1);
    }

    public static final M7S A02(NOo nOo, N0O n0o, NCU ncu, C46905MVr c46905MVr) {
        C24750yX.A0J(c46905MVr, nOo);
        return new M7S(C48864NcL.A00, nOo, n0o, ncu, c46905MVr, 0);
    }
}
