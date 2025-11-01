package p000X;

import com.facebook.loadgeneratorproxy.mca.MailboxLoadGeneratorProxyJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Gwx */
/* loaded from: classes7.dex */
public final class C35648Gwx implements MailboxCallback {

    /* renamed from: $t */
    public final int f1966$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C35648Gwx(Object obj, Object obj2, String str, int i, int i2) {
        this.f1966$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = i;
        this.A03 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        int i;
        C30184ECb c30184ECbA00;
        String str;
        String str2;
        int i2;
        switch (this.f1966$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C46262LvE.A00, 0);
                NotificationScope notificationScopeA00 = C35687Gyl.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 7);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                MailboxLoadGeneratorProxyJNI.dispatchVIOOO(0, this.A00, accountSession, this.A03, notificationScopeA00);
                break;
            case 1:
                Mailbox mailbox2 = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                String strA1G2 = ECF.A1G(C877146l.A00, 12);
                NotificationScope notificationScopeA002 = ECO.A00(mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 38);
                ECF.A1U(notificationScopeA002, this.A02, strA1G2);
                MailboxSDKJNI.dispatchVOOO(76, mailbox2, this.A03, notificationScopeA002);
                break;
            case 2:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c30184ECbA00 = C30184ECb.A00(this, 11);
                str = "MCAMailboxSearch";
                str2 = "MessageSearchQuerySectionRanking";
                i = 0;
                L7B l7b = C1070651d.A00;
                i2 = i;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c30184ECbA00);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                i = 0;
                c30184ECbA00 = C30184ECb.A00(this, 20);
                str = "MCAMailboxSearchQuery";
                str2 = "SearchResultsV2Query";
                i2 = i;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c30184ECbA00);
                break;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                c30184ECbA00 = C30184ECb.A00(this, 23);
                str = "MCAMailboxSharing";
                str2 = "HideFriendsUpdate";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c30184ECbA00);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                c30184ECbA00 = C30184ECb.A00(this, 30);
                str = "MCAMailboxSharing";
                str2 = "HideLifeUpdate";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c30184ECbA00);
                break;
            default:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c30184ECbA00 = C30184ECb.A00(this, 57);
                str = "MCAMailboxTam";
                str2 = "TamClientQueryCustomStickerAttachmentURL";
                i = 0;
                L7B l7b2 = C37781kC.A00;
                i2 = i;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c30184ECbA00);
                break;
        }
    }
}
