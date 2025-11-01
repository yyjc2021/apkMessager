package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9NE */
/* loaded from: classes5.dex */
public final class C9NE extends C1H4 {
    public final C89744Gn A00;
    public final C29X A01;
    public final MigColorScheme A02;
    public final CharSequence A03;
    public final boolean A04;

    public C9NE(C89744Gn c89744Gn, C29X c29x, MigColorScheme migColorScheme, CharSequence charSequence) {
        C24750yX.A0G(migColorScheme, 1);
        this.A02 = migColorScheme;
        this.A03 = charSequence;
        this.A04 = true;
        this.A01 = c29x;
        this.A00 = c89744Gn;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C6GF c6gfA05 = C6GE.A05(c41681s6);
        c6gfA05.A2P(fbUserSessionA0G);
        c6gfA05.A2Q(this.A02);
        c6gfA05.A2R(this.A03);
        C6GE c6ge = c6gfA05.A01;
        c6ge.A01 = null;
        c6ge.A03 = null;
        c6ge.A07 = this.A04;
        c6ge.A06 = false;
        c6gfA05.A1a(this.A00);
        AbstractC49322Fi.A00(c6gfA05, this.A01);
        return c6gfA05.A2N();
    }
}
