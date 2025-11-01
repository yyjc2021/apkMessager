package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.TiW */
/* loaded from: classes11.dex */
public final class C59119TiW implements MailboxCallback {

    /* renamed from: $t */
    public final int f3408$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public C59119TiW(int i, int i2, long j, Object obj, Object obj2) {
        this.f3408$t = i2;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = i;
        this.A01 = j;
    }

    public static MailboxFutureImpl A00(C59119TiW c59119TiW) {
        AbstractC1070851f.A06(c59119TiW.A00);
        return (MailboxFutureImpl) c59119TiW.A03;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        MailboxFutureImpl mailboxFutureImplA00;
        MailboxNullable mailboxNullableA0R;
        C56229Ryd c56229RydA00;
        String str3;
        String str4;
        MailboxFutureImpl mailboxFutureImplA002;
        int i2;
        boolean z2;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA002;
        String str5;
        String str6;
        MailboxFutureImpl mailboxFutureImplA003;
        MailboxNullable mailboxNullableA0R2;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA003;
        String str7;
        String str8;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3408$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0R3 = AbstractC165617oR.A0R();
                C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 2);
                L7B l7b = C1XD.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0R3, 0, 1, "MCAMailboxAdvancedCryptoTransport", "SecureMessageFetchPeerDeviceChangeAlert", c56231RyfA00);
                break;
            case 1:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 133);
                str = "MCAMailboxGamesBotThread";
                str2 = "UpdateBotSubscription";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 2:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxJewelNotification", "JewelNotifications", C56231Ryf.A00(this, 158));
                break;
            case 3:
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A03;
                C56229Ryd c56229RydA002 = C56229Ryd.A00(this, 31);
                L7B l7b2 = C56580SIu.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl3, false, 0, 1, "MCAMailboxMessageRequestsSDK", "OptimisticallyUpdateContactFriendshipStatus", c56229RydA002);
                break;
            case 4:
                mailboxFutureImplA00 = A00(this);
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 46);
                str3 = "MCAMailboxOrca";
                str4 = "ThreadJid";
                L7B l7b3 = C37771kB.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImplA00, mailboxNullableA0R, 0, 0, str3, str4, c56229RydA00);
                break;
            case 5:
                mailboxFutureImplA00 = A00(this);
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 48);
                str3 = "MCAMailboxOrca";
                str4 = "MessageOtid";
                L7B l7b32 = C37771kB.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImplA00, mailboxNullableA0R, 0, 0, str3, str4, c56229RydA00);
                break;
            case 6:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 83);
                str = "MCAMailboxReachabilitySettings";
                str2 = "VerifyReachabilityBannerEligible";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 7:
                mailboxFutureImplA003 = A00(this);
                mailboxNullableA0R2 = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA003 = C56229Ryd.A00(this, 142);
                str7 = "MCAMailboxTam";
                str8 = "TamClientThreadName";
                L7B l7b4 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImplA003, mailboxNullableA0R2, 0, 0, str7, str8, dbConnectionResolutionCallbackA003);
                break;
            case 8:
                mailboxFutureImplA002 = A00(this);
                i2 = 0;
                z2 = false;
                dbConnectionResolutionCallbackA002 = C56229Ryd.A00(this, 157);
                str5 = "MCAMailboxTam";
                str6 = "TamClientParticipantLeaveThread";
                L7B l7b5 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImplA002, z2, i2, 1, str5, str6, dbConnectionResolutionCallbackA002);
                break;
            case 9:
                mailboxFutureImplA002 = A00(this);
                i2 = 0;
                z2 = false;
                dbConnectionResolutionCallbackA002 = C56229Ryd.A00(this, 161);
                str5 = "MCAMailboxTam";
                str6 = "TamClientPollMessageUnsend";
                L7B l7b52 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImplA002, z2, i2, 1, str5, str6, dbConnectionResolutionCallbackA002);
                break;
            case 10:
                mailboxFutureImplA002 = A00(this);
                i2 = 0;
                z2 = false;
                dbConnectionResolutionCallbackA002 = C56230Rye.A00(this, 0);
                str5 = "MCAMailboxTam";
                str6 = "TamClientThreadDelete";
                L7B l7b522 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImplA002, z2, i2, 1, str5, str6, dbConnectionResolutionCallbackA002);
                break;
            case 11:
                mailboxFutureImplA002 = A00(this);
                i2 = 0;
                z2 = false;
                dbConnectionResolutionCallbackA002 = C56230Rye.A00(this, 2);
                str5 = "MCAMailboxTam";
                str6 = "TamClientThreadMuteIndefinitely";
                L7B l7b5222 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImplA002, z2, i2, 1, str5, str6, dbConnectionResolutionCallbackA002);
                break;
            case 12:
                mailboxFutureImplA002 = A00(this);
                i2 = 0;
                z2 = false;
                dbConnectionResolutionCallbackA002 = C56230Rye.A00(this, 4);
                str5 = "MCAMailboxTam";
                str6 = "TamClientThreadBannerRecordImpression";
                L7B l7b52222 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImplA002, z2, i2, 1, str5, str6, dbConnectionResolutionCallbackA002);
                break;
            case 13:
                mailboxFutureImplA002 = A00(this);
                i2 = 0;
                z2 = false;
                dbConnectionResolutionCallbackA002 = C56230Rye.A00(this, 11);
                str5 = "MCAMailboxTam";
                str6 = "TamInternalThreadBannerEnsureSecretConversationDeprecationBannerForThread";
                L7B l7b522222 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImplA002, z2, i2, 1, str5, str6, dbConnectionResolutionCallbackA002);
                break;
            default:
                mailboxFutureImplA003 = A00(this);
                mailboxNullableA0R2 = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA003 = C56230Rye.A00(this, 28);
                str7 = "MCAMailboxTam";
                str8 = "TamQueryThreadFetchEnableDeviceBackup";
                L7B l7b42 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImplA003, mailboxNullableA0R2, 0, 0, str7, str8, dbConnectionResolutionCallbackA003);
                break;
        }
    }

    public C59119TiW(C1070751e c1070751e, C37781kC c37781kC, int i, int i2, long j) {
        this.f3408$t = i2;
        this.A02 = c37781kC;
        this.A00 = i;
        this.A03 = c1070751e;
        this.A01 = j;
    }
}
