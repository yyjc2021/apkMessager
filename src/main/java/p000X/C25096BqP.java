package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BqP */
/* loaded from: classes6.dex */
public final class C25096BqP extends C1H4 {
    public final int A00;
    public final EnumC34131dQ A01;
    public final C89744Gn A02;
    public final C29X A03;
    public final EnumC112645Ps A04;
    public final EnumC94054aj A05;
    public final MigColorScheme A06;
    public final CharSequence A07;
    public final CharSequence A08;
    public final boolean A09;

    public C25096BqP(EnumC34131dQ enumC34131dQ, C89744Gn c89744Gn, C29X c29x, EnumC112645Ps enumC112645Ps, EnumC94054aj enumC94054aj, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C18P.A1J(charSequence, migColorScheme);
        this.A08 = charSequence;
        this.A07 = charSequence2;
        this.A06 = migColorScheme;
        this.A09 = z;
        this.A00 = Integer.MIN_VALUE;
        this.A04 = enumC112645Ps;
        this.A05 = enumC94054aj;
        this.A01 = enumC34131dQ;
        this.A02 = c89744Gn;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24067BZo c24067BZoA05 = C25457Bwv.A05(AbstractC165617oR.A0I(c479229a));
        c24067BZoA05.A2T(this.A08);
        c24067BZoA05.A2L(this.A07);
        c24067BZoA05.A2R(this.A06);
        c24067BZoA05.A2M(this.A09);
        int i = this.A00;
        C25457Bwv c25457Bwv = c24067BZoA05.A01;
        c25457Bwv.A00 = i;
        c25457Bwv.A04 = this.A04;
        c25457Bwv.A05 = this.A05;
        c25457Bwv.A02 = this.A01;
        c25457Bwv.A03 = null;
        c24067BZoA05.A1a(this.A02);
        AbstractC49322Fi.A00(c24067BZoA05, this.A03);
        C25457Bwv c25457BwvA2N = c24067BZoA05.A2N();
        C24750yX.A0C(c25457BwvA2N);
        return c25457BwvA2N;
    }
}
