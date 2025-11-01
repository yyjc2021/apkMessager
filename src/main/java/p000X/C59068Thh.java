package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.Thh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59068Thh implements MailboxCallback {

    /* renamed from: $t */
    public final int f3398$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    public C59068Thh(int i, long j, long j2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f3398$t = i;
        this.A02 = obj;
        this.A05 = obj2;
        this.A03 = obj3;
        this.A04 = obj4;
        this.A00 = j;
        this.A01 = j2;
        this.A06 = obj5;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        PrivacyContext privacyContext;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3398$t) {
            case 0:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C52742Wq.A00, mailbox, this.A05);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 74);
                str = "MCAMailboxCommunity";
                str2 = "RejectSinglePendingMemberRequest";
                break;
            case 1:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C52742Wq.A00, mailbox, this.A05);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 94);
                str = "MCAMailboxCommunity";
                str2 = "AcceptSinglePendingMemberRequest";
                break;
            default:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C56582SIw.A00, mailbox, this.A06);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 56);
                privacyContext = null;
                str = "MCAMailboxPolls";
                str2 = "IssuePollUpdateForThread";
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, notificationScopeA0Z, privacyContext, str, str2, dbConnectionResolutionCallbackA00);
    }
}
