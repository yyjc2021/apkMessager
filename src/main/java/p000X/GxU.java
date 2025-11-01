package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;

/* loaded from: classes7.dex */
public final class GxU implements MailboxCallback {

    /* renamed from: $t */
    public final int f1983$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public GxU(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, long j) {
        this.f1983$t = i;
        this.A04 = obj4;
        this.A05 = str;
        this.A03 = obj2;
        this.A00 = j;
        this.A01 = obj3;
        this.A02 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        ECV ecvA02;
        String str;
        String str2;
        switch (this.f1983$t) {
            case 0:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, new C34004Fzr(), 0, 1, null, (PrivacyContext) this.A04, "MCAMailboxCharacterActivities", "CreateCharacterActivityThread", ECV.A02(this, 20));
                return;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                ecvA02 = ECV.A02(this, 45);
                str = "MCAMailboxCommunity";
                str2 = "SendChatLevelInviteWithOneToOneMessage";
                break;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                ecvA02 = ECV.A02(this, 47);
                str = "MCAMailboxCommunity";
                str2 = "SendCommunityLevelInviteWithOneToOneMessage";
                break;
            default:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                ECS ecs = (ECS) mailboxNullable.value;
                if (ecs == null || C18N.A04(ecs) <= 0) {
                    return;
                }
                Object obj2 = this.A04;
                String str3 = this.A05;
                ThreadSummary threadSummary = (ThreadSummary) this.A03;
                long j = this.A00;
                Object obj3 = this.A01;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A02;
                if (ecs.mResultSet.getInteger(0, 2) == 2) {
                    PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "2971616476299527");
                    C24750yX.A0C(privacyContextNewPrivacyContextNative);
                    ((C1070651d) AbstractC29061Hl.A06(anonymousClass473, 99116)).A02(privacyContextNewPrivacyContextNative, Long.valueOf(j), str3, 2).addResultCallback(new GxG(threadSummary, obj2, obj3, anonymousClass473, AbstractC93744aC.A0n(AbstractC22352AkD.A0b(threadSummary)), 4));
                    return;
                }
                return;
        }
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, ecvA02);
    }
}
