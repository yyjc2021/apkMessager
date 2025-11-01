package p000X;

import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes6.dex */
public final class DT8 implements MailboxCallback {
    public final /* synthetic */ C22C A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public DT8(C22C c22c, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, String str, String str2) {
        this.A00 = c22c;
        this.A01 = mailboxFutureImpl;
        this.A03 = number;
        this.A04 = str;
        this.A02 = number2;
        this.A05 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String str = (String) C22C.A00.A00(61);
        NotificationScope notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C28290DTk(this, 0), str);
        this.A01.setNotification(str, notificationScopeA00);
        MailboxEncryptedBackupsJNI.dispatchVOOOOOO(21, accountSession, this.A03, this.A04, this.A02, this.A05, notificationScopeA00);
    }
}
