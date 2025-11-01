package p000X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.polls.mca.MailboxPollsJNI;
import com.facebook.simplejni.NativeHolder;

/* renamed from: X.TiT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59116TiT implements MailboxCallback {

    /* renamed from: $t */
    public final int f3405$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C59116TiT(int i, long j, long j2, Object obj, Object obj2, Object obj3) {
        this.f3405$t = i;
        this.A02 = obj2;
        this.A01 = j;
        this.A00 = j2;
        this.A04 = obj;
        this.A03 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        PrivacyContext privacyContext;
        C56231Ryf c56231RyfA00;
        NotificationScope notificationScopeA0Z;
        String str;
        String str2;
        int i2;
        long j;
        long j2;
        C56244Ryt c56244Ryt;
        int i3;
        Object objDispatchOJJOO;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        int i4;
        Object objA0R;
        C56229Ryd c56229RydA00;
        String str3;
        String str4;
        switch (this.f3405$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                c56231RyfA00 = C56231Ryf.A00(this, 43);
                notificationScopeA0Z = null;
                str = "MCAMailboxCommunity";
                str2 = "CancelAdminInvite";
                i2 = 1;
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, str, str2, c56231RyfA00);
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                c56231RyfA00 = C56231Ryf.A00(this, 44);
                notificationScopeA0Z = null;
                str = "MCAMailboxCommunity";
                str2 = "CancelAdmodInvite";
                i2 = 1;
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, str, str2, c56231RyfA00);
                break;
            case 2:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C52742Wq.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c56231RyfA00 = C56231Ryf.A00(this, 62);
                privacyContext = null;
                str = "MCAMailboxCommunity";
                str2 = "IssueCreateGroupParticipationRequest";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, str, str2, c56231RyfA00);
                break;
            case 3:
                j = this.A01;
                j2 = this.A00;
                c56244Ryt = new C56244Ryt(this, 1);
                i3 = 10;
                objDispatchOJJOO = MailboxCommunityJNI.dispatchOJJOO(i3, j, j2, obj, c56244Ryt);
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A03;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A04;
                abstractC89134Dp.A01((NativeHolder) objDispatchOJJOO);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
            case 4:
                j = this.A01;
                j2 = this.A00;
                c56244Ryt = new C56244Ryt(this, 2);
                i3 = 14;
                objDispatchOJJOO = MailboxCommunityJNI.dispatchOJJOO(i3, j, j2, obj, c56244Ryt);
                MailboxObservableImpl mailboxObservableImpl2 = (MailboxObservableImpl) this.A03;
                AbstractC89134Dp abstractC89134Dp2 = (AbstractC89134Dp) this.A04;
                abstractC89134Dp2.A01((NativeHolder) objDispatchOJJOO);
                mailboxObservableImpl2.setResult(abstractC89134Dp2);
                break;
            case 5:
                objDispatchOJJOO = MailboxPollsJNI.dispatchOJJOO(0, this.A01, this.A00, obj, new C56244Ryt(this, 24));
                MailboxObservableImpl mailboxObservableImpl22 = (MailboxObservableImpl) this.A03;
                AbstractC89134Dp abstractC89134Dp22 = (AbstractC89134Dp) this.A04;
                abstractC89134Dp22.A01((NativeHolder) objDispatchOJJOO);
                mailboxObservableImpl22.setResult(abstractC89134Dp22);
                break;
            case 6:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A04;
                i4 = 0;
                objA0R = false;
                c56229RydA00 = C56229Ryd.A00(this, 106);
                str3 = "MCAMailboxSharedAlbum";
                str4 = "DeleteSharedAlbumContributions";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, objA0R, i4, 1, str3, str4, c56229RydA00);
                break;
            default:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A04;
                objA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 110);
                str3 = "MCAMailboxSharedAlbum";
                str4 = "OptimisticAddToSharedAlbum";
                i4 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, objA0R, i4, 1, str3, str4, c56229RydA00);
                break;
        }
    }

    public C59116TiT(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, int i, long j, long j2) {
        this.f3405$t = i;
        this.A02 = c52742Wq;
        this.A03 = mailboxFutureImpl;
        this.A04 = privacyContext;
        this.A00 = j;
        this.A01 = j2;
    }
}
