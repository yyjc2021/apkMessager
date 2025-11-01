package p000X;

import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.5LA */
/* loaded from: classes4.dex */
public final class C5LA implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C22C A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ boolean A03;

    public C5LA(C22C c22c, MailboxFutureImpl mailboxFutureImpl, int i, boolean z) {
        this.A01 = c22c;
        this.A02 = mailboxFutureImpl;
        this.A00 = i;
        this.A03 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String str = (String) C22C.A00.A00(24);
        NotificationScope notificationScopeA01 = accountSession.getSessionedNotificationCenterCallbackManager().A01(new C187808sb(str, this, 0), str, Execution.getExecutionContext() != 0 ? Execution.getExecutionContext() : 1);
        this.A02.setNotification(str, notificationScopeA01);
        MailboxEncryptedBackupsJNI.dispatchVIOOZ(7, this.A00, accountSession, notificationScopeA01, this.A03);
    }
}
