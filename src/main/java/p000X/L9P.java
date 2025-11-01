package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* loaded from: classes9.dex */
public final class L9P implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ LoggingOption A02;
    public final /* synthetic */ C877146l A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;

    public L9P(C1070751e c1070751e, LoggingOption loggingOption, C877146l c877146l, Number number, Number number2, Number number3, String str, String str2, String str3, int i) {
        this.A03 = c877146l;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A09 = str;
        this.A08 = str2;
        this.A05 = number;
        this.A07 = str3;
        this.A04 = number2;
        this.A02 = loggingOption;
        this.A06 = number3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 27);
        NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 43);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVOOOOOOOOO(54, mailbox, this.A09, this.A08, this.A05, this.A07, this.A04, this.A02, this.A06, notificationScopeA00);
    }
}
