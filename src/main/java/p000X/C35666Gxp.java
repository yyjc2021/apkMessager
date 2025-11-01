package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.Attachment;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Gxp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35666Gxp implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ Attachment A03;
    public final /* synthetic */ C877146l A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;

    public C35666Gxp(C1070751e c1070751e, Attachment attachment, C877146l c877146l, Number number, Number number2, String str, String str2, String str3, String str4, String str5, int i, long j) {
        this.A04 = c877146l;
        this.A00 = i;
        this.A02 = c1070751e;
        this.A01 = j;
        this.A03 = attachment;
        this.A0A = str;
        this.A0B = str2;
        this.A09 = str3;
        this.A08 = str4;
        this.A06 = number;
        this.A05 = number2;
        this.A07 = str5;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA0f = ECJ.A0f(this.A00);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA0f, 35);
        this.A02.setNotification(strA0f, notificationScopeA00);
        MailboxSDKJNI.dispatchVJOOOOOOOOOO(65, this.A01, mailbox, this.A03, this.A0A, this.A0B, this.A09, this.A08, this.A06, this.A05, this.A07, notificationScopeA00);
    }
}
