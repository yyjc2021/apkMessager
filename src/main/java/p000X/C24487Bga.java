package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bga, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24487Bga extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0a;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C29826Dz7 c29826Dz7 = C29826Dz7.A00;
        Integer num2 = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(c29xA0d, num2, c29826Dz7, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, zA1b);
        c93934aXA0X.A2S(2132020033);
        c93934aXA0X.A2P();
        c93934aXA0X.A2V(this.A03);
        c93934aXA0X.A2a(zA1b);
        c93934aXA0X.A2T(migColorScheme);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        if (this.A04) {
            c1gbA0a = this.A01;
        } else {
            C28u c28u = C28u.CENTER;
            MigColorScheme migColorScheme2 = this.A02;
            C29X c29xA012 = C61692qy.A01(C61672qw.A00(AbstractC165637oT.A0Q(null, num, migColorScheme2.BHB(), 2), C0RG.A01, 1.0f, 1), num2, C29825Dz6.A00, 2);
            c1gbA0a = AbstractC165607oQ.A0a(new C24936Bnp(C61692qy.A01(null, num, c28u, 1), EnumC45781zm.A02, migColorScheme2, null), c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA012);
        }
        return AbstractC165607oQ.A0Y(c1gbA0a, c41681s6, c2h4A0V, c29xA01);
    }
}
