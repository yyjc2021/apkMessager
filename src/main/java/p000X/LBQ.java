package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class LBQ implements MailboxCallback {

    /* renamed from: $t */
    public final int f2685$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public LBQ(int i, long j, Object obj, Object obj2) {
        this.f2685$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Object objA0R;
        L7S l7sA00;
        String strA00;
        String str;
        int i;
        int i2;
        int i3 = this.f2685$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
        switch (i3) {
            case 0:
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 1);
                strA00 = "MCAMailboxAvatarArtifacto";
                str = "AvatarsDetailsConfig";
                i = 0;
                L7B l7b = LAD.A00;
                i2 = i;
                break;
            case 1:
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 4);
                strA00 = "MCAMailboxAvatarArtifacto";
                str = "AvatarVersionKey";
                i = 0;
                L7B l7b2 = LAD.A00;
                i2 = i;
                break;
            case 2:
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 11);
                strA00 = AbstractC56223RyW.A00(23);
                str = "CutoverFetchOtherContactFbidFromMessagePk";
                i = 0;
                i2 = i;
                break;
            case 3:
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 12);
                strA00 = "MCAMailboxEvents";
                str = "EventsForThread";
                i = 0;
                i2 = i;
                break;
            case 4:
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 20);
                strA00 = "MCAMailboxInThreadAdContextBanner";
                str = "InsertNewAdContextBanner";
                i2 = 1;
                break;
            case 5:
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 21);
                strA00 = "MCAMailboxInThreadAdContextBanner";
                str = "DeleteExpiredBanners";
                i2 = 1;
                break;
            case 6:
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 28);
                strA00 = "MCAMailboxMessagingAdsAttributionV2";
                str = "GetMessagingAdsAttribution";
                i = 0;
                i2 = i;
                break;
            case 7:
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 29);
                strA00 = "MCAMailboxMessengerLeadIntent";
                str = "GetLeadIntentThreadNotAlreadyMarkedAsLead";
                i = 0;
                i2 = i;
                break;
            case 8:
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 30);
                strA00 = "MCAMailboxMessengerLeadIntent";
                str = "GetLeadIntentThreadToAutoLabel";
                i = 0;
                i2 = i;
                break;
            case 9:
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 33);
                strA00 = "MCAMailboxMessengerPSI";
                str = "MessengerPSIProfilePicUrlForSenderID";
                i = 0;
                L7B l7b3 = C101754p6.A00;
                i2 = i;
                break;
            case 10:
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 35);
                strA00 = "MCAMailboxMessengerPSI";
                str = "MessengerPSIProfilePicUrlsForThreadID";
                i = 0;
                L7B l7b32 = C101754p6.A00;
                i2 = i;
                break;
            case 11:
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 46);
                strA00 = AbstractC22351AkC.A00(42);
                str = "FetchDiscoverableChatsPersonalInboxInfo";
                i2 = 1;
                L7B l7b4 = SJ0.A00;
                break;
            case 12:
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 62);
                strA00 = "MCAMailboxSticker";
                str = "FetchSticker";
                i = 0;
                i2 = i;
                break;
            case 13:
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 63);
                strA00 = "MCAMailboxStickerPicker";
                str = "IssueSaveSticker";
                i2 = 1;
                break;
            case 14:
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 64);
                strA00 = "MCAMailboxStickerPicker";
                str = "IssueUnsaveSticker";
                i2 = 1;
                break;
            default:
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 79);
                strA00 = "MCAMailboxThreadActionSystem";
                str = "DeleteBusinessThreadActionSystem";
                i2 = 1;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, strA00, str, l7sA00);
    }

    public LBQ(MailboxFutureImpl mailboxFutureImpl, C46259LvB c46259LvB, int i, long j) {
        this.f2685$t = i;
        this.A01 = c46259LvB;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
    }
}
