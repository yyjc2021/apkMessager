package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* loaded from: classes9.dex */
public final class NsI implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ LoggingOption A02;
    public final /* synthetic */ C877146l A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public NsI(C1070751e c1070751e, LoggingOption loggingOption, C877146l c877146l, String str, String str2, int i) {
        this.A03 = c877146l;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A05 = str;
        this.A04 = str2;
        this.A02 = loggingOption;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 29);
        NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 49);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVOOOOO(61, mailbox, this.A05, this.A04, this.A02, notificationScopeA00);
    }
}
