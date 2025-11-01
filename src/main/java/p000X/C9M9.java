package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9M9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9M9 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Integer A02;
    public Integer A03;
    public Long A04;
    public String A05;
    public String A06;
    public String A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        int iIntValue = this.A02.intValue();
        if (iIntValue == 0) {
            i = 2;
        } else if (iIntValue == 1) {
            i = 5;
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            i = 8;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC93754aD.A0S(C0RG.A00, 100.0f, 0), C0RG.A01, 1.0f, 1);
        Integer num = C0RG.A0C;
        C29X c29xA0R = AbstractC165637oT.A0R(C61672qw.A00(c29xA00, num, 1.0f, 1), num, 2, true);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
        c2heA0p.A2p(this.A01);
        c2heA0p.A2q(this.A07);
        c2heA0p.A2U();
        c2heA0p.A2Z();
        c2heA0p.A2g(i);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        AnonymousClass271 anonymousClass271A0Y = C2H5.A0Y(c41681s6, c2h4A0V, c29xA0R);
        MigColorScheme migColorScheme = this.A01;
        String str = this.A06;
        String str2 = this.A05;
        Integer num2 = this.A03;
        Long l = this.A04;
        C18O.A1L(fbUserSession, 1, migColorScheme);
        C196019Lw c196019Lw = new C196019Lw();
        c196019Lw.A00 = fbUserSession;
        c196019Lw.A01 = anonymousClass271A0Y;
        c196019Lw.A02 = migColorScheme;
        c196019Lw.A06 = str;
        c196019Lw.A05 = str2;
        c196019Lw.A03 = num2;
        c196019Lw.A04 = l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c196019Lw;
    }
}
