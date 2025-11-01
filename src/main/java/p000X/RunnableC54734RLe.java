package p000X;

/* renamed from: X.RLe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54734RLe implements Runnable {
    public static final String __redex_internal_original_name = "CaptureProcessingCoordinator$5";
    public final /* synthetic */ C54352R1z A00;

    public RunnableC54734RLe(C54352R1z c54352R1z) {
        this.A00 = c54352R1z;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54352R1z c54352R1z = this.A00;
        if (c54352R1z.A0J || !c54352R1z.A0I) {
            return;
        }
        c54352R1z.A0I = false;
        C51783P2o c51783P2o = new C51783P2o();
        C52765Pt0 c52765Pt0 = c54352R1z.A05;
        if (c52765Pt0.A02) {
            c54352R1z.A06.A00(c51783P2o, C0RG.A00);
            c54352R1z.A0K = false;
        }
        if (c52765Pt0.A01) {
            c54352R1z.A06.A00(c51783P2o, C0RG.A0C);
        }
        if (c52765Pt0.A00 != C0RG.A00) {
            c54352R1z.A06.A00(c51783P2o, C0RG.A0N);
        }
        C54352R1z.A01(c54352R1z);
    }
}
