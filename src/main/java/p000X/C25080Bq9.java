package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bq9 */
/* loaded from: classes6.dex */
public final class C25080Bq9 extends C1H4 {
    public final int A00;
    public final C89744Gn A01;
    public final C29X A02;
    public final EnumC112645Ps A03;
    public final EnumC94054aj A04;
    public final MigColorScheme A05;
    public final CharSequence A06;
    public final CharSequence A07;
    public final boolean A08;

    public C25080Bq9(C89744Gn c89744Gn, C29X c29x, EnumC112645Ps enumC112645Ps, EnumC94054aj enumC94054aj, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C18P.A1I(migColorScheme, charSequence);
        C24750yX.A0G(enumC94054aj, 10);
        this.A05 = migColorScheme;
        this.A07 = charSequence;
        this.A06 = charSequence2;
        this.A00 = 28;
        this.A08 = z;
        this.A03 = enumC112645Ps;
        this.A04 = enumC94054aj;
        this.A01 = c89744Gn;
        this.A02 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C22824AsI c22824AsIA05 = C22825AsJ.A05(AbstractC22352AkD.A0N(c479229a));
        c22824AsIA05.A2L(this.A06);
        c22824AsIA05.A2R(this.A05);
        c22824AsIA05.A2T(this.A07);
        C22825AsJ c22825AsJ = c22824AsIA05.A01;
        c22825AsJ.A02 = null;
        c22825AsJ.A01 = this.A00;
        c22825AsJ.A00 = 0;
        c22824AsIA05.A2M(this.A08);
        c22825AsJ.A04 = this.A03;
        c22825AsJ.A05 = this.A04;
        c22824AsIA05.A1a(this.A01);
        AbstractC49322Fi.A00(c22824AsIA05, this.A02);
        return c22824AsIA05.A2N();
    }
}
