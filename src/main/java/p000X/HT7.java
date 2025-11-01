package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.intent.AcceptFriendInSmallGroupRequestIntentHandler;
import com.facebook.messaging.friending.intent.AcceptFriendRequestIntentHandler;
import com.facebook.messaging.friending.intent.DeleteFriendRequestIntentHandler;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* loaded from: classes8.dex */
public final class HT7 implements MailboxCallback {

    /* renamed from: $t */
    public final int f2102$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public HT7(int i, Object obj, Object obj2, Object obj3) {
        this.f2102$t = i;
        this.A00 = obj;
        this.A02 = obj3;
        this.A01 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C1CI c1ciA0N;
        Runnable runnableC43115KYl;
        switch (this.f2102$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                PrivacyContext privacyContext = (PrivacyContext) this.A02;
                C56231Ryf c56231Ryf = new C56231Ryf(this, 101);
                L7B l7b = C2XJ.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, null, privacyContext, "MCAMailboxContactShareSettings", "RefreshContactSharingSettings", c56231Ryf);
                return;
            case 1:
                Context context = (Context) this.A00;
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                c1ciA0N = AbstractC165627oS.A0N();
                boolean zA1O = AnonymousClass001.A1O(((C5RU) obj).A00);
                runnableC43115KYl = new RunnableC43115KYl(context, (FbUserSession) this.A01, c41681s6A0L, (AcceptFriendInSmallGroupRequestIntentHandler) this.A02, zA1O);
                break;
            case 2:
                Context context2 = (Context) this.A00;
                C41681s6 c41681s6A0L2 = AbstractC22352AkD.A0L(context2);
                c1ciA0N = AbstractC165627oS.A0N();
                boolean zA1O2 = AnonymousClass001.A1O(((C5RU) obj).A00);
                runnableC43115KYl = new RunnableC43116KYm(context2, (FbUserSession) this.A01, c41681s6A0L2, (AcceptFriendRequestIntentHandler) this.A02, zA1O2);
                break;
            default:
                Context context3 = (Context) this.A00;
                C41681s6 c41681s6A0L3 = AbstractC22352AkD.A0L(context3);
                c1ciA0N = AbstractC165627oS.A0N();
                boolean zA1O3 = AnonymousClass001.A1O(((C5RU) obj).A00);
                runnableC43115KYl = new RunnableC43118KYo(context3, (FbUserSession) this.A01, c41681s6A0L3, (DeleteFriendRequestIntentHandler) this.A02, zA1O3);
                break;
        }
        c1ciA0N.A06(runnableC43115KYl);
    }
}
