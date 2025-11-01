package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.BqQ */
/* loaded from: classes6.dex */
public final class C25097BqQ extends C1H4 {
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

    @NeverInline
    public C25097BqQ(EnumC34131dQ enumC34131dQ, C89744Gn c89744Gn, C29X c29x, EnumC112645Ps enumC112645Ps, EnumC94054aj enumC94054aj, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C18P.A1J(charSequence, migColorScheme);
        this.A08 = charSequence;
        this.A07 = charSequence2;
        this.A06 = migColorScheme;
        this.A09 = z;
        this.A05 = enumC94054aj;
        this.A01 = enumC34131dQ;
        this.A00 = Integer.MIN_VALUE;
        this.A04 = enumC112645Ps;
        this.A02 = c89744Gn;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C22765ArH c22765ArHA05 = C22766ArI.A05(AbstractC165617oR.A0I(c479229a));
        c22765ArHA05.A2T(this.A08);
        c22765ArHA05.A2L(this.A07);
        c22765ArHA05.A2R(this.A06);
        c22765ArHA05.A2M(this.A09);
        EnumC94054aj enumC94054aj = this.A05;
        C22766ArI c22766ArI = c22765ArHA05.A01;
        c22766ArI.A05 = enumC94054aj;
        c22766ArI.A02 = this.A01;
        c22766ArI.A00 = this.A00;
        c22766ArI.A04 = this.A04;
        c22766ArI.A03 = null;
        c22765ArHA05.A1a(this.A02);
        AbstractC49322Fi.A00(c22765ArHA05, this.A03);
        return c22765ArHA05.A2N();
    }
}
