package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;
import java.util.Date;

/* loaded from: classes9.dex */
public final class NsJ implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ C877146l A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Date A05;

    public NsJ(C1070751e c1070751e, C877146l c877146l, String str, Date date, int i, int i2) {
        this.A03 = c877146l;
        this.A01 = i;
        this.A02 = c1070751e;
        this.A00 = i2;
        this.A04 = str;
        this.A05 = date;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(AbstractC44810L6p.A0O(this.A01), 19);
        NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 58);
        this.A02.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVIOOOO(83, this.A00, mailbox, this.A04, this.A05, notificationScopeA00);
    }
}
