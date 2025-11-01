package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Ryu */
/* loaded from: classes11.dex */
public final class C56245Ryu implements MailboxCallback {

    /* renamed from: $t */
    public final int f3263$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C56245Ryu(int i, long j, Object obj, Object obj2) {
        this.f3263$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i2;
        MailboxNullable mailboxNullableA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA002;
        String strA00;
        String str3;
        int i3;
        int i4 = this.f3263$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
        switch (i4) {
            case 0:
                MailboxNullable mailboxNullableA0R2 = AbstractC165617oR.A0R();
                C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 4);
                L7B l7b = C1XD.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R2, 0, 1, "MCAMailboxAdvancedCryptoTransport", "SecureMessageFetchUnreadPeerDeviceChangeAlertCount", c56231RyfA00);
                break;
            case 1:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 49);
                str = "MCAMailboxCommunity";
                str2 = "DeclineCMLevelInvite";
                i2 = 1;
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 2:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 50);
                str = "MCAMailboxCommunity";
                str2 = "DeletePoll";
                i2 = 1;
                L7B l7b22 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 3:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 51);
                str = "MCAMailboxCommunity";
                str2 = "FetchAdditionalThreadData";
                i2 = 1;
                L7B l7b222 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 4:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 67);
                str = "MCAMailboxCommunity";
                str2 = "MarkContainerUnread";
                i2 = 1;
                L7B l7b2222 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 5:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 75);
                str = "MCAMailboxCommunity";
                str2 = "RemoveCommunityFromInbox";
                i2 = 1;
                L7B l7b22222 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 6:
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA002 = C56231Ryf.A00(this, 86);
                strA00 = "MCAMailboxCommunity";
                str3 = "GetCommunityLeaveDeleteStatus";
                i3 = 0;
                L7B l7b3 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i3, i3, strA00, str3, dbConnectionResolutionCallbackA002);
                break;
            case 7:
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA002 = C56231Ryf.A00(this, 89);
                strA00 = "MCAMailboxCommunity";
                str3 = "GetMessengerCommunityIdForUpgradedGroupChat";
                i3 = 0;
                L7B l7b32 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i3, i3, strA00, str3, dbConnectionResolutionCallbackA002);
                break;
            case 8:
                mailboxNullableA0R = new MailboxNullable(null);
                dbConnectionResolutionCallbackA002 = new C56231Ryf(this, 98);
                strA00 = "MCAMailboxComposerMenu";
                str3 = "PersistentMenuCtasViewByThreadKey";
                i3 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i3, i3, strA00, str3, dbConnectionResolutionCallbackA002);
                break;
            case 9:
                mailboxNullableA0R = new MailboxNullable(null);
                dbConnectionResolutionCallbackA002 = new C56231Ryf(this, 99);
                strA00 = "MCAMailboxComposerMenu";
                str3 = "PersistentMenuSettingByThreadKey";
                i3 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i3, i3, strA00, str3, dbConnectionResolutionCallbackA002);
                break;
            case 10:
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA002 = C56231Ryf.A00(this, 100);
                strA00 = AbstractC36434HSp.A00(35);
                str3 = "ContactShareSettingsById";
                i3 = 0;
                L7B l7b4 = C2XJ.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i3, i3, strA00, str3, dbConnectionResolutionCallbackA002);
                break;
            case 11:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 37);
                str = "MCAMailboxNewFriendBump";
                str2 = "SetFirstImpressionTimeForNFBOverflowThread";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 12:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 73);
                str = "MCAMailboxPushNotifications";
                str2 = "OptimisticallyUpdateGlobalMuteCallUntil";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 13:
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA002 = C56229Ryd.A00(this, 80);
                strA00 = "MCAMailboxQP";
                str3 = "QuickPromotionsByPromotionId";
                i3 = 0;
                L7B l7b5 = C479629e.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i3, i3, strA00, str3, dbConnectionResolutionCallbackA002);
                break;
            case 14:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 123);
                str = "MCAMailboxStatus";
                str2 = "RichStatusDeleteByStatusId";
                i2 = 1;
                L7B l7b6 = C476027o.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            default:
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA002 = C56229Ryd.A00(this, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                strA00 = "MCAMailboxStatus";
                str3 = "RichStatusFetchByStatusIdV2";
                i3 = 0;
                L7B l7b7 = C476027o.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i3, i3, strA00, str3, dbConnectionResolutionCallbackA002);
                break;
        }
    }
}
