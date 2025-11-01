package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.TiU */
/* loaded from: classes11.dex */
public final class C59117TiU implements MailboxCallback {

    /* renamed from: $t */
    public final int f3406$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C59117TiU(MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, SJ0 sj0, String str, int i, long j) {
        this.f3406$t = i;
        this.A01 = sj0;
        this.A03 = mailboxFutureImpl;
        this.A02 = mailboxFutureImpl2;
        this.A00 = j;
        this.A04 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object c58372TBy;
        C56229Ryd c56229RydA00;
        String str;
        String str2;
        Mailbox mailbox2;
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl2;
        int i2;
        boolean z;
        C56229Ryd c56229RydA002;
        PrivacyContext privacyContext;
        String str3;
        String str4;
        switch (this.f3406$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                c58372TBy = false;
                c56229RydA00 = C56229Ryd.A00(this, 9);
                str = "MCAMailboxMarketplaceCTA";
                str2 = "ServerMutationCta";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c58372TBy, i, 1, str, str2, c56229RydA00);
                break;
            case 1:
                mailbox2 = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(SJ0.A00, mailbox2, this.A03);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i2 = 0;
                z = false;
                c56229RydA002 = C56229Ryd.A00(this, 65);
                privacyContext = null;
                str3 = "MCAMailboxPublicChats";
                str4 = "JoinPublicChatViaThreadID";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i2, 1, notificationScopeA0Z, privacyContext, str3, str4, c56229RydA002);
                break;
            case 2:
                mailbox2 = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(SJ0.A00, mailbox2, this.A03);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i2 = 0;
                z = false;
                c56229RydA002 = C56229Ryd.A00(this, 67);
                privacyContext = null;
                str3 = "MCAMailboxPublicChats";
                str4 = "ShowBroadcastChannelInPersonalInbox";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i2, 1, notificationScopeA0Z, privacyContext, str3, str4, c56229RydA002);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                c58372TBy = new C58372TBy();
                c56229RydA00 = C56229Ryd.A00(this, 87);
                str = "MCAMailboxRollCall";
                str2 = "OptimisticCreateRollCall";
                i = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c58372TBy, i, 1, str, str2, c56229RydA00);
                break;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                c58372TBy = new C58373TBz();
                c56229RydA00 = C56229Ryd.A00(this, 111);
                str = "MCAMailboxSharedAlbum";
                str2 = "OptimisticCreateSharedAlbum";
                i = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c58372TBy, i, 1, str, str2, c56229RydA00);
                break;
        }
    }

    public C59117TiU(Object obj, Object obj2, Object obj3, String str, int i, long j) {
        this.f3406$t = i;
        this.A01 = obj;
        this.A03 = obj2;
        this.A00 = j;
        this.A04 = str;
        this.A02 = obj3;
    }
}
