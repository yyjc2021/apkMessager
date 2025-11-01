package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes7.dex */
public final class GxE implements MailboxCallback {

    /* renamed from: $t */
    public final int f1975$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public GxE(int i, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1975$t = i;
        this.A04 = obj3;
        this.A02 = obj4;
        this.A01 = obj;
        this.A03 = obj2;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        NotificationScope notificationScopeListenForTaskCompletion;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        ECV ecvA02;
        PrivacyContext privacyContext;
        String str;
        String str2;
        int i2;
        switch (this.f1975$t) {
            case 0:
                mailbox = (Mailbox) obj;
                notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(C52742Wq.A00, (MailboxFutureImpl) this.A04, mailbox);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                ecvA02 = ECV.A02(this, 27);
                privacyContext = null;
                str = "MCAMailboxCommunity";
                str2 = "IssueApplyChatAdminAssistCommandSequences";
                i2 = 1;
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                ecvA02 = ECV.A02(this, 44);
                notificationScopeListenForTaskCompletion = null;
                str = "MCAMailboxCommunity";
                str2 = "SendCMLevelInvites";
                i2 = 1;
                L7B l7b = C52742Wq.A00;
                break;
            case 2:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, false, 0, 1, "MCAMailboxMagicWords", "OptimisticSetThreadMagicWords", ECV.A02(this, 107));
                return;
            default:
                boolean zA1O = AnonymousClass001.A1O(((C5RU) obj).A00);
                C82J c82j = (C82J) this.A04;
                GBu gBu = (GBu) C273418w.A0D(c82j.A03);
                Integer num = (Integer) this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                gBu.A01(fbUserSession, num, zA1O);
                if (C2TH.A07((ThreadSummary) this.A03)) {
                    C82J.A02(c82j);
                    long j = this.A00;
                    if (zA1O) {
                        C24750yX.A0G(fbUserSession, 0);
                        C22369AkV.A07(Long.valueOf(j), 149, 3, 19);
                        return;
                    } else {
                        C24750yX.A0G(fbUserSession, 0);
                        ECI.A1A(j, 3);
                        return;
                    }
                }
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeListenForTaskCompletion, privacyContext, str, str2, ecvA02);
    }
}
