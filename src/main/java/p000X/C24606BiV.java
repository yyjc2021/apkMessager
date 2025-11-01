package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BiV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24606BiV extends C1H4 {
    public FbUserSession A00;
    public C194979Hm A01;
    public C23901BQe A02;
    public C27446CvF A03;
    public C26883Cl7 A04;
    public MigColorScheme A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C25230Bsh c25230Bsh;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0I = AbstractC22361AkM.A0I(C61692qy.A01(AbstractC165637oT.A0V(num, c28u, 1), num, AbstractC22357AkI.A0M(this.A05), 2));
        boolean z = this.A01.A01;
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA05 = C93914aV.A05(c2h4A0V.AgU());
        c93934aXA05.A2S(2132022217);
        MigColorScheme migColorScheme = this.A05;
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2a(zA1b);
        C28261DSh.A02(migColorScheme, c93934aXA05, this, 143);
        C93914aV c93914aVA2N = c93934aXA05.A2N();
        if (z) {
            C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(c93914aVA2N, c2h4A0V);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0M);
            AnonymousClass271 anonymousClass271A0U = null;
            if (this.A01.A01) {
                C41681s6 c41681s62 = c2h4A0V2.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V3.A00);
                c22876At8A05.A2P(25.0f);
                c22876At8A05.A2Q(this.A05);
                C22876At8.A06(c2h4A0V3, c22876At8A05);
                anonymousClass271A0U = C2H5.A0U(c41681s62, c2h4A0V3);
            }
            AbstractC22358AkJ.A1C(anonymousClass271A0U, c41681s6A0M, c2h4A0V2, c2h4A0V, c29xA0I);
            return C2H5.A0F(c41681s6, c2h4A0V, c29xA0I);
        }
        c2h4A0V.A00(c93914aVA2N);
        if (this.A01.A01 && this.A02.A02 == null) {
            c25230Bsh = null;
        } else {
            C27446CvF c27446CvF = this.A03;
            C23901BQe c23901BQe = this.A02;
            MigColorScheme migColorScheme2 = this.A05;
            C24750yX.A0G(fbUserSession, 1);
            AbstractC93764aE.A0k(2, c27446CvF, c23901BQe, migColorScheme2);
            c25230Bsh = new C25230Bsh();
            c25230Bsh.A00 = fbUserSession;
            c25230Bsh.A02 = c27446CvF;
            c25230Bsh.A01 = c23901BQe;
            c25230Bsh.A03 = migColorScheme2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return AbstractC165607oQ.A0Y(c25230Bsh, c41681s6, c2h4A0V, c29xA0I);
    }
}
