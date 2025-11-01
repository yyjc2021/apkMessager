package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class MZQ {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public final void A00(FbUserSession fbUserSession, OWN own, long j, boolean z) {
        C60962pa c60962paA0U;
        C24750yX.A0G(fbUserSession, 0);
        C2pS c2pS = new C2pS((C60842pM) C273418w.A0D(this.A01), z ? EnumC60882pR.A04 : EnumC60882pR.A05);
        c2pS.A01("fb4a_stories_editor");
        C60942pY c60942pYA0N = AbstractC44811L6q.A0N(c2pS, "fb4a_stories_homebase");
        try {
            AnonymousClass517.A01(c60942pYA0N, j);
            if (!c60942pYA0N.A08() || !c60942pYA0N.A09() || (c60962paA0U = AbstractC44810L6p.A0U(c60942pYA0N)) == null || !c60962paA0U.A04) {
                own.CCL();
            } else {
                ((Uqs) AbstractC93744aC.A0f(this.A00, 196874)).A00(fbUserSession);
                own.CCn();
            }
        } catch (InterruptedException unused) {
            own.CCL();
        }
    }

    public final boolean A01(long j) {
        C60962pa c60962paA0U;
        C2pS c2pS = new C2pS((C60842pM) C273418w.A0D(this.A01), EnumC60882pR.A05);
        c2pS.A01("fb4a_stories_editor");
        C60942pY c60942pYA0N = AbstractC44811L6q.A0N(c2pS, "fb4a_stories_homebase");
        try {
            AnonymousClass517.A01(c60942pYA0N, j);
        } catch (InterruptedException unused) {
        }
        return c60942pYA0N.A08() && c60942pYA0N.A09() && (c60962paA0U = AbstractC44810L6p.A0U(c60942pYA0N)) != null && c60962paA0U.A04;
    }

    public final boolean A02(FbUserSession fbUserSession, long j) {
        C60962pa c60962paA0U;
        C24750yX.A0G(fbUserSession, 0);
        C2pS c2pS = new C2pS((C60842pM) C273418w.A0D(this.A01), EnumC60882pR.A05);
        c2pS.A01("fb4a_stories_editor");
        C60942pY c60942pYA0N = AbstractC44811L6q.A0N(c2pS, "fb4a_stories_homebase");
        try {
            AnonymousClass517.A01(c60942pYA0N, j);
            if (c60942pYA0N.A08() && c60942pYA0N.A09() && (c60962paA0U = AbstractC44810L6p.A0U(c60942pYA0N)) != null && c60962paA0U.A04) {
                ((Uqs) AbstractC93744aC.A0f(this.A00, 196874)).A00(fbUserSession);
                return true;
            }
        } catch (Throwable th) {
            if (!(th instanceof InterruptedException)) {
                C273418w.A06(this.A02).CqM(EnumC16870jG.FAIL_FUNCTIONAL, "intializeStoriesEditor_error", AnonymousClass001.A0Z(th, "error: ", AnonymousClass001.A0k()));
            }
        }
        return false;
    }
}
