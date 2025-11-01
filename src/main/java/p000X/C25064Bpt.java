package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bpt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25064Bpt extends C1H4 {
    public final FbUserSession A00;
    public final C89744Gn A01;
    public final C89744Gn A02;
    public final C29X A03;
    public final MigColorScheme A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C25064Bpt(FbUserSession fbUserSession, C89744Gn c89744Gn, C89744Gn c89744Gn2, C29X c29x, MigColorScheme migColorScheme, boolean z, boolean z2) {
        C24750yX.A0H(fbUserSession, 1, migColorScheme);
        this.A00 = fbUserSession;
        this.A04 = migColorScheme;
        this.A06 = z;
        this.A05 = true;
        this.A07 = z2;
        this.A03 = c29x;
        this.A01 = c89744Gn;
        this.A02 = c89744Gn2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        BZV bzvA05 = C25398Bvy.A05(AbstractC165617oR.A0I(c479229a));
        bzvA05.A2Q(this.A04);
        boolean z = this.A06;
        C25398Bvy c25398Bvy = bzvA05.A01;
        c25398Bvy.A05 = z;
        c25398Bvy.A02 = null;
        c25398Bvy.A04 = this.A05;
        bzvA05.A2M(this.A07);
        bzvA05.A2P(this.A00);
        bzvA05.A01.A01 = this.A01;
        bzvA05.A1a(this.A02);
        AbstractC49322Fi.A00(bzvA05, this.A03);
        C25398Bvy c25398BvyA2N = bzvA05.A2N();
        C24750yX.A0C(c25398BvyA2N);
        return c25398BvyA2N;
    }
}
