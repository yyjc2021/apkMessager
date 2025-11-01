package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.intent.AddFriendInSmallGroupRequestIntentHandler;
import com.facebook.messaging.friending.intent.SendFriendRequestIntentHandler;
import com.facebook.msys.mca.MailboxCallback;

/* loaded from: classes8.dex */
public final class KEI implements MailboxCallback {

    /* renamed from: $t */
    public final int f2406$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public KEI(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f2406$t = i;
        this.A03 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C1CI c1ciA0N;
        Runnable runnableC43117KYn;
        C5RU c5ru = (C5RU) obj;
        if (this.f2406$t != 0) {
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L((Context) this.A01);
            c1ciA0N = AbstractC165627oS.A0N();
            boolean zA1O = AnonymousClass001.A1O(c5ru.A00);
            runnableC43117KYn = new RunnableC43119KYp((FbUserSession) this.A02, c41681s6A0L, (SendFriendRequestIntentHandler) this.A03, this.A00, zA1O);
        } else {
            c1ciA0N = AbstractC165627oS.A0N();
            boolean zA1O2 = AnonymousClass001.A1O(c5ru.A00);
            AddFriendInSmallGroupRequestIntentHandler addFriendInSmallGroupRequestIntentHandler = (AddFriendInSmallGroupRequestIntentHandler) this.A03;
            runnableC43117KYn = new RunnableC43117KYn((Context) this.A01, (FbUserSession) this.A02, addFriendInSmallGroupRequestIntentHandler, this.A00, zA1O2);
        }
        c1ciA0N.A06(runnableC43117KYn);
    }
}
