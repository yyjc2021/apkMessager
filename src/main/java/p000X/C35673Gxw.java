package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDK$XMASendOptions;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Gxw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35673Gxw implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ LoggingOption A03;
    public final /* synthetic */ MailboxSDK$XMASendOptions A04;
    public final /* synthetic */ C877146l A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ boolean A0D;
    public final /* synthetic */ boolean A0E;
    public final /* synthetic */ byte[] A0F;

    public C35673Gxw(MailboxFutureImpl mailboxFutureImpl, C1070751e c1070751e, LoggingOption loggingOption, MailboxSDK$XMASendOptions mailboxSDK$XMASendOptions, C877146l c877146l, Number number, String str, String str2, String str3, String str4, String str5, String str6, byte[] bArr, int i, boolean z, boolean z2) {
        this.A05 = c877146l;
        this.A00 = i;
        this.A01 = mailboxFutureImpl;
        this.A02 = c1070751e;
        this.A09 = str;
        this.A0C = str2;
        this.A0A = str3;
        this.A06 = number;
        this.A0F = bArr;
        this.A08 = str4;
        this.A04 = mailboxSDK$XMASendOptions;
        this.A07 = str5;
        this.A03 = loggingOption;
        this.A0B = str6;
        this.A0E = z;
        this.A0D = z2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        L7B l7b = C877146l.A00;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(l7b, this.A01, mailbox);
        String strA1G = ECF.A1G(l7b, 11);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 31);
        this.A02.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVOOOOOOOOOOOOOOOZZ(51, mailbox, this.A09, this.A0C, this.A0A, null, this.A06, this.A0F, null, this.A08, this.A04, this.A07, this.A03, this.A0B, notificationScopeA00, notificationScopeListenForTaskCompletion, this.A0E, this.A0D);
    }
}
