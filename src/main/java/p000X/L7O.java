package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.reportingsdk.mca.MailboxReportingSDKJNI;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class L7O implements MailboxCallback {

    /* renamed from: $t */
    public final int f2631$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    @NeverInline
    public L7O(Object obj, Object obj2, String str, int i) {
        this.f2631$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object objA0R;
        L7S l7sA00;
        String str;
        String str2;
        int i2;
        NotificationScope notificationScopeA00;
        int i3;
        MailboxFutureImpl mailboxFutureImpl2;
        MailboxNullable mailboxNullableA0R;
        L7S l7sA002;
        String strA00;
        String str3;
        int i4;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f2631$t) {
            case 0:
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                l7sA002 = L7S.A00(this, 2);
                strA00 = "MCAMailboxAvatarArtifacto";
                str3 = "AvatarDetailsIconByUser";
                i4 = 0;
                L7B l7b = LAD.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0R, i4, i4, strA00, str3, l7sA002);
                break;
            case 1:
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                l7sA002 = L7S.A00(this, 14);
                strA00 = "MCAMailboxGIF";
                str3 = "GifSearchStatusQuery";
                i4 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0R, i4, i4, strA00, str3, l7sA002);
                break;
            case 2:
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 19);
                str = "MCAMailboxHighlightsTab";
                str2 = "HighlightsTabUpdateSyncParams";
                i2 = 1;
                L7B l7b2 = C52312Tn.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, l7sA00);
                break;
            case 3:
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 37);
                str = "MCAMailboxMessengerPSI";
                str2 = "MessengerPSIThreadIDsForThreadName";
                i = 0;
                i2 = 1;
                L7B l7b3 = C101754p6.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, l7sA00);
                break;
            case 4:
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                l7sA002 = L7S.A00(this, 44);
                strA00 = ECE.A00(114);
                str3 = "PaymentsGetServerRequestResponse";
                i4 = 0;
                L7B l7b4 = C46264LvG.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0R, i4, i4, strA00, str3, l7sA002);
                break;
            case 5:
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                l7sA002 = L7S.A00(this, 54);
                strA00 = "MCAMailboxReactionV2";
                str3 = "GetReactionsV2";
                i4 = 0;
                L7B l7b5 = C46268LvK.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0R, i4, i4, strA00, str3, l7sA002);
                break;
            case 6:
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                l7sA002 = L7S.A00(this, 57);
                strA00 = "MCAMailboxReactionV2";
                str3 = "GetReactionsV2FbidFromEmojiLiteral";
                i4 = 0;
                L7B l7b52 = C46268LvK.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0R, i4, i4, strA00, str3, l7sA002);
                break;
            case 7:
                String strA1G = ECF.A1G(C46265LvH.A00, 10);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 21);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                i3 = 8;
                MailboxReportingSDKJNI.dispatchVOOO(i3, mailbox, this.A02, notificationScopeA00);
                break;
            case 8:
                String strA1G2 = ECF.A1G(C46265LvH.A00, 9);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 22);
                ECF.A1U(notificationScopeA00, this.A01, strA1G2);
                i3 = 2;
                MailboxReportingSDKJNI.dispatchVOOO(i3, mailbox, this.A02, notificationScopeA00);
                break;
            case 9:
                String strA1G3 = ECF.A1G(C46265LvH.A00, 0);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G3, 23);
                ECF.A1U(notificationScopeA00, this.A01, strA1G3);
                i3 = 3;
                MailboxReportingSDKJNI.dispatchVOOO(i3, mailbox, this.A02, notificationScopeA00);
                break;
            default:
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                l7sA002 = L7S.A00(this, 65);
                strA00 = "MCAMailboxStickerPicker";
                str3 = "CheckStickerExistsInAttachments";
                i4 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0R, i4, i4, strA00, str3, l7sA002);
                break;
        }
    }
}
