package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.L9t, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44879L9t implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ C877146l A02;
    public final /* synthetic */ Number A03;

    public C44879L9t(C1070751e c1070751e, C877146l c877146l, Number number, int i) {
        this.A02 = c877146l;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A03 = number;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 5);
        NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 31);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVOOOZ(101, mailbox, this.A03, notificationScopeA00, true);
    }
}
