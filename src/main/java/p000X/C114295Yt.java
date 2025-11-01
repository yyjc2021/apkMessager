package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.5Yt */
/* loaded from: classes4.dex */
public final class C114295Yt {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final FbUserSession A03;

    public C114295Yt(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 65702);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 65965);
        this.A01 = C273518x.A00(67818);
    }

    public final void A00(InterfaceC21957AdG interfaceC21957AdG, Integer num, Long l, String str, List list, List list2, Executor executor, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        C24750yX.A0G(str, 0);
        C02M.A05("OrcaThreadListLoader.loadThreadList", 343401379);
        try {
            ((C1RX) this.A01.A00.get()).A0M("thread_list");
            C1TG c1tg = (C1TG) this.A00.A00.get();
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1tg.mMailboxApiHandleMetaProvider.ARm(1);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            if (!interfaceExecutorC879147rARm.CtE(new EKE(mailboxFutureImpl, c1tg, l, num, str, list, list2, i, z, z2, z3, false, z4, false, z5, z6, true, true, z7, z8, false, z9, z10))) {
                mailboxFutureImpl.cancel(false);
            }
            C186668qQ c186668qQ = new C186668qQ(24, interfaceC21957AdG, this);
            if (executor != null) {
                mailboxFutureImpl.addResultCallback(executor, new ED3(c186668qQ, 7));
            } else {
                mailboxFutureImpl.addResultCallback(new ED3(c186668qQ, 7));
            }
            C02M.A00(-223914277);
        } catch (Throwable th) {
            C02M.A00(246095677);
            throw th;
        }
    }
}
