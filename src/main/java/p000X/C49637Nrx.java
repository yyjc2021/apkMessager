package p000X;

import com.facebook.memberrequests.mca.MailboxMemberRequestsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.Nrx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49637Nrx implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C140206hE A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ boolean A03;

    public C49637Nrx(C140206hE c140206hE, MailboxFutureImpl mailboxFutureImpl, long j, boolean z) {
        this.A01 = c140206hE;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A03 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(C140206hE.A00, 0);
        NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 17);
        this.A02.setNotification(strA1G, notificationScopeA00);
        MailboxMemberRequestsJNI.dispatchVJOOZ(0, this.A00, mailbox, notificationScopeA00, this.A03);
    }
}
