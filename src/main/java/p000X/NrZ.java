package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.events.plugins.p048qp.communitymessaging.CommunityEventBanner;
import com.facebook.messaging.events.plugins.p048qp.publicchats.EventBanner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.List;

/* loaded from: classes9.dex */
public final class NrZ implements E8G {

    /* renamed from: $t */
    public final int f2901$t;
    public final Object A00;
    public final Object A01;

    public NrZ(Object obj, Object obj2, int i) {
        this.f2901$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.E8G
    public final void onDismiss() {
        ThreadKey threadKey;
        if (this.f2901$t == 0) {
            List list = (List) this.A00;
            AbstractC27860DAt.A05(list);
            CommunityEventBanner communityEventBanner = (CommunityEventBanner) this.A01;
            AbstractC27860DAt.A04(communityEventBanner.A00, communityEventBanner.A07, list);
            return;
        }
        EventBanner eventBanner = (EventBanner) this.A01;
        List<BQZ> list2 = (List) this.A00;
        if (!C2TH.A08(eventBanner.A08)) {
            AbstractC27860DAt.A05(list2);
            AbstractC27860DAt.A04(eventBanner.A00, eventBanner.A08, list2);
            return;
        }
        C273418w.A0G(eventBanner.A05);
        FbUserSession fbUserSession = eventBanner.A03;
        ThreadSummary threadSummary = eventBanner.A08;
        Long lValueOf = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : Long.valueOf(threadKey.A04);
        C24750yX.A0G(fbUserSession, 0);
        C30185ECc.A03(fbUserSession, lValueOf, 24, 17);
        for (BQZ bqz : list2) {
            C48c c48cA0A = C273418w.A0A(eventBanner.A06);
            c48cA0A.Ck8(C18O.A0K(C1DM.A1K, String.valueOf(bqz.A00)), EventBanner.A00(bqz, eventBanner));
            c48cA0A.commit();
        }
    }
}
