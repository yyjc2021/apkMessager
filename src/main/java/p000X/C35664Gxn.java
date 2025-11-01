package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDK$Reply;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Gxn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35664Gxn implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ LoggingOption A03;
    public final /* synthetic */ MailboxSDK$Reply A04;
    public final /* synthetic */ C877146l A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;

    public C35664Gxn(MailboxFutureImpl mailboxFutureImpl, C1070751e c1070751e, LoggingOption loggingOption, MailboxSDK$Reply mailboxSDK$Reply, C877146l c877146l, Number number, String str, String str2, String str3, String str4, String str5, int i) {
        this.A05 = c877146l;
        this.A00 = i;
        this.A01 = mailboxFutureImpl;
        this.A02 = c1070751e;
        this.A0B = str;
        this.A0A = str2;
        this.A08 = str3;
        this.A09 = str4;
        this.A07 = str5;
        this.A06 = number;
        this.A04 = mailboxSDK$Reply;
        this.A03 = loggingOption;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        L7B l7b = C877146l.A00;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(l7b, this.A01, mailbox);
        String strA1G = ECF.A1G(l7b, 25);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 19);
        this.A02.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVOOOOOOOOOOOOO(7, mailbox, this.A0B, this.A0A, this.A08, this.A09, null, this.A07, null, this.A06, this.A04, this.A03, notificationScopeA00, notificationScopeListenForTaskCompletion);
    }
}
