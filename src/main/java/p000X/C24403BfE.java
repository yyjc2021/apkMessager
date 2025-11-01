package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BfE */
/* loaded from: classes6.dex */
public final class C24403BfE extends C1H4 {
    public FbUserSession A00;
    public B57 A01;
    public MigColorScheme A02;
    public BQR A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29425DsQ.A00);
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29424DsP.A00, new Object[0]);
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        Integer num2 = C0RG.A01;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165647oU.A0Q(AbstractC165637oT.A0R(c29xA0d, num2, 2, true), num, num2, 100.0f, 0), num, C22404Al4.A0B(this, 46));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new C25126Bqt(C61672qw.A00(null, num, 100.0f, 0), migColorScheme, EnumC93924aW.A02, EnumC34121dP.A03, C28260DSg.A00(this, 22), null, AbstractC480029j.A08(c2h4A0V, 2132031146), null, 0, true, false, false, true));
        C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC22355AkG.A0d(num2), num, 100.0f, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A00;
        BQR bqr = this.A03;
        C18O.A1M(fbUserSession, 1, bqr);
        C25170Brb c25170Brb = new C25170Brb();
        c25170Brb.A00 = fbUserSession;
        c25170Brb.A02 = migColorScheme;
        c25170Brb.A05 = true;
        c25170Brb.A03 = bqr;
        c25170Brb.A04 = false;
        c25170Brb.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22358AkJ.A1E(c25170Brb, c41681s62, c2h4A0V2, c2h4A0V, c29xA0M);
        C29X c29xA00 = C61682qx.A00(AbstractC22363AkO.A0J(AbstractC22361AkM.A0M(null, AbstractC22355AkG.A0e(C0RG.A0C, 1), num, 100.0f, 0), EnumC45451zD.A04, 0), C0RG.A07, 0, AbstractC22359AkK.A06());
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s63, false);
        c2heA0o.A2h(2132031145);
        c2heA0o.A2p(this.A02);
        c2heA0o.A2o(C29T.A0B);
        c2heA0o.A2V();
        AbstractC165617oR.A1B(c2heA0o, EnumC45451zD.A03);
        AbstractC93744aC.A1H(c2h4A0V3, c2heA0o);
        C24072BZt c24072BZtA05 = C25503Bxf.A05(c41681s63);
        c24072BZtA05.A2S(this.A02);
        c24072BZtA05.A0q(100.0f);
        c24072BZtA05.A2T("");
        c24072BZtA05.A01.A0I = EnumC25925CJx.A03;
        c24072BZtA05.A1m(c57162hE);
        c24072BZtA05.A01.A0H = new Cs8(EnumC34131dQ.A6g, AbstractC165627oS.A1Y(c2jgA00) ? EnumC45781zm.A02 : EnumC45781zm.A0G, AbstractC480029j.A08(c2h4A0V3, 2132031147), AbstractC165627oS.A1Y(c2jgA00));
        C24072BZt.A08(c24072BZtA05, C29974E3p.A00(this, c2jgA00, 43));
        c24072BZtA05.A01.A06 = AbstractC165607oQ.A0b(C22404Al4.A0B(this, 45));
        AbstractC22359AkK.A1K(C24072BZt.A06(c24072BZtA05), c41681s62, c2h4A0V3, c2h4A0V, c29xA00);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0Y);
    }
}
