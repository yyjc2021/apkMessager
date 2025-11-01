package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.Attachment;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Gxv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35672Gxv implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ Attachment A04;
    public final /* synthetic */ C877146l A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ boolean A0E;

    public C35672Gxv(C1070751e c1070751e, Attachment attachment, C877146l c877146l, Number number, Number number2, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, long j, boolean z) {
        this.A05 = c877146l;
        this.A01 = i;
        this.A03 = c1070751e;
        this.A00 = i2;
        this.A02 = j;
        this.A04 = attachment;
        this.A0C = str;
        this.A0B = str2;
        this.A0A = str3;
        this.A07 = number;
        this.A09 = str4;
        this.A0D = str5;
        this.A06 = number2;
        this.A08 = str6;
        this.A0E = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA0f = ECJ.A0f(this.A01);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA0f, 33);
        this.A03.setNotification(strA0f, notificationScopeA00);
        MailboxSDKJNI.dispatchVIJOOOOOOOOOOOOOZZ(63, this.A00, this.A02, mailbox, this.A04, this.A0C, this.A0B, this.A0A, this.A07, null, this.A09, this.A0D, this.A06, this.A08, null, notificationScopeA00, true, this.A0E);
    }
}
