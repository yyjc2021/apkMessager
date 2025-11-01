package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bl4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24765Bl4 extends C1H4 {
    public FbUserSession A00;
    public EnumC34141dR A01;
    public UBW A02;
    public UBW A03;
    public MigColorScheme A04;
    public CharSequence A05;
    public CharSequence A06;
    public CharSequence A07;
    public CharSequence A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.STRETCH;
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A04;
        int iAlR = migColorScheme.AlR();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iAlR));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0P = AbstractC165637oT.A0P(null, num, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C29X c29xA0L = AbstractC22363AkO.A0L(AbstractC22362AkN.A0J(c29xA0P, AbstractC22352AkD.A00(enumC45451zD), 0), EnumC45451zD.A05, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        EnumC34141dR enumC34141dR = this.A01;
        if (enumC34141dR != null) {
            C79063lu c79063luA05 = C79053lt.A05(c2h4A0V2.A00);
            c79063luA05.A2R(this.A00);
            c79063luA05.A2Y(migColorScheme);
            c79063luA05.A2S(enumC34141dR);
            c79063luA05.A2L("");
            c79063luA05.A2P();
            AbstractC165617oR.A1J(c79063luA05, enumC45451zD, AnonymousClass277.LEFT);
            AbstractC22353AkE.A1L(c2h4A0V2, c79063luA05);
        }
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C58H c58hA05 = C58G.A05(c41681s63);
        C27552CxL c27552CxL = new C27552CxL();
        String string = this.A08.toString();
        C24750yX.A0G(string, 0);
        c27552CxL.A07 = string;
        c27552CxL.A05 = this.A07.toString();
        c27552CxL.A01 = 5;
        c27552CxL.A00 = 10;
        c27552CxL.A04 = migColorScheme;
        AbstractC22359AkK.A1L(c2h4A0V2, c27552CxL.A00(), c58hA05);
        C58H c58hA052 = C58G.A05(c41681s63);
        DAl dAlA01 = DAl.A01();
        dAlA01.A08(this.A05);
        dAlA01.A07 = migColorScheme;
        C57B c57b = C57A.A09;
        UBW ubw = this.A02;
        if (ubw == null) {
            ubw = UBW.A01;
        }
        dAlA01.A06(c57b.A00(ubw, null));
        c58hA052.A2P(dAlA01.A05());
        c58hA052.A1o(c28u);
        c2h4A0V2.A00(c58hA052.A2N());
        C58H c58hA053 = C58G.A05(c41681s63);
        DAl dAlA012 = DAl.A01();
        dAlA012.A08(this.A06);
        dAlA012.A07 = migColorScheme;
        UBW ubw2 = this.A03;
        if (ubw2 == null) {
            ubw2 = UBW.A01;
        }
        dAlA012.A06(c57b.A00(ubw2, null));
        c58hA053.A2P(dAlA012.A05());
        c58hA053.A1o(c28u);
        c2h4A0V2.A00(c58hA053.A2N());
        return AbstractC22354AkF.A0c(C2H5.A0I(c41681s62, c2h4A0V2, c29xA0L, c28u), c41681s6, c2h4A0V, c29xA0d, c28u);
    }
}
