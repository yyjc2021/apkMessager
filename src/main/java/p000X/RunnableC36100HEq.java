package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.HEq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36100HEq implements Runnable {
    public static final String __redex_internal_original_name = "PageRtcActorIdFetcher$fetchPageRtcActorId$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ G04 A01;
    public final /* synthetic */ FYe A02;
    public final /* synthetic */ C34873Ggo A03;
    public final /* synthetic */ String A04;

    public RunnableC36100HEq(FbUserSession fbUserSession, G04 g04, FYe fYe, C34873Ggo c34873Ggo, String str) {
        this.A02 = fYe;
        this.A00 = fbUserSession;
        this.A03 = c34873Ggo;
        this.A04 = str;
        this.A01 = g04;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FYe fYe = this.A02;
        C5LB c5lbA0d = ECH.A0d(fYe.A03);
        FbUserSession fbUserSession = this.A00;
        C273418w.A0G(fYe.A01);
        c5lbA0d.A04(new EWl(fbUserSession, this.A01, fYe, this.A04, 0), AbstractC119455kA.A00(C1O9.A02(fbUserSession).A06(C84793wt.A00(((AbstractC91064Mx) this.A03.ACR()).A0N))), "page_rtc_actor_id_query");
    }
}
