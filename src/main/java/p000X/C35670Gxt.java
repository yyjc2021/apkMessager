package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDK$MentionsParams;
import com.facebook.sdk.mca.MailboxSDK$XMASendOptions;
import com.facebook.sdk.mca.MailboxSDK$XMASenderCopyOptions;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Gxt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35670Gxt implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ LoggingOption A04;
    public final /* synthetic */ MailboxSDK$MentionsParams A05;
    public final /* synthetic */ MailboxSDK$XMASendOptions A06;
    public final /* synthetic */ MailboxSDK$XMASenderCopyOptions A07;
    public final /* synthetic */ C877146l A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;

    public C35670Gxt(MailboxFutureImpl mailboxFutureImpl, C1070751e c1070751e, LoggingOption loggingOption, MailboxSDK$MentionsParams mailboxSDK$MentionsParams, MailboxSDK$XMASendOptions mailboxSDK$XMASendOptions, MailboxSDK$XMASenderCopyOptions mailboxSDK$XMASenderCopyOptions, C877146l c877146l, Number number, String str, String str2, String str3, String str4, int i, int i2) {
        this.A08 = c877146l;
        this.A00 = i;
        this.A02 = mailboxFutureImpl;
        this.A03 = c1070751e;
        this.A01 = i2;
        this.A0D = str;
        this.A0C = str2;
        this.A0B = str3;
        this.A09 = number;
        this.A06 = mailboxSDK$XMASendOptions;
        this.A07 = mailboxSDK$XMASenderCopyOptions;
        this.A04 = loggingOption;
        this.A05 = mailboxSDK$MentionsParams;
        this.A0A = str4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        L7B l7b = C877146l.A00;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(l7b, this.A02, mailbox);
        String strA1G = ECF.A1G(l7b, 25);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 24);
        this.A03.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVIOOOOOOOOOOOO(17, this.A01, mailbox, this.A0D, this.A0C, this.A0B, this.A09, this.A06, this.A07, this.A04, this.A05, this.A0A, notificationScopeA00, notificationScopeListenForTaskCompletion);
    }
}
