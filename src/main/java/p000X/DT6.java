package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.secureauthplatformpake.mca.MailboxSecureAuthPlatformPakeJNI;

/* loaded from: classes6.dex */
public final class DT6 implements MailboxCallback {
    public final /* synthetic */ MailboxFutureImpl A00;
    public final /* synthetic */ C5LI A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public DT6(MailboxFutureImpl mailboxFutureImpl, C5LI c5li, Number number, String str, boolean z) {
        this.A01 = c5li;
        this.A00 = mailboxFutureImpl;
        this.A02 = number;
        this.A03 = str;
        this.A04 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String str = (String) C5LI.A00.A00(16);
        NotificationScope notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C28291DTl(str, this, 9), str);
        this.A00.setNotification(str, notificationScopeA00);
        MailboxSecureAuthPlatformPakeJNI.dispatchVOOOOZ(8, accountSession, this.A02, this.A03, notificationScopeA00, this.A04);
    }
}
