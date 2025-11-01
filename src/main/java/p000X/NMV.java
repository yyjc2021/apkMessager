package p000X;

/* loaded from: classes9.dex */
public abstract class NMV {
    public static final boolean A00(NG9 ng9) {
        C24750yX.A0G(ng9, 0);
        C99424kh c99424kh = ng9.A0D;
        return AbstractC44810L6p.A1T(c99424kh, AbstractC99644l3.A0L) || AbstractC44810L6p.A1T(c99424kh, AbstractC99644l3.A0M);
    }

    public static final boolean A01(NG9 ng9) {
        return AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A0N) && !ng9.A07.A05.A06;
    }

    public static final boolean A02(NG9 ng9) {
        C24750yX.A0G(ng9, 0);
        C48213Mw2 c48213Mw2 = ng9.A07;
        C24750yX.A0G(c48213Mw2, 0);
        return c48213Mw2.A05.A02 == MHL.A03 || ng9.A07.A05.A07;
    }

    public static final boolean A03(NG9 ng9) {
        C24750yX.A0G(ng9, 0);
        C99424kh c99424kh = ng9.A0D;
        boolean zA1T = AbstractC44810L6p.A1T(c99424kh, AbstractC99644l3.A0L);
        C28471Ev c28471Ev = AbstractC99644l3.A0M;
        InterfaceC90164Io interfaceC90164Io = c99424kh.A00;
        return ((!zA1T && !interfaceC90164Io.Ac6(c28471Ev)) || interfaceC90164Io.Ac6(AbstractC99644l3.A0I) || ng9.A07.A05.A06) ? false : true;
    }
}
