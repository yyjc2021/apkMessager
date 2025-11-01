package p000X;

import com.facebook.messengerpsi.mca.MailboxMessengerPSIJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* loaded from: classes9.dex */
public final class NsC implements MailboxCallback {
    public final /* synthetic */ C101754p6 A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ List A05;

    public NsC(C101754p6 c101754p6, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, List list) {
        this.A00 = c101754p6;
        this.A01 = mailboxFutureImpl;
        this.A04 = number;
        this.A03 = number2;
        this.A02 = number3;
        this.A05 = list;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(C101754p6.A00, 21);
        NotificationScope notificationScopeA00 = C49662Nsw.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 4);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxMessengerPSIJNI.dispatchVOOOOOO(15, mailbox, this.A04, this.A03, this.A02, this.A05, notificationScopeA00);
    }
}
