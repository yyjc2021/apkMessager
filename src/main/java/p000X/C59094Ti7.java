package p000X;

import com.facebook.forwarding.mca.MailboxForwardingJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.Ti7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59094Ti7 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C56577SIr A04;
    public final /* synthetic */ MailboxFutureImpl A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;

    public C59094Ti7(C56577SIr c56577SIr, MailboxFutureImpl mailboxFutureImpl, Number number, String str, String str2, String str3, String str4, String str5, int i, long j, long j2, long j3) {
        this.A04 = c56577SIr;
        this.A05 = mailboxFutureImpl;
        this.A00 = i;
        this.A02 = j;
        this.A03 = j2;
        this.A01 = j3;
        this.A07 = str;
        this.A0A = str2;
        this.A09 = str3;
        this.A06 = number;
        this.A0B = str4;
        this.A08 = str5;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(C56577SIr.A00, 3);
        NotificationScope notificationScopeA00 = C56243Rys.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 38);
        this.A05.setNotification(strA1G, notificationScopeA00);
        MailboxForwardingJNI.dispatchVIIIJJJOOOOOOOOOOOOOOZ(0, 4096, 4096, this.A00, this.A02, this.A03, this.A01, mailbox, this.A07, this.A0A, null, null, null, this.A09, null, null, null, this.A06, this.A0B, this.A08, notificationScopeA00, false);
    }
}
