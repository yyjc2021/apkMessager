package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* loaded from: classes11.dex */
public final class S0Y implements MailboxCallback {

    /* renamed from: $t */
    public final int f3294$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public S0Y(Object obj, Object obj2, String str, int i) {
        this.f3294$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        Object mailboxNullable;
        MailboxFeature.DbConnectionResolutionCallback c56229Ryd;
        String str3;
        String str4;
        Mailbox mailbox3;
        MailboxFutureImpl mailboxFutureImpl3;
        int i2;
        boolean z;
        C56229Ryd c56229RydA00;
        String str5;
        String str6;
        int i3;
        switch (this.f3294$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 117);
                str = "MCAMailboxCutover";
                str2 = "CutoverFetchMessagePkFromOpenMessageId";
                i = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 154);
                str = "MCAMailboxJewelNotification";
                str2 = "IsUnreadOmMention";
                i = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 155);
                str = "MCAMailboxJewelNotification";
                str2 = "ResolveE2eeMentionJewel";
                i = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 3:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullable = new MailboxNullable(null);
                c56229Ryd = new C56229Ryd(this, 6);
                str3 = "MCAMailboxMagicalMessenger";
                str4 = "CancelEntityEnrichmentTasks";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullable, 0, 1, str3, str4, c56229Ryd);
                break;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = new MailboxNullable(null);
                dbConnectionResolutionCallbackA00 = new C56229Ryd(this, 13);
                str = "MCAMailboxMediaReceiverFetch";
                str2 = "MediaReceiverFetchTransportFetchPendingRequest";
                i = 0;
                L7B l7b = C56308S0a.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 5:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A01;
                i2 = 0;
                z = false;
                c56229RydA00 = C56229Ryd.A00(this, 19);
                str5 = "MCAMailboxMediaReceiverFetch";
                str6 = "MediaReceiverFetchTransportDeletePendingDownload";
                i3 = 1;
                L7B l7b2 = C56308S0a.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i2, i3, str5, str6, c56229RydA00);
                break;
            case 6:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A01;
                i2 = 0;
                z = false;
                c56229RydA00 = C56229Ryd.A00(this, 29);
                str5 = "MCAMailboxMessageRequestsSDK";
                str6 = "InviteModelOptimisticSetInvitedStatus";
                i3 = 1;
                L7B l7b3 = C56580SIu.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i2, i3, str5, str6, c56229RydA00);
                break;
            case 7:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullable = new C58406TDl();
                c56229Ryd = C56229Ryd.A00(this, 35);
                str3 = "MCAMailboxMessengerSafeBrowsing";
                str4 = "RetriveDataRequiredForURLServerLookup";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullable, 0, 1, str3, str4, c56229Ryd);
                break;
            case 8:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullable = AbstractC165617oR.A0R();
                c56229Ryd = C56230Rye.A00(this, 35);
                str3 = "MCAMailboxThreadEmoji";
                str4 = "SearchEmoji";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullable, 0, 1, str3, str4, c56229Ryd);
                break;
            default:
                Boolean bool = (Boolean) obj;
                C147086td c147086td = (C147086td) this.A01;
                FbUserSession fbUserSession = c147086td.A00;
                C24750yX.A0F(bool);
                boolean zBooleanValue = bool.booleanValue();
                C147086td.A01(fbUserSession, (InterfaceC60126U9q) this.A00, c147086td, this.A02, zBooleanValue);
                break;
        }
    }
}
