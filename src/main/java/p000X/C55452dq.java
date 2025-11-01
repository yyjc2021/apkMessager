package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.2dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55452dq implements InterfaceExecutorC879147r {
    public final /* synthetic */ C55442dp A00;

    public C55452dq(C55442dp c55442dp) {
        this.A00 = c55442dp;
    }

    @Override // p000X.InterfaceExecutorC879147r
    public void AEB(final NotificationScope notificationScope, final String str) {
        Execution.executeOnMainContext(new AbstractRunnableC50869Og6() { // from class: X.34g
            public static final String __redex_internal_original_name = "AccountSessionMailboxApiHandleMetaProvider$1$2";

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("AccountSessionMailboxApiHandleMetaProvider.cancelNotificationCallback");
            }

            @Override // java.lang.Runnable
            public void run() {
                this.A00.A00.A00.getNotificationCenterCallbackManager().DGq(notificationScope, str);
            }
        }, 0, 0L, false);
    }

    @Override // p000X.InterfaceExecutorC879147r
    public boolean CtE(final MailboxCallback mailboxCallback) {
        int executionContext = Execution.getExecutionContext();
        if (executionContext == 0) {
            executionContext = 1;
        }
        Execution.execute(new AbstractRunnableC50869Og6() { // from class: X.2du
            public static final String __redex_internal_original_name = "AccountSessionMailboxApiHandleMetaProvider$1$1";

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("AccountSessionMailboxApiHandleMetaProvider.runWithHandle");
            }

            @Override // java.lang.Runnable
            public void run() {
                mailboxCallback.onCompletion(this.A00.A00.A00);
            }
        }, this.A00.A00, executionContext, 0, 0L, true);
        return true;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
