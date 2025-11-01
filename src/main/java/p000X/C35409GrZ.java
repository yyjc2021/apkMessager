package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.GrZ */
/* loaded from: classes7.dex */
public final class C35409GrZ implements HR2 {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final String A04;
    public final C31481Sx A05;

    public C35409GrZ(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = ECG.A0P(context);
        this.A04 = ((FbUserSessionImpl) fbUserSession).A00;
        this.A05 = (C31481Sx) AbstractC272018e.A05(68485);
        this.A02 = C273318u.A00(148029);
    }

    @Override // p000X.HR2
    /* renamed from: A00 */
    public ListenableFuture DKw(User user) {
        C24750yX.A0G(user, 0);
        boolean zA1O = AnonymousClass001.A1O(C31481Sx.A00() ? 1 : 0);
        if (user.A0B()) {
            ListenableFuture listenableFutureA09 = C1E6.A09(ThreadKey.A0K(AbstractC93734aB.A09(user.A0n.f3830id), Long.parseLong(this.A04)));
            C24750yX.A0F(listenableFutureA09);
            return listenableFutureA09;
        }
        if (user.A06) {
            String str = user.A0n.f3830id;
            Integer num = C0RG.A00;
            C43081up c43081upA01 = AbstractC43061un.A01(AbstractC43031uk.A02(num));
            return C5L7.A01(num, C0AR.A00, new C22550AnU(this, str, null, 37), c43081upA01);
        }
        if (zA1O) {
            return ((C112695Px) C273318u.A05(this.A00, 82912)).A04(this.A01, user, false);
        }
        C51S c51sA0N = ECH.A0N(this.A03);
        UserKey userKey = user.A0n;
        C24750yX.A0C(userKey);
        return c51sA0N.A06(userKey);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKh(PlatformSearchUserData platformSearchUserData) {
        C24750yX.A0G(platformSearchUserData, 0);
        return ECF.A18(ECG.A0S(ECH.A0N(this.A03), C18N.A0a(platformSearchUserData.A05)));
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKj(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        ThreadKey threadKey = threadSummary.A0i;
        if (!threadKey.A1E()) {
            return new C1FJ(threadKey);
        }
        return ((C112705Py) AbstractC29061Hl.A04(this.A00, this.A01, 82990)).A01(threadSummary);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKp(MessageSearchMessageModel messageSearchMessageModel) {
        C24750yX.A0G(messageSearchMessageModel, 0);
        return ECF.A18(ECI.A0O(messageSearchMessageModel.A01));
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKr(MessageSearchThreadModel messageSearchThreadModel) {
        C24750yX.A0G(messageSearchThreadModel, 0);
        return ECF.A18(messageSearchThreadModel.A02.A0i);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKv(C32998Fgy c32998Fgy) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DL6() {
        return null;
    }
}
