package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Nsb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49641Nsb implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ C877146l A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    @NeverInline
    public C49641Nsb(C1070751e c1070751e, C877146l c877146l, Number number, String str, String str2, String str3, String str4, int i, int i2) {
        this.A03 = c877146l;
        this.A01 = i;
        this.A02 = c1070751e;
        this.A00 = i2;
        this.A08 = str;
        this.A05 = str2;
        this.A06 = str3;
        this.A04 = number;
        this.A07 = str4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(AbstractC44810L6p.A0O(this.A01), 61);
        NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 32);
        this.A02.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVIOOOOOOOO(22, this.A00, mailbox, this.A08, this.A05, this.A06, this.A04, this.A07, null, notificationScopeA00);
    }
}
