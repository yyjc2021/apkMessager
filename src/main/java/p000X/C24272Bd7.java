package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bd7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24272Bd7 extends C1H4 {
    public FbUserSession A00;
    public String A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA00;
        EnumC49622Gn enumC49622Gn;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66204);
        AbstractC29061Hl.A06(this.A00, 67894);
        boolean z = this.A02;
        C29Y c29y = C29X.A02;
        long jA0G = AbstractC165627oS.A0G();
        if (z) {
            c29xA00 = AbstractC22362AkN.A0Q(AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, AbstractC165617oR.A06()), 0, jA0G), 4.0d, 0);
            enumC49622Gn = EnumC49622Gn.FLEX_START;
        } else {
            c29xA00 = C61682qx.A00(null, C0RG.A03, 0, jA0G);
            enumC49622Gn = EnumC49622Gn.CENTER;
        }
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (C18N.A1X(C1CO.A08(), 36313544762334517L)) {
            AbstractC165627oS.A1H(new IRE(SY2.A0f, EnumC40079Izt.SIZE_16, EnumC40081Izv.FILLED, EnumC41571rt.A1K, null), c41681s6, AbstractC165627oS.A0V(c41681s6), c2h4A0V, AbstractC22362AkN.A0O(AbstractC165637oT.A0S(AbstractC120875mq.A00(AbstractC165637oT.A0J(null, 16.0d, 0), 0.5f), C0RG.A00, c28u), this.A02 ? 8 : 0, 0));
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        String str = this.A01;
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s62, str, false);
        c2heA0i.A2o(z ? C29T.A03 : C29T.A0D);
        c2heA0i.A2n(z ? C29V.A0B : C29V.A09);
        c2heA0i.A2p(migColorSchemeA0d);
        c2heA0i.A2D(true);
        c2heA0i.A2L(str);
        c2heA0i.A0u(z ? 0.0f : 8.0f);
        c2heA0i.A0x(4.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0i);
        return C2H5.A0n(c41681s6, c2h4A0V, c29xA00, enumC49622Gn);
    }
}
