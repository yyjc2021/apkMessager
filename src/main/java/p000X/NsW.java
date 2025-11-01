package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* loaded from: classes9.dex */
public final class NsW implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ LoggingOption A03;
    public final /* synthetic */ C877146l A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public NsW(C1070751e c1070751e, LoggingOption loggingOption, C877146l c877146l, Number number, String str, String str2, int i, long j) {
        this.A04 = c877146l;
        this.A00 = i;
        this.A02 = c1070751e;
        this.A01 = j;
        this.A07 = str;
        this.A06 = str2;
        this.A05 = number;
        this.A03 = loggingOption;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 27);
        NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 42);
        this.A02.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVJOOOOOOOOO(53, this.A01, mailbox, this.A07, null, this.A06, this.A05, null, this.A03, null, notificationScopeA00);
    }
}
