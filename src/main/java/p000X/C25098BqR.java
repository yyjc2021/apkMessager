package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BqR */
/* loaded from: classes6.dex */
public final class C25098BqR extends C1H4 {
    public final C29X A00;
    public final C29V A01;
    public final S2B A02;
    public final EnumC94054aj A03;
    public final MigColorScheme A04;
    public final CharSequence A05;
    public final CharSequence A06;
    public final CharSequence A07;
    public final CharSequence A08;
    public final boolean A09;

    public C25098BqR(C29X c29x, C29V c29v, S2B s2b, EnumC94054aj enumC94054aj, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z) {
        C18P.A1J(charSequence, migColorScheme);
        this.A08 = charSequence;
        this.A06 = charSequence2;
        this.A04 = migColorScheme;
        this.A07 = charSequence3;
        this.A05 = charSequence4;
        this.A01 = c29v;
        this.A09 = z;
        this.A03 = enumC94054aj;
        this.A00 = c29x;
        this.A02 = s2b;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C22935Au7 c22935Au7A05 = C22936Au8.A05(AbstractC165617oR.A0I(c479229a));
        c22935Au7A05.A2S(this.A08);
        c22935Au7A05.A2L(this.A06);
        c22935Au7A05.A2Q(this.A04);
        CharSequence charSequence = this.A07;
        C22936Au8 c22936Au8 = c22935Au7A05.A01;
        c22936Au8.A06 = charSequence;
        c22936Au8.A04 = this.A05;
        c22936Au8.A00 = this.A01;
        c22935Au7A05.A2M(this.A09);
        c22936Au8.A02 = this.A03;
        c22936Au8.A01 = this.A02;
        AbstractC49322Fi.A00(c22935Au7A05, this.A00);
        return c22935Au7A05.A2N();
    }
}
