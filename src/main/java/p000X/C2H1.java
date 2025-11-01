package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.2H1 */
/* loaded from: classes2.dex */
public final class C2H1 extends C1H4 {
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final Layout.Alignment A05;
    public final TextUtils.TruncateAt A06;
    public final InterfaceC90634Ku A07;
    public final C89744Gn A08;
    public final C29X A09;
    public final C29W A0A;
    public final EnumC49722Gy A0B;
    public final U9Q A0C;
    public final U9Q A0D;
    public final C29T A0E;
    public final MigColorScheme A0F;
    public final InterfaceC44335Kuv A0G;
    public final CharSequence A0H;
    public final CharSequence A0I;
    public final CharSequence A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;

    public C2H1(Layout.Alignment alignment, TextUtils.TruncateAt truncateAt, InterfaceC90634Ku interfaceC90634Ku, C89744Gn c89744Gn, C29X c29x, C29W c29w, EnumC49722Gy enumC49722Gy, U9Q u9q, U9Q u9q2, C29T c29t, MigColorScheme migColorScheme, InterfaceC44335Kuv interfaceC44335Kuv, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, float f, float f2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        C24750yX.A0G(c29t, 2);
        C24750yX.A0G(u9q, 3);
        C24750yX.A0G(migColorScheme, 4);
        C24750yX.A0G(truncateAt, 6);
        this.A0J = charSequence;
        this.A0E = c29t;
        this.A0D = u9q;
        this.A0F = migColorScheme;
        this.A03 = i;
        this.A06 = truncateAt;
        this.A0I = charSequence2;
        this.A05 = alignment;
        this.A0A = c29w;
        this.A0Q = z;
        this.A01 = f;
        this.A07 = interfaceC90634Ku;
        this.A0L = z2;
        this.A0P = z3;
        this.A0O = z4;
        this.A0C = u9q2;
        this.A0B = enumC49722Gy;
        this.A0M = z5;
        this.A0G = interfaceC44335Kuv;
        this.A04 = -1;
        this.A02 = -1;
        this.A00 = f2;
        this.A09 = c29x;
        this.A0K = z6;
        this.A08 = c89744Gn;
        this.A0N = z7;
        this.A0H = charSequence3;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2HE c2heA05 = C2H9.A05(c479229a.A06, 0);
        c2heA05.A2q(this.A0J);
        c2heA05.A2o(this.A0E);
        c2heA05.A2n(this.A0D);
        c2heA05.A2p(this.A0F);
        c2heA05.A2g(this.A03);
        c2heA05.A2i(this.A06);
        CharSequence charSequence = this.A0I;
        C2H9 c2h9 = c2heA05.A01;
        c2h9.A0Q = charSequence;
        c2heA05.A2O(this.A05);
        c2heA05.A2l(this.A0A);
        c2heA05.A2v(this.A0Q);
        c2heA05.A2e(0.0f);
        c2h9.A06 = this.A01;
        c2h9.A0E = this.A07;
        c2heA05.A2s(this.A0L);
        c2h9.A0X = this.A0P;
        c2h9.A0W = this.A0O;
        c2h9.A0A = ((AbstractC88894Cm) c2heA05).A02.A01(0.0f);
        c2h9.A0J = this.A0C;
        c2heA05.A2m(this.A0B);
        c2heA05.A2f(0.0f);
        c2h9.A03 = r1.A01(0.0f);
        c2h9.A04 = r1.A01(0.0f);
        c2h9.A0B = 0;
        c2h9.A0K = null;
        c2h9.A02 = 0.0f;
        c2heA05.A2t(this.A0M);
        c2h9.A0O = null;
        c2h9.A0P = this.A0G;
        c2h9.A09 = this.A04;
        c2h9.A07 = this.A02;
        c2h9.A01 = this.A00;
        c2heA05.A1a(this.A08);
        c2heA05.A1g(null);
        c2heA05.A2H(this.A0N);
        c2heA05.A2D(this.A0K);
        c2heA05.A2L(this.A0H);
        AbstractC49322Fi.A00(c2heA05, this.A09);
        return c2heA05.A2N();
    }
}
