package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BpV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25040BpV extends C1H4 {
    public final C89744Gn A00;
    public final C29X A01;
    public final EnumC94054aj A02;
    public final MigColorScheme A03;
    public final CharSequence A04;
    public final CharSequence A05;
    public final boolean A06;

    public C25040BpV(C89744Gn c89744Gn, C29X c29x, EnumC94054aj enumC94054aj, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C24750yX.A0G(migColorScheme, 3);
        this.A05 = charSequence;
        this.A04 = charSequence2;
        this.A03 = migColorScheme;
        this.A00 = c89744Gn;
        this.A06 = z;
        this.A02 = enumC94054aj;
        this.A01 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C22978Aup c22978AupA05 = C22977Auo.A05(AbstractC165617oR.A0I(c479229a));
        c22978AupA05.A2S(this.A05);
        c22978AupA05.A2L(this.A04);
        c22978AupA05.A2Q(this.A03);
        c22978AupA05.A2M(this.A06);
        c22978AupA05.A01.A01 = this.A02;
        c22978AupA05.A1a(this.A00);
        AbstractC49322Fi.A00(c22978AupA05, this.A01);
        return c22978AupA05.A2N();
    }
}
