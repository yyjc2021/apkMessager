package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Gyi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35685Gyi implements MailboxCallback {

    /* renamed from: $t */
    public final int f1995$t;
    public final int A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    @NeverInline
    public C35685Gyi(int i, int i2, long j, long j2, Object obj, Object obj2, Object obj3) {
        this.f1995$t = i2;
        this.A03 = obj;
        this.A05 = obj2;
        this.A04 = obj3;
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        NotificationScope notificationScopeListenForTaskCompletion;
        Object objA0x;
        PrivacyContext privacyContext;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String str;
        String str2;
        int i;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f1995$t) {
            case 0:
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                notificationScopeListenForTaskCompletion = null;
                objA0x = ECF.A0x(null);
                privacyContext = (PrivacyContext) this.A05;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 25);
                str = "MCAMailboxCommunity";
                str2 = "GetAllGroupThreadResults";
                i = 0;
                L7B l7b = C52742Wq.A00;
                i2 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0x, i, i2, notificationScopeListenForTaskCompletion, privacyContext, str, str2, dbConnectionResolutionCallbackA02);
                break;
            case 1:
                notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(C52742Wq.A00, (MailboxFutureImpl) this.A05, mailbox);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                objA0x = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 32);
                privacyContext = null;
                str = "MCAMailboxCommunity";
                str2 = "IssueDirectInvitesGroupThreadResultsFetch";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0x, i, i2, notificationScopeListenForTaskCompletion, privacyContext, str, str2, dbConnectionResolutionCallbackA02);
                break;
            case 2:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                objA0x = false;
                privacyContext = (PrivacyContext) this.A05;
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 8);
                notificationScopeListenForTaskCompletion = null;
                str = "MCAMailboxSearch";
                str2 = "SearchLoadResultAndSurroundingMessages";
                i2 = 1;
                L7B l7b2 = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0x, i, i2, notificationScopeListenForTaskCompletion, privacyContext, str, str2, dbConnectionResolutionCallbackA02);
                break;
            case 3:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                objA0x = false;
                privacyContext = (PrivacyContext) this.A05;
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 9);
                notificationScopeListenForTaskCompletion = null;
                str = "MCAMailboxSearch";
                str2 = "SearchLoadResultAndSurroundingMessagesFromEb";
                i2 = 1;
                L7B l7b22 = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0x, i, i2, notificationScopeListenForTaskCompletion, privacyContext, str, str2, dbConnectionResolutionCallbackA02);
                break;
            default:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A05;
                C30184ECb c30184ECbA00 = C30184ECb.A00(this, 35);
                L7B l7b3 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, false, 0, 1, "MCAMailboxShim", "SHIMClientThreadUpdateEphemeralSettings", c30184ECbA00);
                break;
        }
    }

    public C35685Gyi(C1070751e c1070751e, PrivacyContext privacyContext, C1070651d c1070651d, int i, int i2, long j, long j2) {
        this.f1995$t = i2;
        this.A03 = c1070651d;
        this.A00 = i;
        this.A04 = c1070751e;
        this.A05 = privacyContext;
        this.A01 = j;
        this.A02 = j2;
    }
}
