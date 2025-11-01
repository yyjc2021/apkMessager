package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.util.NotificationScope;
import com.facebook.secureauthplatformpake.mca.MailboxSecureAuthPlatformPakeJNI;

/* renamed from: X.5sE */
/* loaded from: classes4.dex */
public final class C123795sE implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C5LI A02;

    public C123795sE(MailboxFutureImpl mailboxFutureImpl, C5LI c5li, int i) {
        this.A02 = c5li;
        this.A01 = mailboxFutureImpl;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String str = (String) C5LI.A00.A00(11);
        NotificationScope notificationScopeA01 = accountSession.getSessionedNotificationCenterCallbackManager().A01(new C56269RzL(this, 2), str, Execution.getExecutionContext() != 0 ? Execution.getExecutionContext() : 1);
        this.A01.setNotification(str, notificationScopeA01);
        MailboxSecureAuthPlatformPakeJNI.dispatchVIOO(0, this.A00, accountSession, notificationScopeA01);
    }
}
