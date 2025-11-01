package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* loaded from: classes7.dex */
public final class Gx4 implements MailboxCallback {
    public final /* synthetic */ C2S9 A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ List A05;

    public Gx4(C2S9 c2s9, MailboxFutureImpl mailboxFutureImpl, String str, String str2, String str3, List list) {
        this.A00 = c2s9;
        this.A01 = mailboxFutureImpl;
        this.A05 = list;
        this.A04 = str;
        this.A03 = str2;
        this.A02 = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(C2S9.A00, 24);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 3);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxCoreJNI.dispatchVOOOOOOO(47, mailbox, this.A05, this.A04, null, this.A03, this.A02, notificationScopeA00);
    }
}
