package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class Da4 implements InterfaceC30531Og {
    public Context A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public C4AO A03;
    public InterfaceC90084Ig A04;

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!AbstractC22353AkE.A1b(str)) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                throw C18P.A0c(str);
            }
            C4AO c4ao = this.A03;
            if (c4ao != null) {
                c4ao.cancel();
            }
            AbstractC171637zj.A00(this.A01, this.A02, 1151);
            return;
        }
        ThreadKey threadKey = this.A02;
        if (threadKey.A13()) {
            long j = threadKey.A02;
            C32246F7x c32246F7x = (C32246F7x) AbstractC29061Hl.A06(AbstractC165627oS.A0L().A02(), 66655);
            Executor executorA1F = AbstractC93734aB.A1F(16421);
            MailboxFutureImpl mailboxFutureImplA00 = c32246F7x.A00(ThreadKey.A00(threadKey.A06), j);
            this.A03 = mailboxFutureImplA00;
            mailboxFutureImplA00.addResultCallback(executorA1F, C22388Ako.A00(this, 28));
        }
    }
}
