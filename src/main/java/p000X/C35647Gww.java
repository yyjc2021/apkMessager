package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.stories.mca.MailboxStoriesJNI;

/* renamed from: X.Gww */
/* loaded from: classes7.dex */
public final class C35647Gww implements MailboxCallback {

    /* renamed from: $t */
    public final int f1965$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C35647Gww(Object obj, Object obj2, String str, int i, long j) {
        this.f1965$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = str;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object g57;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String strA00;
        String str;
        int i;
        int i2;
        switch (this.f1965$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null) {
                    Object obj2 = mailboxNullable.value;
                    String str2 = (String) obj2;
                    if (str2 != null) {
                        C32129EzT c32129EzT = (C32129EzT) this.A02;
                        if (obj2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C32129EzT.A01(c32129EzT, str2, this.A03, this.A00);
                        return;
                    }
                }
                HRT.A00((HRT) this.A01, "Failed to decrypt location using key");
                return;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                g57 = new G57();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 161);
                strA00 = "MCAMailboxReplyReminder";
                str = "EligibleClientMessagesForReminder";
                i = 0;
                i2 = 1;
                L7B l7b = C5Y9.A00;
                break;
            case 2:
                Mailbox mailbox2 = (Mailbox) obj;
                String strA1G = ECF.A1G(C2TU.A00, 9);
                NotificationScope notificationScopeA00 = ECO.A00(mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA1G, 43);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                MailboxStoriesJNI.dispatchVJOOO(3, this.A00, mailbox2, this.A03, notificationScopeA00);
                return;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                g57 = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 59);
                strA00 = AbstractC56223RyW.A00(79);
                str = "TamQueryReportShim";
                i = 0;
                i2 = 1;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, g57, i, i2, strA00, str, dbConnectionResolutionCallbackA02);
    }
}
