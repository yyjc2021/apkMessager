package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HK6 extends C0RQ implements Function1 {
    public final /* synthetic */ C30604EVu this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HK6(C30604EVu c30604EVu) {
        super(1);
        this.this$0 = c30604EVu;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ThreadSummary threadSummary = (ThreadSummary) obj;
        C24750yX.A0G(threadSummary, 0);
        C30604EVu c30604EVu = this.this$0;
        int i = C30604EVu.A0e;
        FbUserSession fbUserSession = c30604EVu.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c30604EVu.requireContext();
        SettableFuture settableFutureA00 = AbstractC33028Fig.A00(fbUserSession, threadSummary);
        settableFutureA00.addListener(new RunnableC36061HDd(this.this$0, threadSummary, settableFutureA00), AbstractC93734aB.A1F(16421));
        return C0Es.A00;
    }
}
