package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* loaded from: classes9.dex */
public final class Ns9 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ C877146l A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public Ns9(C1070751e c1070751e, C877146l c877146l, String str, String str2, int i) {
        this.A02 = c877146l;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A03 = str;
        this.A04 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 43);
        NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 30);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVOOOO(94, mailbox, this.A03, this.A04, notificationScopeA00);
    }
}
