package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Set;

/* renamed from: X.Bns */
/* loaded from: classes6.dex */
public final class C24939Bns extends C1H4 {
    public FbUserSession A00;
    public C27223Cqs A01;
    public MigColorScheme A02;
    public Set A03;

    private final AnonymousClass271 A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, EnumC25913CJl enumC25913CJl, MigColorScheme migColorScheme, Set set) {
        int i;
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(null, C0RG.A0H, 0, AbstractC165627oS.A0G()), C0RG.A1G, new C22732Aqe(12, interfaceC881248q, this, enumC25913CJl), 2);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        BZV bzvA05 = C25398Bvy.A05(c41681s6);
        bzvA05.A2P(fbUserSession);
        bzvA05.A01.A05 = set.contains(enumC25913CJl);
        bzvA05.A2Q(migColorScheme);
        bzvA05.A2E(true);
        AbstractC165617oR.A1L(bzvA05, new C22732Aqe(13, c2h4A0V, this, enumC25913CJl));
        c2h4A0V.A00(bzvA05.A2N());
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A0P();
        int iOrdinal = enumC25913CJl.ordinal();
        if (iOrdinal == 0) {
            i = 2132033705;
        } else if (iOrdinal != 1) {
            i = 2132033706;
            if (iOrdinal != 2) {
                i = 2132033703;
            }
        } else {
            i = 2132033704;
        }
        c2heA0n.A2h(i);
        c2heA0n.A2U();
        c2heA0n.A2Z();
        c2heA0n.A2m(EnumC49722Gy.A03);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA01);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC22357AkI.A06()), 0, AbstractC165627oS.A0G());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        c2heA05.A11(12.0f);
        c2heA05.A2h(2132033707);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2U();
        c2heA05.A2X();
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s63, c2h4A0V2, c2heA05, 0);
        c2heA0e.A2h(2132033702);
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2U();
        c2heA0e.A2Z();
        AbstractC165627oS.A1G(c2heA0e.A2N(), c41681s62, c2h4A0V2, c2h4A0V);
        EnumC25913CJl enumC25913CJl = EnumC25913CJl.A03;
        Set set = this.A03;
        c2h4A0V.A00(A05(fbUserSession, c2h4A0V, enumC25913CJl, migColorScheme, set));
        c2h4A0V.A00(A05(fbUserSession, c2h4A0V, EnumC25913CJl.A02, migColorScheme, set));
        c2h4A0V.A00(A05(fbUserSession, c2h4A0V, EnumC25913CJl.A04, migColorScheme, set));
        c2h4A0V.A00(A05(fbUserSession, c2h4A0V, EnumC25913CJl.A05, migColorScheme, set));
        C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c41681s62);
        c24068BZpA06.A2R(migColorScheme);
        c24068BZpA06.A0s(12.0f);
        c24068BZpA06.A0r(8.0f);
        c24068BZpA06.A2P(2132033700);
        AbstractC165617oR.A1L(c24068BZpA06, new C29971E3m(13, c2h4A0V, this));
        C25458Bww c25458BwwA2N = c24068BZpA06.A2N();
        C24750yX.A0C(c25458BwwA2N);
        c2h4A0V.A00(c25458BwwA2N);
        C22824AsI c22824AsIA06 = C22824AsI.A06(c41681s62, migColorScheme);
        c22824AsIA06.A0r(12.0f);
        c22824AsIA06.A2Q(2132033701);
        c22824AsIA06.A2M(!set.isEmpty());
        AbstractC165617oR.A1L(c22824AsIA06, new C29971E3m(12, c2h4A0V, this));
        return AbstractC165607oQ.A0Y(c22824AsIA06.A2N(), c41681s6, c2h4A0V, c29xA0L);
    }
}
