package p000X;

/* renamed from: X.O8k */
/* loaded from: classes9.dex */
public final class RunnableC50016O8k implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverSDKController$3$2";
    public final /* synthetic */ C48320MzE A00;

    public RunnableC50016O8k(C48320MzE c48320MzE) {
        this.A00 = c48320MzE;
    }

    @Override // java.lang.Runnable
    public void run() {
        C48320MzE c48320MzE = this.A00;
        NQ6.A06(c48320MzE.A00, c48320MzE.A01, "Failed to persist player data due to a network issue", "NETWORK_FAILURE");
    }
}
