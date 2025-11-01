package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.Gxs */
/* loaded from: classes7.dex */
public final class C35669Gxs implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C2S9 A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;

    public C35669Gxs(C2S9 c2s9, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, long j) {
        this.A02 = c2s9;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A09 = str;
        this.A0A = str2;
        this.A06 = str3;
        this.A04 = number;
        this.A0B = str4;
        this.A05 = number2;
        this.A0D = str5;
        this.A0C = str6;
        this.A07 = str7;
        this.A08 = str8;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(C2S9.A00, 44);
        NotificationScope notificationScopeA00 = C35687Gyl.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 6);
        this.A03.setNotification(strA1G, notificationScopeA00);
        MailboxCoreJNI.dispatchVIJOOOOOOOOOOOOOOO(23, this.A00, this.A01, mailbox, this.A09, this.A0A, null, this.A06, this.A04, null, this.A0B, this.A05, notificationScopeA00, this.A0D, this.A0C, this.A07, null, this.A08);
    }
}
