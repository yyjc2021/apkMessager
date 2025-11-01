package p000X;

import com.facebook.localstoragemanagement.mca.MailboxLocalStorageManagementJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.22R */
/* loaded from: classes2.dex */
public final class C22R implements MailboxCallback {
    public final /* synthetic */ C22O A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ boolean A02;

    public C22R(C22O c22o, MailboxFutureImpl mailboxFutureImpl, boolean z) {
        this.A00 = c22o;
        this.A01 = mailboxFutureImpl;
        this.A02 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String str = (String) C22O.A00.A00(0);
        NotificationScope notificationScopeA01 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A01(new C62482sI(str, this, 0), str, Execution.getExecutionContext() != 0 ? Execution.getExecutionContext() : 1);
        this.A01.setNotification(str, notificationScopeA01);
        MailboxLocalStorageManagementJNI.dispatchVIOOZ(0, 4, accountSession, notificationScopeA01, this.A02);
    }
}
