package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.reportingsdk.mca.MailboxReportingSDKJNI;

/* loaded from: classes9.dex */
public final class Ns7 implements MailboxCallback {

    /* renamed from: $t */
    public final int f2917$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public Ns7(Object obj, Object obj2, String str, int i, long j) {
        this.f2917$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
        this.A03 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        L7S l7sA00;
        String str;
        String str2;
        int i;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f2917$t) {
            case 0:
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 3);
                str = "MCAMailboxAvatarArtifacto";
                str2 = "AvatarFeatureConfigs";
                i = 0;
                L7B l7b = LAD.A00;
                break;
            case 1:
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 5);
                str = "MCAMailboxCommunity";
                str2 = "FetchMessageSeenCount";
                i2 = 1;
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, l7sA00);
            case 2:
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 18);
                str = "MCAMailboxHighlightsTab";
                str2 = "HighlightsTabGetReactionsV2Count";
                i = 0;
                L7B l7b3 = C52312Tn.A00;
                break;
            case 3:
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 55);
                str = "MCAMailboxReactionV2";
                str2 = "GetReactionsV2CountForReaction";
                i = 0;
                L7B l7b4 = C46268LvK.A00;
                break;
            case 4:
                String strA1G = ECF.A1G(C46265LvH.A00, 12);
                NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 25);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                MailboxReportingSDKJNI.dispatchVJOOO(7, this.A00, mailbox, this.A03, notificationScopeA00);
                return;
            default:
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 68);
                str = "MCAMailboxStickerPicker";
                str2 = "AddStickerToCollection";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, l7sA00);
        }
        i2 = i;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, l7sA00);
    }
}
