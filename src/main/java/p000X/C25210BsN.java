package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BsN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25210BsN extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("MdsImmersiveProfileComponent");
    public final CS6 A00;
    public final CVD A01;
    public final MigColorScheme A02;

    public C25210BsN(CS6 cs6, CVD cvd, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A02 = migColorScheme;
        this.A01 = cvd;
        this.A00 = cs6;
    }

    public static final C26T A05(InterfaceC881248q interfaceC881248q, C25210BsN c25210BsN, EnumC25883CId enumC25883CId, boolean z) {
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, C18O.A05(EnumC45451zD.A04));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        CVD cvd = c25210BsN.A01;
        String str = cvd.A05;
        AbstractC22356AkH.A1P(c2heA05, str);
        c2heA05.A2n(Ca9.A00(enumC25883CId, C0RG.A00, z));
        MigColorScheme migColorScheme = c25210BsN.A02;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2D(true);
        c2heA05.A2I(true);
        c2heA05.A2L(str);
        c2heA05.A2S();
        if (!z && cvd.A00 == null) {
            c2heA05.A2f(20.0f);
            C24750yX.A0G(enumC25883CId, 0);
            c2heA05.A01.A0B = migColorScheme.CsG(enumC25883CId == EnumC25883CId.A03 ? C29V.A04 : C29V.A0G);
        }
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s6, c2h4A0V, c2heA05, 0);
        String str2 = cvd.A04;
        c2heA0e.A2q(str2);
        c2heA0e.A2W();
        c2heA0e.A2n(Ca9.A00(enumC25883CId, C0RG.A01, z));
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2f(20.0f);
        c2heA0e.A2I(true);
        c2heA0e.A2L(str2);
        c2heA0e.A2S();
        if (!z) {
            C24750yX.A0G(enumC25883CId, 0);
            c2heA0e.A01.A0B = migColorScheme.CsG(enumC25883CId == EnumC25883CId.A03 ? C29V.A04 : C29V.A0G);
            AbstractC93744aC.A1E(c2heA0e, EnumC45451zD.A07);
        }
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        return C2H5.A0E(c41681s6AgU, c2h4A0V, c29xA00);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        return new C81573qV(AbstractC22362AkN.A0E(), new C22476AmG(17, this, AbstractC165637oT.A0G(c479229a.A06.A0C)));
    }
}
