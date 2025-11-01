package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.6jk */
/* loaded from: classes4.dex */
public final class C141546jk {
    public static final C28051Cd A03;
    public long A00;
    public final C273418w A01;
    public final C273418w A02 = C273518x.A00(131160);

    static {
        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("perf/").A06("messages_last_sync_ms");
        C24750yX.A0C(c4jcA06);
        A03 = (C28051Cd) c4jcA06;
    }

    public C141546jk() {
        C273418w c273418wA00 = C273518x.A00(65663);
        this.A01 = c273418wA00;
        this.A00 = -1L;
        ((FbSharedPreferences) c273418wA00.A00.get()).CmV(new Runnable() { // from class: X.6jl
            public static final String __redex_internal_original_name = "MessagesSyncTimeTracker$1";

            public RunnableC141556jl() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C141546jk c141546jk = this.A00;
                if (c141546jk.A00 == -1) {
                    c141546jk.A00();
                }
            }
        });
    }

    public final synchronized void A00() {
        this.A00 = ((FbSharedPreferences) this.A01.A00.get()).AxM(A03, 0L);
    }
}
