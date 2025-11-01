package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes7.dex */
public final class ENI implements MailboxCallback {

    /* renamed from: $t */
    public final int f1697$t;
    public final int A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public ENI(int i, int i2, long j, long j2, Object obj, Object obj2, Object obj3) {
        this.f1697$t = i2;
        this.A03 = obj;
        this.A04 = obj2;
        this.A05 = obj3;
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ECV ecvA02;
        NotificationScope notificationScope;
        String str;
        String str2;
        int i;
        int i2 = this.f1697$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A04;
        PrivacyContext privacyContext = (PrivacyContext) this.A05;
        if (i2 != 0) {
            ecvA02 = ECV.A02(this, 76);
            notificationScope = null;
            str = "MCAMailboxCommunityMessagingPresence";
            str2 = "ReportAndFetchAggregatedCoPresenceCountsForCommunityChat";
            i = 1;
        } else {
            ecvA02 = ECV.A02(this, 37);
            notificationScope = null;
            str = "MCAMailboxCommunity";
            str2 = "PromoteOrDemoteCommunityMember";
            i = 1;
            L7B l7b = C52742Wq.A00;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, i, notificationScope, privacyContext, str, str2, ecvA02);
    }
}
