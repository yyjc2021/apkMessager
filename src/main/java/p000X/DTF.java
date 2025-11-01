package p000X;

import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DTF implements MailboxCallback {

    /* renamed from: $t */
    public final int f1340$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public DTF(int i, long j, long j2, Object obj, Object obj2, Object obj3) {
        this.f1340$t = i;
        this.A02 = obj;
        this.A03 = obj2;
        this.A04 = obj3;
        this.A00 = j;
        this.A01 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        PrivacyContext privacyContext;
        ECV ecv;
        NotificationScope notificationScopeListenForTaskCompletion;
        String str;
        String str2;
        int i2;
        switch (this.f1340$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                ecv = new ECV(this, 29);
                notificationScopeListenForTaskCompletion = null;
                str = "MCAMailboxCommunity";
                str2 = "IssueCommunityDirectInvitePresetFetch";
                i2 = 1;
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeListenForTaskCompletion, privacyContext, str, str2, ecv);
                break;
            case 1:
                C5RU c5ru = (C5RU) obj;
                int i3 = c5ru.A00;
                C26189CXi c26189CXi = (C26189CXi) this.A04;
                if (i3 != 0) {
                    ((C27849D9s) C273418w.A0D(c26189CXi.A04)).A03(c26189CXi.A02, (CommunityMessagingInviteLinkData) this.A03, c26189CXi.A09, C0RG.A01, 0L);
                    break;
                } else {
                    long j = this.A01;
                    long j2 = this.A00;
                    CommunityMessagingInviteLinkData communityMessagingInviteLinkData = (CommunityMessagingInviteLinkData) this.A03;
                    String str3 = communityMessagingInviteLinkData.A0G;
                    Long lA0c = str3 != null ? C18O.A0c(str3) : null;
                    Function1 function1 = c26189CXi.A0B;
                    C29115DnO c29115DnO = new C29115DnO(c26189CXi, communityMessagingInviteLinkData, c5ru, (Function0) this.A02, j, j2);
                    C24750yX.A0G(function1, 3);
                    C27849D9s c27849D9s = (C27849D9s) C273418w.A0D(c26189CXi.A04);
                    c27849D9s.A00 = C273418w.A01(c27849D9s.A03);
                    C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A04(c26189CXi.A00, c26189CXi.A03, 65699);
                    c52742Wq.A0C(new C30259EFm(0, c26189CXi, c29115DnO, c52742Wq, function1, lA0c), j, j2);
                    break;
                }
            case 2:
                mailbox = (Mailbox) obj;
                notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(F89.A00, (MailboxFutureImpl) this.A04, mailbox);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                ecv = new ECV(this, 134);
                privacyContext = null;
                str = "MCAMailboxPinnedThreads";
                str2 = "OptimisticPinThreadForCommunityUser";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeListenForTaskCompletion, privacyContext, str, str2, ecv);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(F89.A00, (MailboxFutureImpl) this.A04, mailbox);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                ecv = new ECV(this, 136);
                privacyContext = null;
                str = "MCAMailboxPinnedThreads";
                str2 = "OptimisticallyInsertOrUpdatePinnedThread";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeListenForTaskCompletion, privacyContext, str, str2, ecv);
                break;
        }
    }
}
