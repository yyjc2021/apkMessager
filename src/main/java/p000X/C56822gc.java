package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.2gc */
/* loaded from: classes2.dex */
public final class C56822gc extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final FbUserSession A03;
    public final C29X A04;
    public final MigColorScheme A05;
    public final C56812gb A06;
    public final Float A07;
    public final Float A08;
    public final Float A09;
    public final List A0A;
    public final boolean A0B;
    public final boolean A0C;

    public C56822gc(FbUserSession fbUserSession, C29X c29x, MigColorScheme migColorScheme, C56812gb c56812gb, Float f, Float f2, Float f3, List list, int i, int i2, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c56812gb, 2);
        C24750yX.A0G(migColorScheme, 3);
        this.A03 = fbUserSession;
        this.A06 = c56812gb;
        this.A05 = migColorScheme;
        this.A02 = i;
        this.A09 = f;
        this.A07 = f2;
        this.A08 = f3;
        this.A0B = z;
        this.A00 = -1;
        this.A0C = z2;
        this.A01 = i2;
        this.A0A = list;
        this.A04 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C56842ge c56842geA05 = C56832gd.A05(c479229a.A06);
        c56842geA05.A2T(this.A03);
        AbstractC49322Fi.A00(c56842geA05, this.A04);
        c56842geA05.A2V(this.A06);
        c56842geA05.A2U(this.A05);
        c56842geA05.A2S(this.A02);
        c56842geA05.A2W(this.A0B);
        int i = this.A00;
        C56832gd c56832gd = c56842geA05.A01;
        c56832gd.A00 = i;
        c56832gd.A0B = this.A0C;
        c56832gd.A01 = this.A01;
        c56832gd.A09 = this.A0A;
        Float f = this.A09;
        if (f != null) {
            c56842geA05.A2R(f.floatValue());
        }
        Float f2 = this.A07;
        if (f2 != null) {
            c56842geA05.A2P(f2.floatValue());
        }
        Float f3 = this.A08;
        if (f3 != null) {
            c56842geA05.A2Q(f3.floatValue());
        }
        return c56842geA05.A2N();
    }
}
