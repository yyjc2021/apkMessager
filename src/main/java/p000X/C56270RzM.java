package p000X;

import com.facebook.analyticslogging.mca.MailboxAnalyticsLoggingJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.RzM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56270RzM implements MailboxCallback {

    /* renamed from: $t */
    public final int f3281$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C56270RzM(int i, Object obj, Object obj2, boolean z) {
        this.f3281$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        C56229Ryd c56229RydA00;
        String str;
        String str2;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3281$t) {
            case 0:
                String strA1G = ECF.A1G(C50G.A00, 1);
                NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new C56243Rys(strA1G, this, 14), strA1G, 1);
                ECF.A1U(notificationScopeA01, this.A01, strA1G);
                MailboxAnalyticsLoggingJNI.dispatchVOOZ(1, mailbox, notificationScopeA01, this.A02);
                return;
            case 1:
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                c56229RydA00 = C56229Ryd.A00(this, 28);
                str = "MCAMailboxMessageRequest";
                str2 = "SetSupportsE2EEGroupMessageRequests";
                i2 = 1;
                L7B l7b = C122585pq.A00;
                break;
            default:
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                c56229RydA00 = C56229Ryd.A00(this, 71);
                str = "MCAMailboxPushNotifications";
                str2 = "OptimisticallyUpdateBackgroundAccountNotifEnabledV2";
                i2 = 1;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, c56229RydA00);
    }
}
