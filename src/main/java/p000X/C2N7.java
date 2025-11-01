package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.2N7 */
/* loaded from: classes2.dex */
public final class C2N7 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final InterfaceC76223ei A03;
    public final ConcurrentHashMap A04;
    public final FbUserSession A05;

    public C2N7(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66145);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 65706);
        this.A00 = C273518x.A00(131160);
        this.A04 = new ConcurrentHashMap();
        this.A03 = new C62622sW(this, 10);
    }

    public static final void A00(C2N7 c2n7) {
        C02M.A05("MsysRtcCacheImpl.updateRtcThreadOngoingCalls", -425562909);
        try {
            C2XK c2xk = (C2XK) c2n7.A02.A00.get();
            C62232rt c62232rt = new C62232rt(c2n7, 10);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c2xk.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            mailboxFutureImpl.D4A(c62232rt);
            if (!interfaceExecutorC879147rARm.CtE(new C62912sz(c2xk, mailboxFutureImpl, 15))) {
                mailboxFutureImpl.cancel(false);
            }
            C02M.A00(-497988495);
        } catch (Throwable th) {
            C02M.A00(250439062);
            throw th;
        }
    }
}
