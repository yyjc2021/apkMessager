package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;
import com.facebook.sdk.mca.MailboxSDK$Reply;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Gxu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35671Gxu implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ LoggingOption A03;
    public final /* synthetic */ MailboxSDK$MediaSendOptions A04;
    public final /* synthetic */ MailboxSDK$Reply A05;
    public final /* synthetic */ C877146l A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ Number A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;

    public C35671Gxu(MailboxFutureImpl mailboxFutureImpl, C1070751e c1070751e, LoggingOption loggingOption, MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions, MailboxSDK$Reply mailboxSDK$Reply, C877146l c877146l, Number number, Number number2, Number number3, Number number4, String str, String str2, String str3, String str4, int i) {
        this.A06 = c877146l;
        this.A00 = i;
        this.A01 = mailboxFutureImpl;
        this.A02 = c1070751e;
        this.A0E = str;
        this.A0D = str2;
        this.A0A = number;
        this.A0C = str3;
        this.A09 = number2;
        this.A07 = number3;
        this.A08 = number4;
        this.A05 = mailboxSDK$Reply;
        this.A04 = mailboxSDK$MediaSendOptions;
        this.A03 = loggingOption;
        this.A0B = str4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        L7B l7b = C877146l.A00;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(l7b, this.A01, mailbox);
        String strA1G = ECF.A1G(l7b, 25);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 21);
        this.A02.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVOOOOOOOOOOOOOOOOOO(11, mailbox, this.A0E, this.A0D, this.A0A, this.A0C, this.A09, null, null, this.A07, this.A08, this.A05, this.A04, this.A03, null, this.A0B, null, notificationScopeA00, notificationScopeListenForTaskCompletion);
    }
}
