package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Br7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25140Br7 extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final FbUserSession A04;
    public final C89744Gn A05;
    public final C89744Gn A06;
    public final C29X A07;
    public final C29T A08;
    public final CJ7 A09;
    public final EnumC25925CJx A0A;
    public final BRX A0B;
    public final MigColorScheme A0C;
    public final CharSequence A0D;
    public final CharSequence A0E;
    public final boolean A0F;
    public final boolean A0G;

    public C25140Br7(FbUserSession fbUserSession, C89744Gn c89744Gn, C89744Gn c89744Gn2, C29X c29x, C29T c29t, CJ7 cj7, EnumC25925CJx enumC25925CJx, BRX brx, MigColorScheme migColorScheme, CharSequence charSequence, int i, int i2, int i3, boolean z) {
        AbstractC93764aE.A0j(1, fbUserSession, migColorScheme, charSequence);
        this.A04 = fbUserSession;
        this.A0C = migColorScheme;
        this.A0E = charSequence;
        this.A0D = "";
        this.A0F = true;
        this.A0G = z;
        this.A03 = i;
        this.A02 = i2;
        this.A00 = 8388627;
        this.A0B = brx;
        this.A0A = enumC25925CJx;
        this.A09 = cj7;
        this.A01 = i3;
        this.A08 = c29t;
        this.A06 = c89744Gn;
        this.A05 = c89744Gn2;
        this.A07 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24072BZt c24072BZtA05 = C25503Bxf.A05(AbstractC22352AkD.A0N(c479229a));
        c24072BZtA05.A2S(this.A0C);
        c24072BZtA05.A2T(this.A0E);
        CharSequence charSequence = this.A0D;
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A0M = charSequence;
        c25503Bxf.A0S = this.A0F;
        c25503Bxf.A0U = this.A0G;
        c25503Bxf.A05 = this.A03;
        c25503Bxf.A04 = this.A02;
        c25503Bxf.A02 = 0;
        c25503Bxf.A00 = this.A00;
        c25503Bxf.A0L = null;
        c25503Bxf.A0J = this.A0B;
        c25503Bxf.A0I = this.A0A;
        c25503Bxf.A0H = null;
        c25503Bxf.A0G = this.A09;
        c25503Bxf.A0O = null;
        c25503Bxf.A03 = 0;
        c25503Bxf.A0V = null;
        c25503Bxf.A01 = this.A01;
        c25503Bxf.A0F = this.A08;
        c24072BZtA05.A2R(this.A06);
        c25503Bxf.A09 = null;
        c25503Bxf.A08 = null;
        c25503Bxf.A06 = null;
        c25503Bxf.A0A = null;
        c25503Bxf.A07 = this.A05;
        AbstractC49322Fi.A00(c24072BZtA05, this.A07);
        c24072BZtA05.A1m(null);
        return C24072BZt.A06(c24072BZtA05);
    }
}
