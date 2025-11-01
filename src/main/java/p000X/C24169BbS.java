package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BbS */
/* loaded from: classes6.dex */
public final class C24169BbS extends C1H4 {
    public FbUserSession A00;
    public CZN A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA0R = AbstractC22354AkF.A0R();
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0));
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0S(c29xA0d, num, c28u), C0RG.A08, "ai_studio_list_item_create", 2);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        long jA052 = C18O.A05(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
        long jA053 = C18O.A05(enumC45451zD2);
        long jA054 = C18O.A05(enumC45451zD2);
        Integer num2 = C0RG.A1G;
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29xA01, AbstractC165607oQ.A0s(num2, 0, jA05), 0, jA053), AbstractC165607oQ.A0s(C0RG.A02, 0, jA052), 0, jA054);
        Integer num3 = C0RG.A0C;
        C29X c29xA012 = C61692qy.A01(AbstractC165627oS.A0Y(AbstractC165637oT.A0R(c29xA0K, num3, 2, false), num, C22403Al3.A02(this, c273418wA0R, 19)), num2, C22403Al3.A02(this, c273418wA0R, 20), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C29X c29xA0O = AbstractC22362AkN.A0O(C61692qy.A01(null, num, c28u, 1), AbstractC22352AkD.A00(enumC45451zD2), 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c2h4A0V2.A00);
        c79063luA0f.A2Y(this.A02);
        AbstractC22353AkE.A1P(c79063luA0f, c2h4A0V2, 2132018436);
        c79063luA0f.A2S(EnumC34141dR.A2n);
        c79063luA0f.A2P();
        AbstractC165627oS.A1I(c79063luA0f.A2O(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0O);
        long jA06 = AbstractC22359AkK.A06();
        long jA055 = C18O.A05(enumC45451zD2);
        long jA056 = C18O.A05(enumC45451zD2);
        C29X c29xA0Q = AbstractC165647oU.A0Q(C61682qx.A00(C61682qx.A00(AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0m(0, jA055), 0, jA056), C0RG.A0E, 0, jA06), C0RG.A0F, 0, C18O.A05(enumC45451zD2)), C0RG.A01, num3, 1.0f, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        MigColorScheme migColorScheme = this.A02;
        c2heA05.A2p(migColorScheme);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V3, 2132018436);
        c2heA05.A2d();
        c2heA05.A2g(1);
        c2heA05.A2R();
        c2heA05.A2U();
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A09;
        AbstractC165617oR.A1G(c2heA05, enumC45451zD3);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s63, c2h4A0V3, migColorScheme, c2heA05, 0);
        AbstractC165627oS.A1O(c2heA0Y, AbstractC480029j.A08(c2h4A0V3, 2132018435));
        c2heA0Y.A2g(2);
        c2heA0Y.A2R();
        AbstractC165617oR.A1G(c2heA0Y, enumC45451zD3);
        AbstractC22361AkM.A1E(c41681s62, c2h4A0V3, c2h4A0V, c29xA0Q, c2heA0Y);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA012);
    }
}
