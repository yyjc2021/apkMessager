package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.33D, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33D extends C1H4 {
    public FbUserSession A00;
    public ThreadSummary A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ThreadSummary threadSummary = this.A01;
        if (threadSummary == null) {
            C53292Zf c53292Zf = AbstractC53282Ze.A03;
            C24750yX.A0D(c53292Zf);
            MigColorScheme migColorScheme = this.A02;
            C24750yX.A0G(migColorScheme, 2);
            AnonymousClass335 anonymousClass335 = new AnonymousClass335();
            anonymousClass335.A00 = c53292Zf;
            anonymousClass335.A01 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return anonymousClass335;
        }
        FbUserSession fbUserSession = this.A00;
        C51332Ox c51332OxA0G = ((C36571hz) AbstractC29061Hl.A06(fbUserSession, 16670)).A0G(threadSummary, 0, false, false);
        C53332Zj c53332ZjA05 = C53322Zi.A05(c479229a.A06);
        c53332ZjA05.A2P(fbUserSession);
        c53332ZjA05.A2Q(AbstractC53282Ze.A03);
        c53332ZjA05.A2S(c51332OxA0G);
        c53332ZjA05.A2R(this.A02);
        c53332ZjA05.A1s(AnonymousClass277.ALL, EnumC45451zD.A04.A00());
        c53332ZjA05.A01.A06 = EnumC53302Zg.CIRCULAR;
        c53332ZjA05.A2C("tile");
        return c53332ZjA05.A2N();
    }
}
