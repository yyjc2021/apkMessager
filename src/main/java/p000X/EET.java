package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDK$Reply;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* loaded from: classes7.dex */
public final class EET implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ LoggingOption A04;
    public final /* synthetic */ MailboxSDK$Reply A05;
    public final /* synthetic */ C877146l A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public EET(MailboxFutureImpl mailboxFutureImpl, C1070751e c1070751e, LoggingOption loggingOption, MailboxSDK$Reply mailboxSDK$Reply, C877146l c877146l, String str, String str2, int i, int i2) {
        this.A06 = c877146l;
        this.A00 = i;
        this.A02 = mailboxFutureImpl;
        this.A03 = c1070751e;
        this.A01 = i2;
        this.A08 = str;
        this.A07 = str2;
        this.A05 = mailboxSDK$Reply;
        this.A04 = loggingOption;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        L7B l7b = C877146l.A00;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(l7b, this.A02, mailbox);
        String strA1G = ECF.A1G(l7b, 25);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 23);
        this.A03.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVIOOOOOOO(15, this.A01, mailbox, this.A08, this.A07, this.A05, this.A04, notificationScopeA00, notificationScopeListenForTaskCompletion);
    }
}
