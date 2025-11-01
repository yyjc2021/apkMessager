package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.Attachment;
import com.facebook.msys.mci.VideoEdits;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Gxz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35676Gxz implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ Attachment A04;
    public final /* synthetic */ VideoEdits A05;
    public final /* synthetic */ C877146l A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;
    public final /* synthetic */ String A0F;
    public final /* synthetic */ boolean A0G;
    public final /* synthetic */ boolean A0H;
    public final /* synthetic */ boolean A0I;
    public final /* synthetic */ boolean A0J;

    public C35676Gxz(C1070751e c1070751e, Attachment attachment, VideoEdits videoEdits, C877146l c877146l, Number number, Number number2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A06 = c877146l;
        this.A01 = i;
        this.A03 = c1070751e;
        this.A00 = i2;
        this.A02 = j;
        this.A04 = attachment;
        this.A0D = str;
        this.A0E = str2;
        this.A0C = str3;
        this.A0B = str4;
        this.A08 = number;
        this.A0A = str5;
        this.A05 = videoEdits;
        this.A0F = str6;
        this.A07 = number2;
        this.A09 = str7;
        this.A0J = z;
        this.A0I = z2;
        this.A0H = z3;
        this.A0G = z4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA0f = ECJ.A0f(this.A01);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA0f, 37);
        this.A03.setNotification(strA0f, notificationScopeA00);
        MailboxSDKJNI.dispatchVIJOOOOOOOOOOOOOOOOOZZZZZZ(70, this.A00, this.A02, mailbox, this.A04, this.A0D, this.A0E, this.A0C, this.A0B, this.A08, null, this.A0A, this.A05, this.A0F, this.A07, this.A09, null, null, null, notificationScopeA00, true, this.A0J, true, this.A0I, this.A0H, this.A0G);
    }
}
