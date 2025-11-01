package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;

/* renamed from: X.BpC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25021BpC extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public ThreadSummary A02;
    public InterfaceC30117E9d A03;
    public MigColorScheme A04;
    public User A05;

    private final String A05(ThreadSummary threadSummary, User user) {
        String str;
        Name name;
        if (user != null) {
            String str2 = user.A1O;
            str = "";
            if ((str2 != null && str2.length() != 0) || (((str2 = (name = user.A0a).firstName) != null && str2.length() != 0) || (str2 = name.displayName) != null)) {
                return str2;
            }
        } else {
            if ((threadSummary != null ? threadSummary.A1s : null) == null || (str = threadSummary.A1s) == null) {
                return "";
            }
        }
        return str;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        InterfaceC78183kB interfaceC78183kBA0P;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        C27628Cyu c27628Cyu = (C27628Cyu) AbstractC29061Hl.A06(fbUserSession, 69553);
        User user = this.A05;
        ThreadSummary threadSummary = this.A02;
        if (user == null) {
            if (threadSummary != null) {
                interfaceC78183kBA0P = c27628Cyu.A00.A0P(threadSummary);
            }
            throw AnonymousClass001.A0O();
        }
        interfaceC78183kBA0P = c27628Cyu.A03(user);
        if (interfaceC78183kBA0P != null) {
            LightColorScheme.A00();
            C1083956z c1083956z = new C1083956z(A05(threadSummary, user));
            MigColorScheme migColorScheme = this.A04;
            C24750yX.A0G(migColorScheme, 0);
            AnonymousClass572 anonymousClass572 = new AnonymousClass572();
            anonymousClass572.A02(migColorScheme);
            anonymousClass572.A03(interfaceC78183kBA0P);
            anonymousClass572.A01(AbstractC53282Ze.A0A);
            C27315CsV c27315CsV = new C27315CsV(c1083956z, anonymousClass572.A00(), migColorScheme, true, true);
            BZE bzeA05 = C25384Bvk.A05(c479229a.A06);
            bzeA05.A2P(fbUserSession);
            bzeA05.A2Q(c27315CsV);
            AbstractC165617oR.A1L(bzeA05, C29974E3p.A00(this, c479229a, 21));
            bzeA05.A2L(AbstractC480029j.A09(c479229a, A05(threadSummary, user), 2132029542));
            AbstractC49322Fi.A00(bzeA05, this.A01);
            C25384Bvk c25384BvkA2N = bzeA05.A2N();
            C24750yX.A0C(c25384BvkA2N);
            return c25384BvkA2N;
        }
        throw AnonymousClass001.A0O();
    }
}
