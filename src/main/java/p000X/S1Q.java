package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes11.dex */
public final class S1Q implements MailboxCallback {

    /* renamed from: $t */
    public final int f3306$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public S1Q(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f3306$t = i;
        this.A01 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        C56231Ryf c56231RyfA00;
        String str;
        String str2;
        int i2;
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl2;
        int i3;
        Object objA0x;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        PrivacyContext privacyContext;
        String str3;
        String str4;
        int i4;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3306$t) {
            case 0:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C52742Wq.A00, mailbox, this.A03);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i3 = 0;
                objA0x = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 53);
                privacyContext = null;
                str3 = "MCAMailboxCommunity";
                str4 = "FetchPendingAdmodReviewCount";
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, objA0x, i3, i4, notificationScopeA0Z, privacyContext, str3, str4, dbConnectionResolutionCallbackA00);
                return;
            case 1:
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56231RyfA00 = C56231Ryf.A00(this, 71);
                str = "MCAMailboxCommunity";
                str2 = "OptimisticUpdateThreadJoinRequestApprovalSetting";
                i2 = 1;
                L7B l7b = C52742Wq.A00;
                break;
            case 2:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c56231RyfA00 = C56231Ryf.A00(this, MinidumpReader.MODULE_FULL_SIZE);
                str = "MCAMailboxCore";
                str2 = "VerifyThreadRowExists";
                i2 = 1;
                L7B l7b2 = C2S9.A00;
                break;
            default:
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                notificationScopeA0Z = null;
                objA0x = ECF.A0x(null);
                privacyContext = (PrivacyContext) this.A03;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 124);
                str3 = "MCAMailboxStatus";
                str4 = "RichStatusFetchByOwnerId";
                i3 = 0;
                L7B l7b3 = C476027o.A00;
                i4 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, objA0x, i3, i4, notificationScopeA0Z, privacyContext, str3, str4, dbConnectionResolutionCallbackA00);
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, c56231RyfA00);
    }
}
