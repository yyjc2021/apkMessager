package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.thread.mca.MailboxThreadJNI;

/* loaded from: classes7.dex */
public final class GxL implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ PrivacyContext A04;
    public final /* synthetic */ F86 A05;

    public GxL(MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, F86 f86, int i, long j, long j2) {
        this.A05 = f86;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
        this.A04 = privacyContext;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(F86.A00, 3);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 48);
        this.A03.setNotification(strA1G, notificationScopeA00);
        MailboxThreadJNI.dispatchVIJJOOOZ(0, this.A00, this.A01, this.A02, mailbox, this.A04, notificationScopeA00, false);
    }
}
