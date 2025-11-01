package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.p099qp.mca.MailboxQPJNI;
import java.util.List;

/* loaded from: classes9.dex */
public final class L7Q implements MailboxCallback {
    public final /* synthetic */ MailboxFutureImpl A00;
    public final /* synthetic */ C479629e A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ List A04;

    public L7Q(MailboxFutureImpl mailboxFutureImpl, C479629e c479629e, Number number, Number number2, List list) {
        this.A01 = c479629e;
        this.A00 = mailboxFutureImpl;
        this.A04 = list;
        this.A03 = number;
        this.A02 = number2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(C479629e.A00, 0);
        NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 20);
        this.A00.setNotification(strA1G, notificationScopeA00);
        MailboxQPJNI.dispatchVOOOOO(0, mailbox, this.A04, this.A03, this.A02, notificationScopeA00);
    }
}
