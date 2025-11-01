package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Execution;

/* renamed from: X.2SA */
/* loaded from: classes2.dex */
public final class C2SA extends AbstractC89974Hq {
    public final Mailbox A00;

    public C2SA(Mailbox mailbox) {
        this.A00 = mailbox;
    }

    @Override // p000X.C4GJ
    public boolean A05() {
        return this.A00.isValid();
    }

    @Override // p000X.C4GJ
    public boolean A08(MailboxCallback mailboxCallback) {
        int executionContext = Execution.getExecutionContext();
        C2SC c2sc = new AbstractRunnableC50869Og6() { // from class: X.2SC
            public static final String __redex_internal_original_name = "MailboxDirectProvider$2";
            public final /* synthetic */ MailboxCallback A00;
            public final /* synthetic */ C2SA A01;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2SC(MailboxCallback mailboxCallback2, C2SA this) {
                super("MailboxProvider");
                c2sa = this;
                mailboxCallback = mailboxCallback2;
            }

            @Override // java.lang.Runnable
            public void run() {
                mailboxCallback.onCompletion(c2sa.A00);
            }
        };
        Mailbox mailbox = this.A00;
        AccountSession accountSession = mailbox.getAccountSession();
        if (!mailbox.mIsAsapModeEnabled || executionContext == 0) {
            executionContext = 1;
        }
        Execution.execute(c2sc, accountSession, executionContext, 0, 0L, true);
        return true;
    }

    @Override // p000X.C4GJ
    public boolean A09(final MailboxCallback mailboxCallback) {
        Execution.executeOnMainContext(new AbstractRunnableC50869Og6() { // from class: X.34e
            public static final String __redex_internal_original_name = "MailboxDirectProvider$1";

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("MailboxProvider");
            }

            @Override // java.lang.Runnable
            public void run() {
                mailboxCallback.onCompletion(this.A00);
            }
        }, 0, 0L, true);
        return true;
    }
}
