package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.TiQ */
/* loaded from: classes11.dex */
public final class C59113TiQ implements MailboxCallback {

    /* renamed from: $t */
    public final int f3402$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C59113TiQ(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f3402$t = i;
        this.A01 = obj;
        this.A03 = obj2;
        this.A00 = j;
        this.A02 = obj3;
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
        MailboxFutureImpl mailboxFutureImpl2;
        int i3;
        boolean z2;
        PrivacyContext privacyContext;
        C56231Ryf c56231RyfA002;
        NotificationScope notificationScope;
        String str3;
        String str4;
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl3;
        int i4;
        boolean z3;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        PrivacyContext privacyContext2;
        String str5;
        String str6;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3402$t) {
            case 0:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c56231RyfA00 = C56231Ryf.A00(this, 6);
                str = "MCAMailboxAdvancedCryptoTransport";
                str2 = "SecureMessageUpdatePeerDeviceChangeAdminMessageFirstReadTimestamp";
                i2 = 1;
                L7B l7b = C1XD.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, c56231RyfA00);
                break;
            case 1:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, "MCAMailboxBusinessInbox", "HighMessagesPerSecondStatus", C56231Ryf.A00(this, 30));
                break;
            case 2:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C52742Wq.A00, mailbox, this.A03);
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i4 = 0;
                z3 = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 54);
                privacyContext2 = null;
                str5 = "MCAMailboxCommunity";
                str6 = "FetchPendingMemberChatSuggestions";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl3, z3, i4, 1, notificationScopeA0Z, privacyContext2, str5, str6, dbConnectionResolutionCallbackA00);
                break;
            case 3:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C52742Wq.A00, mailbox, this.A03);
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i4 = 0;
                z3 = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 61);
                privacyContext2 = null;
                str5 = "MCAMailboxCommunity";
                str6 = "IssueCommunityRulesFetch";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl3, z3, i4, 1, notificationScopeA0Z, privacyContext2, str5, str6, dbConnectionResolutionCallbackA00);
                break;
            case 4:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C52742Wq.A00, mailbox, this.A03);
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i4 = 0;
                z3 = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 63);
                privacyContext2 = null;
                str5 = "MCAMailboxCommunity";
                str6 = "IssuePendingMemberRequestsCountFetch";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl3, z3, i4, 1, notificationScopeA0Z, privacyContext2, str5, str6, dbConnectionResolutionCallbackA00);
                break;
            case 5:
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z2 = false;
                privacyContext = (PrivacyContext) this.A03;
                c56231RyfA002 = C56231Ryf.A00(this, 73);
                notificationScope = null;
                str3 = "MCAMailboxCommunity";
                str4 = "RejectAllPendingMemberRequests";
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, z2, i3, 1, notificationScope, privacyContext, str3, str4, c56231RyfA002);
                break;
            case 6:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C52742Wq.A00, mailbox, this.A03);
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i4 = 0;
                z3 = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 83);
                privacyContext2 = null;
                str5 = "MCAMailboxCommunity";
                str6 = "VerifyCommunityFolderExistsV2";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl3, z3, i4, 1, notificationScopeA0Z, privacyContext2, str5, str6, dbConnectionResolutionCallbackA00);
                break;
            case 7:
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z2 = false;
                privacyContext = (PrivacyContext) this.A03;
                c56231RyfA002 = C56231Ryf.A00(this, 91);
                notificationScope = null;
                str3 = "MCAMailboxCommunity";
                str4 = "AcceptAllPendingMemberRequests";
                L7B l7b22 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, z2, i3, 1, notificationScope, privacyContext, str3, str4, c56231RyfA002);
                break;
            case 8:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c56231RyfA00 = C56231Ryf.A00(this, 147);
                str = "MCAMailboxInThreadBanner";
                str2 = "InThreadBannerDeleteBannersWithExceededImpressionCount";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, c56231RyfA00);
                break;
            case 9:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, "MCAMailboxInThreadBanner", "InThreadBannerOverflowMenu", C56231Ryf.A00(this, 149));
                break;
            case 10:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(SJ0.A00, mailbox, this.A03);
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i4 = 0;
                z3 = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 69);
                privacyContext2 = null;
                str5 = "MCAMailboxPublicChats";
                str6 = "ConvertBroadcastChannelFromPersonalInboxToRegularMembership";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl3, z3, i4, 1, notificationScopeA0Z, privacyContext2, str5, str6, dbConnectionResolutionCallbackA00);
                break;
            default:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C476027o.A00, mailbox, this.A03);
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i4 = 0;
                z3 = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 129);
                privacyContext2 = null;
                str5 = "MCAMailboxStatus";
                str6 = "FetchSongLyrics";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl3, z3, i4, 1, notificationScopeA0Z, privacyContext2, str5, str6, dbConnectionResolutionCallbackA00);
                break;
        }
    }

    public C59113TiQ(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, int i, long j) {
        this.f3402$t = i;
        this.A01 = c52742Wq;
        this.A03 = mailboxFutureImpl;
        this.A02 = mailboxFutureImpl2;
        this.A00 = j;
    }
}
