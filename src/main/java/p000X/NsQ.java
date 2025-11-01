package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes9.dex */
public final class NsQ implements MailboxCallback {
    public final /* synthetic */ C2S9 A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;

    public NsQ(C2S9 c2s9, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, Number number4, Number number5, Number number6) {
        this.A00 = c2s9;
        this.A01 = mailboxFutureImpl;
        this.A07 = number;
        this.A06 = number2;
        this.A04 = number3;
        this.A05 = number4;
        this.A03 = number5;
        this.A02 = number6;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(C2S9.A00, 28);
        NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 7);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxCoreJNI.dispatchVOOOOOOOOZZ(46, mailbox, this.A07, this.A06, this.A04, this.A05, this.A03, this.A02, notificationScopeA00, true, false);
    }
}
