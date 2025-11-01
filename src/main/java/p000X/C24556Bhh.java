package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bhh */
/* loaded from: classes6.dex */
public final class C24556Bhh extends C1H4 {
    public FbUserSession A00;
    public BW5 A01;
    public BW6 A02;
    public MigColorScheme A03;
    public InterfaceC36401HRb A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        long jA08 = AbstractC22357AkI.A08();
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA08);
        Integer num2 = C0RG.A00;
        C29X c29xA0J = AbstractC22363AkO.A0J(AbstractC165637oT.A0P(c29xA00, num2, 0), EnumC45451zD.A04, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        long jA0D = AbstractC165627oS.A0D();
        C29X c29xA0S = AbstractC165637oT.A0S(C61682qx.A00(C61682qx.A00(null, num2, 0, jA0D), num, 0, jA0D), num2, C28u.CENTER);
        MigColorScheme migColorScheme = this.A03;
        AbstractC22363AkO.A0w(AbstractC22356AkH.A09(EnumC34131dQ.A2J, c45761zkA0K, migColorScheme), c2h4A0V2.A00, c2h4A0V2, AbstractC22362AkN.A0d(C61692qy.A01(AbstractC22360AkL.A0W(C61692qy.A01(c29xA0S, num2, AbstractC50172Iv.A02(migColorScheme, AbstractC22358AkJ.A01(c2h4A0V2, jA0D) / 2.0f), 2), new ECa(this, 46), 2), C0RG.A01, "android.widget.ImageView", 0), c2h4A0V2, 2132020105, 0), 0);
        c2h4A0V.A00(C2H5.A0d(c41681s62, c2h4A0V2, c29xA0J));
        BZ5 bz5A05 = C25451Bwp.A05(c41681s62);
        bz5A05.A2P(migColorScheme);
        BW5 bw5 = this.A01;
        C25451Bwp c25451Bwp = bz5A05.A01;
        c25451Bwp.A01 = bw5;
        c25451Bwp.A02 = this.A02;
        return AbstractC165617oR.A0H(bz5A05.A2N(), c41681s6, c2h4A0V);
    }
}
