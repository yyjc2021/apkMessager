package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.ARe */
/* loaded from: classes5.dex */
public final class RunnableC21554ARe implements Runnable {
    public static final String __redex_internal_original_name = "StaxThreadViewFirstUseMetaAIQpTriggerHandler$onMessagesRendered$1$1";
    public final /* synthetic */ C171297z7 A00;
    public final /* synthetic */ ThreadSummary A01;

    public RunnableC21554ARe(C171297z7 c171297z7, ThreadSummary threadSummary) {
        this.A00 = c171297z7;
        this.A01 = threadSummary;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C171297z7 c171297z7 = this.A00;
        if (C171297z7.A00(c171297z7)) {
            return;
        }
        FbUserSession fbUserSession = c171297z7.A01;
        AbstractC140736iB.A00(c171297z7.A00, fbUserSession, this.A01);
        AbstractC171637zj.A01(fbUserSession, c171297z7.A02, new C22399Akz(c171297z7, 45), 1127);
    }
}
