package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.S0l */
/* loaded from: classes11.dex */
public final class C56317S0l implements MailboxCallback {

    /* renamed from: $t */
    public final int f3297$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    @NeverInline
    public C56317S0l(Object obj, Object obj2, String str, int i, int i2, long j) {
        this.f3297$t = i2;
        this.A02 = obj2;
        this.A03 = obj;
        this.A00 = i;
        this.A01 = j;
        this.A04 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i2;
        switch (this.f3297$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 70);
                str = "MCAMailboxPublicChats";
                str2 = "FetchDiscoverableChatParticipants";
                i2 = 1;
                L7B l7b = SJ0.A00;
                break;
            case 1:
                Mailbox mailbox2 = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                String strA1G = ECF.A1G(C877146l.A00, 44);
                NotificationScope notificationScopeA00 = C56243Rys.A00(mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA1G, 42);
                ECF.A1U(notificationScopeA00, this.A03, strA1G);
                MailboxSDKJNI.dispatchVJOOOO(98, this.A01, mailbox2, this.A04, null, notificationScopeA00);
                return;
            case 2:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 16);
                str = "MCAMailboxTam";
                str2 = "TamClientThreadSessionDeactivate";
                i2 = 1;
                L7B l7b2 = C37781kC.A00;
                break;
            default:
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
    }
}
