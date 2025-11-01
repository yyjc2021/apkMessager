package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Tgi */
/* loaded from: classes11.dex */
public final class C59011Tgi implements MailboxCallback {

    /* renamed from: $t */
    public final int f3378$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public C59011Tgi(int i, long j, long j2, Object obj, Object obj2) {
        this.f3378$t = i;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = j;
        this.A01 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        Object objA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        MailboxNullable mailboxNullableA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA002;
        String strA00;
        String str3;
        int i2 = this.f3378$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
        switch (i2) {
            case 0:
                i = 0;
                objA0R = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 32);
                str = "MCAMailboxBusinessRTCSettings";
                str2 = "UpdateBusinessCallingBlockState";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, 1, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 1:
                MailboxNullable mailboxNullableA0R2 = AbstractC165617oR.A0R();
                C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 85);
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R2, 0, 0, "MCAMailboxCommunity", "GetCommunityContextualProfileByContactId", c56231RyfA00);
                break;
            case 2:
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA002 = C56231Ryf.A00(this, 156);
                strA00 = "MCAMailboxJewelNotification";
                str3 = "GetUnreadMentions";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, str3, dbConnectionResolutionCallbackA002);
                break;
            case 3:
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 160);
                str = "MCAMailboxJewelNotification";
                str2 = "GenerateAggregateMessageRequestJewel";
                i = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, 1, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 4:
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 2);
                str = "MCAMailboxLocationSharing";
                str2 = "LiveLocationSessionsForThreadWithKey";
                i = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, 1, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 5:
                MailboxNullable mailboxNullableA0R3 = AbstractC165617oR.A0R();
                C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 57);
                L7B l7b2 = C56582SIw.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R3, 0, 0, "MCAMailboxPolls", "MessengerPollVoterList", c56229RydA00);
                break;
            case 6:
                i = 0;
                objA0R = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 105);
                str = "MCAMailboxSharedAlbum";
                str2 = "DeleteSharedAlbum";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, 1, str, str2, dbConnectionResolutionCallbackA00);
                break;
            default:
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA002 = new C187168rJ(this, 16);
                strA00 = AbstractC165597oP.A00(350);
                str3 = "ThreadMostRecentMessageTimestampByLoggedInUserId";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, str3, dbConnectionResolutionCallbackA002);
                break;
        }
    }
}
