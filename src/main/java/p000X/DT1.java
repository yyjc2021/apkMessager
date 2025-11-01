package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DT1 implements MailboxCallback {

    /* renamed from: $t */
    public final int f1331$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public DT1(int i, int i2, long j, Object obj, Object obj2) {
        this.f1331$t = i2;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = i;
        this.A01 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        C22420AlK c22420AlKA01;
        String str;
        String str2;
        int i;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f1331$t) {
            case 0:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 23);
                str = "MCAMailboxCommunity";
                str2 = "UpdateCommunityPrivacyType";
                i2 = 1;
                L7B l7b = C52742Wq.A00;
                break;
            case 1:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 26);
                str = "MCAMailboxCommunity";
                str2 = "GetCommunityMember";
                i = 0;
                L7B l7b2 = C52742Wq.A00;
                i2 = i;
                break;
            case 2:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 28);
                str = "MCAMailboxCommunity";
                str2 = "OptimisticallyUpdateCommunityMemberFriendshipStatus";
                i2 = 1;
                L7B l7b3 = C52742Wq.A00;
                break;
            case 3:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 48);
                str = "MCAMailboxFilteredThreadsRanges";
                str2 = "FilteredThreadsRangesInfo";
                i = 0;
                i2 = i;
                break;
            case 4:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 72);
                str = "MCAMailboxOnDeviceNudity";
                str2 = "E2EEAttachmentUpdateInterventionType";
                i2 = 1;
                break;
            case 5:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 79);
                str = "MCAMailboxPublicChats";
                str2 = "PublicChatsMembersList";
                i = 0;
                L7B l7b4 = SJ0.A00;
                i2 = i;
                break;
            case 6:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 80);
                str = "MCAMailboxPublicChats";
                str2 = "PublicChatsMembersListRange";
                i = 0;
                L7B l7b42 = SJ0.A00;
                i2 = i;
                break;
            case 7:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 83);
                str = "MCAMailboxPushNotifications";
                str2 = "OptimisticChangeThreadGroupNotificationSettings";
                i2 = 1;
                break;
            default:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 97);
                str = "MCAMailboxTam";
                str2 = "TamClientGroupInviteFetchInfo";
                i2 = 1;
                L7B l7b5 = C37781kC.A00;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
    }
}
