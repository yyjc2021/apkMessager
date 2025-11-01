package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BjP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24662BjP extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public C89744Gn A03;
    public C29X A04;
    public MigColorScheme A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C24071BZs c24071BZsA05 = C25487BxP.A05(c41681s6);
        c24071BZsA05.A2P(fbUserSessionA0G);
        c24071BZsA05.A2Q(this.A05);
        int i = this.A02;
        C25487BxP c25487BxP = c24071BZsA05.A01;
        c25487BxP.A03 = i;
        c25487BxP.A02 = this.A01;
        c25487BxP.A0F = false;
        c25487BxP.A0E = this.A06;
        c25487BxP.A00 = this.A00;
        c25487BxP.A01 = 0;
        c25487BxP.A0G = null;
        c25487BxP.A0D = false;
        c25487BxP.A0C = null;
        c25487BxP.A0B = null;
        AbstractC49322Fi.A00(c24071BZsA05, this.A04);
        C89744Gn c89744Gn = this.A03;
        C25487BxP c25487BxP2 = c24071BZsA05.A01;
        c25487BxP2.A06 = c89744Gn;
        c25487BxP2.A05 = null;
        C25487BxP c25487BxPA2N = c24071BZsA05.A2N();
        C24750yX.A0C(c25487BxPA2N);
        return c25487BxPA2N;
    }
}
