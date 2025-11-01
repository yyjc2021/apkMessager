package p000X;

import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class O1W implements OXA {
    public OXA A00;
    public Executor A01;

    @Override // p000X.OXA
    public void BqU(final Throwable th) {
        this.A01.execute(new Runnable() { // from class: X.OCU
            public static final String __redex_internal_original_name = "ExecutableAuthCallback$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                O1W o1w = this.A00;
                o1w.A00.BqU(th);
            }
        });
    }

    @Override // p000X.OXA
    public void BqV(final MT7 mt7) {
        this.A01.execute(new Runnable() { // from class: X.OCT
            public static final String __redex_internal_original_name = "ExecutableAuthCallback$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                O1W o1w = this;
                o1w.A00.BqV(mt7);
            }
        });
    }
}
