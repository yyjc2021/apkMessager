package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.Gxq */
/* loaded from: classes7.dex */
public final class C35667Gxq implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C2S9 A04;
    public final /* synthetic */ MailboxFutureImpl A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ boolean A0C;

    public C35667Gxq(C2S9 c2s9, MailboxFutureImpl mailboxFutureImpl, Number number, String str, String str2, String str3, String str4, String str5, int i, long j, long j2, long j3, boolean z) {
        this.A04 = c2s9;
        this.A05 = mailboxFutureImpl;
        this.A00 = i;
        this.A03 = j;
        this.A01 = j2;
        this.A02 = j3;
        this.A0A = str;
        this.A07 = str2;
        this.A06 = number;
        this.A0B = str3;
        this.A08 = str4;
        this.A09 = str5;
        this.A0C = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(C2S9.A00, 44);
        NotificationScope notificationScopeA00 = C35687Gyl.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 5);
        this.A05.setNotification(strA1G, notificationScopeA00);
        MailboxCoreJNI.dispatchVIJJJOOOOOOOOZ(21, this.A00, this.A03, this.A01, this.A02, mailbox, this.A0A, this.A07, this.A06, this.A0B, this.A08, this.A09, notificationScopeA00, this.A0C);
    }
}
