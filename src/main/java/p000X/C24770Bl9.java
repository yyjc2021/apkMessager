package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bl9 */
/* loaded from: classes6.dex */
public final class C24770Bl9 extends C1H4 {
    public FbUserSession A00;
    public C26977Cmf A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public InterfaceC78183kB A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        DAl dAlA01 = DAl.A01();
        dAlA01.A00 = -429677679L;
        boolean z = this.A07;
        DAl.A03(dAlA01, c479229a, z ? 2132019162 : 2132030393);
        boolean z2 = this.A08;
        MigColorScheme migColorScheme = this.A02;
        dAlA01.A05 = D12.A00(migColorScheme, "SHOW_CHANNEL_IN_INBOX_TOGGLE_ID", "", z2);
        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
        anonymousClass572.A03(this.A04);
        dAlA01.A03 = anonymousClass572.A00();
        DAl.A04(dAlA01, this, 152);
        dAlA01.A07 = migColorScheme;
        InterfaceC163557ke interfaceC163557keA05 = dAlA01.A05();
        C24750yX.A0C(interfaceC163557keA05);
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(migColorScheme)), C0RG.A0Y, C22404Al4.A0B(this, 31));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, this.A03, null, AbstractC480029j.A08(c2h4A0V, z ? 2132019162 : 2132030393), null, 0, true, false, false, false), c2h4A0V);
        AbstractC22359AkK.A1L(c2h4A0V, interfaceC163557keA05, C58G.A05(c41681s6A0M));
        C2HE c2heA05 = C2H9.A05(c41681s6A0M, 0);
        c2heA05.A2W();
        c2heA05.A2V();
        c2heA05.A2p(migColorScheme);
        c2heA05.A2l(C29W.A08);
        c2heA05.A0P();
        c2heA05.A2q(AbstractC22356AkH.A0t(c2h4A0V, this.A05, this.A06, z ? 2132019161 : 2132030394));
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y);
    }
}
