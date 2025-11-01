package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import java.util.List;

/* renamed from: X.BkB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24710BkB extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C89744Gn A02;
    public InterfaceC44603KzN A03;
    public C25844CGm A04;
    public String A05;
    public String A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C187438rn(20, c479229a, this));
        List list = this.A04.A06;
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0d(num));
        long jA07 = AbstractC165617oR.A07(AbstractC1732086v.A01(AbstractC480329m.A00(c479229a)));
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num2, 0, jA07);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (list == null) {
            C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V.A00, 0);
            c1071951tA05.A0G();
            c1071951tA05.A1K(2132344938);
            c1071951tA05.A1A(2132344938);
            c1071951tA05.A2O();
            c1071951tA05.A2P(-7829368);
            c1071951tA05.A0D();
            c2h4A0V.A00(c1071951tA05.A01);
        } else {
            C29X c29xA01 = C61692qy.A01(null, num2, c2jgA00.A00(), 2);
            long jA04 = AbstractC480029j.A04(c2h4A0V);
            C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC22362AkN.A0Y(c29xA01, AbstractC165607oQ.A0s(C0RG.A0I, 0, jA04), 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190004)), new C22393Akt(20, c2h4A0V, this), 2);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2GG c2ggA05 = C2GF.A05(c41681s63);
            c2ggA05.A2P(-7829368);
            c2ggA05.A2S(C01892.fb_ic_magnifying_glass_outline_16);
            c2ggA05.A1z(AnonymousClass277.START, C01882._name_removed__res_0x7f190004);
            AbstractC165617oR.A17(c2ggA05, c2h4A0V2);
            C2HE c2heA05 = C2H9.A05(c41681s63, 0);
            c2heA05.A2p(LightColorScheme.A00());
            c2heA05.A2h(2132033507);
            c2heA05.A2W();
            c2heA05.A2V();
            c2heA05.A1P(C01882._name_removed__res_0x7f190004);
            c2heA05.A0q(100.0f);
            AbstractC22359AkK.A1J(c2heA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0W);
            C29X c29xA0M = AbstractC22361AkM.A0M(C61672qw.A00(null, num, 1.0f, 1), AbstractC165607oQ.A0r(0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19001f)), num2, 100.0f, 0);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C2Sd c2SdA05 = C2SV.A05(c41681s64);
            AbstractC22352AkD.A1I(c41681s64);
            C25617BzV c25617BzV = new C25617BzV();
            c25617BzV.A00 = this.A01;
            c25617BzV.A04 = list;
            c25617BzV.A01 = this.A02;
            c25617BzV.A03 = this.A06;
            c25617BzV.A02 = this.A05;
            c2SdA05.A2W(c25617BzV);
            c2SdA05.A2a(true);
            c2SdA05.A0Y(1.0f);
            c2SdA05.A2Y(this.A03);
            AbstractC165627oS.A1I(c2SdA05.A2N(), c41681s62, c2h4A0V3, c2h4A0V, c29xA0M);
        }
        return AbstractC22352AkD.A0V(C2H5.A0C(c41681s6, c2h4A0V, c29xA00), null, c03rArrA1R);
    }
}
