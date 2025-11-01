package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Gxk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35661Gxk implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ LoggingOption A02;
    public final /* synthetic */ C877146l A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;

    public C35661Gxk(C1070751e c1070751e, LoggingOption loggingOption, C877146l c877146l, Number number, String str, String str2, String str3, String str4, String str5, int i) {
        this.A03 = c877146l;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A06 = str;
        this.A09 = str2;
        this.A07 = str3;
        this.A04 = number;
        this.A02 = loggingOption;
        this.A08 = str4;
        this.A05 = str5;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        String strA1G = ECF.A1G(C877146l.A00, 11);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 32);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVOOOOOOOOOZ(52, mailbox, this.A06, this.A09, this.A07, this.A04, this.A02, this.A08, this.A05, notificationScopeA00, false);
    }
}
