package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* loaded from: classes9.dex */
public final class NsA implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ C877146l A04;

    public NsA(C1070751e c1070751e, C877146l c877146l, int i, int i2, long j) {
        this.A04 = c877146l;
        this.A01 = i;
        this.A03 = c1070751e;
        this.A00 = i2;
        this.A02 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(AbstractC44810L6p.A0O(this.A01), 14);
        NotificationScope notificationScopeA00 = C49662Nsw.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 9);
        this.A03.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVIJOO(25, this.A00, this.A02, mailbox, notificationScopeA00);
    }
}
