package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDK$SendTextMessageOptionalParams;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.5ya */
/* loaded from: classes4.dex */
public final class C126975ya implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ LoggingOption A03;
    public final /* synthetic */ MailboxSDK$SendTextMessageOptionalParams A04;
    public final /* synthetic */ C877146l A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public C126975ya(MailboxFutureImpl mailboxFutureImpl, C1070751e c1070751e, LoggingOption loggingOption, MailboxSDK$SendTextMessageOptionalParams mailboxSDK$SendTextMessageOptionalParams, C877146l c877146l, String str, String str2, int i) {
        this.A05 = c877146l;
        this.A00 = i;
        this.A01 = mailboxFutureImpl;
        this.A02 = c1070751e;
        this.A07 = str;
        this.A06 = str2;
        this.A04 = mailboxSDK$SendTextMessageOptionalParams;
        this.A03 = loggingOption;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        L7B l7b = C877146l.A00;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(l7b, this.A01, mailbox);
        String str = (String) l7b.A00(26);
        NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new C187808sb(str, this, 3), str, 1);
        this.A02.setNotification(str, notificationScopeA01);
        MailboxSDKJNI.dispatchVOOOOOOO(69, mailbox, this.A07, this.A06, this.A04, this.A03, notificationScopeA01, notificationScopeListenForTaskCompletion);
    }
}
