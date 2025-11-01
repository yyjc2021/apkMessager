package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bqt */
/* loaded from: classes6.dex */
public final class C25126Bqt extends C1H4 {
    public final int A00;
    public final C29X A01;
    public final MigColorScheme A02;
    public final EnumC93924aW A03;
    public final EnumC34121dP A04;
    public final InterfaceC36401HRb A05;
    public final InterfaceC36401HRb A06;
    public final CharSequence A07;
    public final CharSequence A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public C25126Bqt(C29X c29x, MigColorScheme migColorScheme, EnumC93924aW enumC93924aW, EnumC34121dP enumC34121dP, InterfaceC36401HRb interfaceC36401HRb, InterfaceC36401HRb interfaceC36401HRb2, CharSequence charSequence, CharSequence charSequence2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        AbstractC22360AkL.A1N(migColorScheme, enumC34121dP);
        this.A02 = migColorScheme;
        this.A08 = charSequence;
        this.A07 = charSequence2;
        this.A04 = enumC34121dP;
        this.A06 = interfaceC36401HRb;
        this.A05 = interfaceC36401HRb2;
        this.A00 = i;
        this.A09 = z;
        this.A0A = z2;
        this.A03 = enumC93924aW;
        this.A0B = z3;
        this.A01 = c29x;
        this.A0C = z4;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C93934aX c93934aXA05 = C93914aV.A05(AbstractC22352AkD.A0N(c479229a));
        c93934aXA05.A2T(this.A02);
        c93934aXA05.A2X(this.A08);
        CharSequence charSequence = this.A07;
        C93914aV c93914aV = c93934aXA05.A01;
        c93914aV.A09 = charSequence;
        c93934aXA05.A2U(this.A04);
        c93934aXA05.A2V(this.A06);
        c93914aV.A07 = this.A05;
        c93914aV.A01 = 0;
        c93934aXA05.A2R(this.A00);
        c93934aXA05.A2Z(this.A09);
        c93934aXA05.A2a(this.A0A);
        c93914aV.A03 = null;
        c93914aV.A05 = this.A03;
        c93934aXA05.A2b(this.A0B);
        c93934aXA05.A2c(this.A0C);
        AbstractC49322Fi.A00(c93934aXA05, this.A01);
        return c93934aXA05.A2N();
    }
}
