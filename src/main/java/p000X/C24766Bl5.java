package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bl5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24766Bl5 extends C1H4 {
    public FbUserSession A00;
    public C273418w A01;
    public UBW A02;
    public UBW A03;
    public MigColorScheme A04;
    public InterfaceC36401HRb A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        SpannableString spannableString = (SpannableString) C29691Dwk.A00(c479229a, this, AbstractC22352AkD.A1b(c479229a), 32);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        MigColorScheme migColorScheme = this.A04;
        C29X c29xA0d2 = AbstractC165607oQ.A0d(c29xA0d, AbstractC22362AkN.A0m(migColorScheme));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A06;
        InterfaceC36401HRb interfaceC36401HRb = this.A05;
        c2h4A0V.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, interfaceC36401HRb, null, str, null, 0, true, false, false, true));
        C27464CvY c27464CvY = (C27464CvY) C273418w.A0D(this.A01);
        C41681s6 c41681s62 = c2h4A0V.A00;
        DBB dbbA00 = c27464CvY.A00(c41681s62, migColorScheme);
        dbbA00.A0J(this.A03, c41681s62.A0K(2132030869), this.A08);
        dbbA00.A0J(this.A02, c41681s62.A0K(2132030695), this.A07);
        DBB.A07(dbbA00, migColorScheme, spannableString, AbstractC22355AkG.A03(spannableString, 0), D9Y.A00);
        return DBB.A00(c41681s6, c2h4A0V, c29xA0d2, dbbA00);
    }
}
