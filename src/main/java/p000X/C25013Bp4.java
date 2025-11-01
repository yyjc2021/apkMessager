package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bp4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25013Bp4 extends C1H4 {
    public final C89744Gn A00;
    public final EnumC94054aj A01;
    public final MigColorScheme A02;
    public final CharSequence A03;
    public final CharSequence A04;
    public final boolean A05;

    public C25013Bp4(C89744Gn c89744Gn, EnumC94054aj enumC94054aj, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C18P.A1J(charSequence, migColorScheme);
        this.A04 = charSequence;
        this.A03 = charSequence2;
        this.A02 = migColorScheme;
        this.A00 = c89744Gn;
        this.A01 = enumC94054aj;
        this.A05 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C22934Au6 c22934Au6A05 = C22933Au5.A05(AbstractC165617oR.A0I(c479229a));
        c22934Au6A05.A2T(this.A04);
        c22934Au6A05.A2L(this.A03);
        c22934Au6A05.A2R(this.A02);
        c22934Au6A05.A01.A01 = this.A01;
        c22934Au6A05.A2M(this.A05);
        c22934Au6A05.A1a(this.A00);
        return c22934Au6A05.A2N();
    }
}
