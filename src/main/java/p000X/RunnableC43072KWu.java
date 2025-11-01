package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.KWu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43072KWu implements Runnable {
    public static final String __redex_internal_original_name = "InstantGameArcadeDataFetcher$maybePrefetchArcadeNTScreen$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C58462jc A01;
    public final /* synthetic */ C41724JmU A02;

    public RunnableC43072KWu(FbUserSession fbUserSession, C58462jc c58462jc, C41724JmU c41724JmU) {
        this.A01 = c58462jc;
        this.A02 = c41724JmU;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C58462jc c58462jc = this.A01;
        C41724JmU c41724JmU = this.A02;
        new C42607KEb(c58462jc, ((C36705Hbs) C273418w.A0D(c41724JmU.A07)).A01(this.A00, "instant_games_arcade_prefetch").A00(c41724JmU.A00)).A00();
    }
}
