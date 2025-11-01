package p000X;

import android.net.Uri;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;
import com.facebook.sdk.mca.MailboxSDK$Reply;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Gxx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35674Gxx implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ LoggingOption A04;
    public final /* synthetic */ MailboxSDK$MediaSendOptions A05;
    public final /* synthetic */ MailboxSDK$Reply A06;
    public final /* synthetic */ C877146l A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ Number A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;
    public final /* synthetic */ String A0F;
    public final /* synthetic */ String A0G;

    public C35674Gxx(Uri uri, MailboxFutureImpl mailboxFutureImpl, C1070751e c1070751e, LoggingOption loggingOption, MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions, MailboxSDK$Reply mailboxSDK$Reply, C877146l c877146l, Number number, Number number2, Number number3, String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.A07 = c877146l;
        this.A00 = i;
        this.A02 = mailboxFutureImpl;
        this.A03 = c1070751e;
        this.A0G = str;
        this.A0F = str2;
        this.A01 = uri;
        this.A08 = number;
        this.A0D = str3;
        this.A0E = str4;
        this.A09 = number2;
        this.A0A = number3;
        this.A06 = mailboxSDK$Reply;
        this.A05 = mailboxSDK$MediaSendOptions;
        this.A04 = loggingOption;
        this.A0B = str5;
        this.A0C = str6;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        L7B l7b = C877146l.A00;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(l7b, this.A02, mailbox);
        String strA1G = ECF.A1G(l7b, 25);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 20);
        this.A03.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVOOOOOOOOOOOOOOOOO(9, mailbox, this.A0G, this.A0F, this.A01, this.A08, this.A0D, this.A0E, this.A09, this.A0A, this.A06, this.A05, this.A04, null, this.A0B, this.A0C, notificationScopeA00, notificationScopeListenForTaskCompletion);
    }
}
