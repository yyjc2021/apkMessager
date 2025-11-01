package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.user.model.User;

/* renamed from: X.Bcj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24248Bcj extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public User A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA01 = C273318u.A01(AbstractC480329m.A00(c479229a), 66204);
        FbUserSession fbUserSession = this.A00;
        C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A06(fbUserSession, 16670);
        LightColorScheme.A00();
        User user = this.A02;
        String strA03 = user.A0a.A03();
        C24750yX.A0C(strA03);
        C1083956z c1083956zA00 = AbstractC1083856y.A00(strA03);
        C0M4 c0m4 = c273418wA01.A00;
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
        anonymousClass572.A03(c36571hz.A0S(user, EnumC51172Oe.A0T));
        anonymousClass572.A01(AbstractC53282Ze.A0A);
        anonymousClass572.A02(migColorSchemeA0i);
        AnonymousClass573 anonymousClass573A00 = anonymousClass572.A00();
        MigColorScheme migColorSchemeA0i2 = AbstractC22354AkF.A0i(c0m4);
        C24750yX.A0G(migColorSchemeA0i2, 0);
        C27315CsV c27315CsV = new C27315CsV(c1083956zA00, anonymousClass573A00, migColorSchemeA0i2, false, true);
        BZE bzeA05 = C25384Bvk.A05(c479229a.A06);
        bzeA05.A2P(fbUserSession);
        bzeA05.A2Q(c27315CsV);
        bzeA05.A1a(this.A01);
        C25384Bvk c25384BvkA2N = bzeA05.A2N();
        C24750yX.A0C(c25384BvkA2N);
        return c25384BvkA2N;
    }
}
