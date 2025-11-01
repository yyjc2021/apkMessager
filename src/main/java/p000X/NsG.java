package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.threaddetails.mca.MailboxThreadDetailsJNI;

/* loaded from: classes9.dex */
public final class NsG implements MailboxCallback {

    /* renamed from: $t */
    public final int f2922$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public NsG(int i, int i2, long j, Object obj, Object obj2, Object obj3) {
        this.f2922$t = i2;
        this.A02 = obj3;
        this.A03 = obj;
        this.A00 = i;
        this.A01 = j;
        this.A04 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        PrivacyContext privacyContext;
        L7S l7sA00;
        NotificationScope notificationScope;
        String str;
        String str2;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f2922$t) {
            case 0:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullable = new MailboxNullable(null);
                PrivacyContext privacyContext2 = (PrivacyContext) this.A04;
                L7S l7sA002 = L7S.A00(this, 72);
                L7B l7b = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullable, 0, 1, null, privacyContext2, "MCAMailboxTam", "TamClientJoinGroupThreadUsingGroupInviteCode", l7sA002);
                return;
            case 1:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                l7sA00 = L7S.A00(this, 75);
                notificationScope = null;
                str = "MCAMailboxTam";
                str2 = "TamClientThreadSessionNavigateThreadDetails";
                i2 = 1;
                L7B l7b2 = C37781kC.A00;
                break;
            case 2:
                String strA1G = ECF.A1G(C46267LvJ.A00, 7);
                NotificationScope notificationScopeA00 = C49662Nsw.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 11);
                ECF.A1U(notificationScopeA00, this.A03, strA1G);
                MailboxThreadDetailsJNI.dispatchVIJOOO(0, this.A00, this.A01, mailbox, this.A04, notificationScopeA00);
                return;
            case 3:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, new MailboxNullable(null), 0, 0, null, (PrivacyContext) this.A04, "MCAMailboxUserControls", "GetUserControlActionState", L7S.A00(this, 81));
                return;
            default:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                l7sA00 = L7S.A00(this, 82);
                notificationScope = null;
                str = "MCAMailboxUserControls";
                str2 = "PerformUserControlAction";
                i2 = 1;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, privacyContext, str, str2, l7sA00);
    }
}
