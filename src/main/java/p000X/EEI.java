package p000X;

import android.os.Handler;
import com.facebook.lightweightchannelcheck.mca.MailboxLightweightChannelCheckJNI;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class EEI implements MailboxCallback {

    /* renamed from: $t */
    public final int f1632$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public EEI(int i, int i2, Object obj, Object obj2) {
        this.f1632$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String str;
        String str2;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA022;
        String str3;
        String str4;
        int i2;
        switch (this.f1632$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 77);
                str = "MCAMailboxCommunityMessagingTrending";
                str2 = "TrendingCommunities";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, str, str2, dbConnectionResolutionCallbackA02);
                break;
            case 1:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C46261LvD.A00, 0);
                NotificationScope notificationScopeA00 = ECO.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 5);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                MailboxLightweightChannelCheckJNI.dispatchVIOO(0, this.A00, accountSession, notificationScopeA00);
                break;
            case 2:
                F4R f4r = (F4R) this.A02;
                Handler handlerA0I = AbstractC93754aD.A0I(f4r.A04);
                int i3 = this.A00;
                handlerA0I.post(new RunnableC36088HEe((ThreadKey) this.A01, f4r, (Boolean) obj, i3));
                break;
            case 3:
                GTG gtg = (GTG) this.A01;
                Message message = (Message) this.A02;
                int i4 = this.A00;
                GTG.A0C(message, gtg, "send_api_end");
                C18N.A0V(gtg.A0Z).markerEnd(52832466, i4, (short) 2);
                break;
            case 4:
            case 5:
            case 6:
            default:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C30237EEj c30237EEj = (C30237EEj) this.A01;
                if (!zA1U) {
                    C30237EEj.A01(c30237EEj).A00(this.A00);
                    break;
                } else {
                    C30237EEj.A01(c30237EEj).A01(this.A00);
                    C30237EEj.A07(c30237EEj);
                    break;
                }
            case 7:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 139);
                str3 = "MCAMailboxPushNotifications";
                str4 = "OptimisticallyUpdateAppSelectorSetting";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, str3, str4, dbConnectionResolutionCallbackA022);
                break;
            case 8:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R2 = AbstractC165617oR.A0R();
                C30184ECb c30184ECbA00 = C30184ECb.A00(this, 3);
                L7B l7b = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl3, mailboxNullableA0R2, -1000, 0, "MCAMailboxSearch", "QueryKeyPressRankRequestId", c30184ECbA00);
                break;
            case 9:
                mailbox2 = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = C30184ECb.A00(this, 10);
                str3 = "MCAMailboxSearch";
                str4 = "ClearMetaAITypeaheadResults";
                i2 = 1;
                L7B l7b2 = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, str3, str4, dbConnectionResolutionCallbackA022);
                break;
            case 10:
                mailbox2 = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = new C30184ECb(this, 14);
                str3 = "MCAMailboxSearch";
                str4 = "ClearSearchQueriesWithFiltersTable";
                i2 = 1;
                L7B l7b22 = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, str3, str4, dbConnectionResolutionCallbackA022);
                break;
            case 11:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 17);
                str = "MCAMailboxSearchAiBots";
                str2 = "SearchAiBotResults";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, str, str2, dbConnectionResolutionCallbackA02);
                break;
            case 12:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 18);
                str = "MCAMailboxSearchAiBots";
                str2 = "SearchNullStateAiPrompts";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, str, str2, dbConnectionResolutionCallbackA02);
                break;
            case 13:
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R3 = AbstractC165617oR.A0R();
                C30184ECb c30184ECbA002 = C30184ECb.A00(this, 56);
                L7B l7b3 = C2TU.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl4, mailboxNullableA0R3, 0, 0, "MCAMailboxStories", "StorySettingsParticipantList", c30184ECbA002);
                break;
        }
    }

    public EEI(C1070751e c1070751e, C1070651d c1070651d, int i, int i2) {
        this.f1632$t = i2;
        this.A01 = c1070651d;
        this.A00 = i;
        this.A02 = c1070751e;
    }
}
