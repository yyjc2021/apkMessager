package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.payments.mca.MailboxPaymentsJNI;
import com.facebook.reportingsdk.mca.MailboxReportingSDKJNI;

/* loaded from: classes9.dex */
public final class NsV implements MailboxCallback {

    /* renamed from: $t */
    public final int f2929$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;
    public final String A06;

    public NsV(Object obj, Object obj2, Object obj3, Object obj4, String str, String str2, String str3, int i) {
        this.f2929$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A06 = str;
        this.A03 = obj3;
        this.A02 = obj4;
        this.A05 = str2;
        this.A04 = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f2929$t != 0) {
            Mailbox mailbox = (Mailbox) obj;
            String strA1G = ECF.A1G(C46265LvH.A00, 3);
            NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 24);
            ECF.A1U(notificationScopeA00, this.A02, strA1G);
            MailboxReportingSDKJNI.dispatchVOOOOOOO(5, mailbox, this.A05, this.A03, this.A06, this.A01, this.A04, notificationScopeA00);
            return;
        }
        AccountSession accountSession = (AccountSession) obj;
        String strA1G2 = ECF.A1G(C46264LvG.A00, 3);
        NotificationScope notificationScopeA01 = accountSession.getSessionedNotificationCenterCallbackManager().A01(new C44816L6x(strA1G2, this, 18), strA1G2, 1);
        ECF.A1U(notificationScopeA01, this.A01, strA1G2);
        MailboxPaymentsJNI.dispatchVOOOOOOO(1, accountSession, this.A06, this.A03, this.A02, this.A05, this.A04, notificationScopeA01);
    }
}
