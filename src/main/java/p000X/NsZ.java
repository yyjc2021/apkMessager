package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.payments.mca.MailboxPaymentsJNI;

/* loaded from: classes9.dex */
public final class NsZ implements MailboxCallback {
    public final /* synthetic */ MailboxFutureImpl A00;
    public final /* synthetic */ C46264LvG A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public NsZ(MailboxFutureImpl mailboxFutureImpl, C46264LvG c46264LvG, Number number, Number number2, Number number3, String str, String str2, String str3, String str4) {
        this.A01 = c46264LvG;
        this.A00 = mailboxFutureImpl;
        this.A04 = number;
        this.A03 = number2;
        this.A05 = str;
        this.A02 = number3;
        this.A07 = str2;
        this.A06 = str3;
        this.A08 = str4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C46264LvG.A00, 32);
        NotificationScope notificationScopeA00 = C44816L6x.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G, 19);
        this.A00.setNotification(strA1G, notificationScopeA00);
        MailboxPaymentsJNI.dispatchVOOOOOOOOOOOO(2, accountSession, this.A04, null, this.A03, this.A05, this.A02, this.A07, null, this.A06, this.A08, null, notificationScopeA00);
    }
}
