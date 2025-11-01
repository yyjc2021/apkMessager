package p000X;

/* loaded from: classes5.dex */
public final class AP9 implements Runnable {
    public static final String __redex_internal_original_name = "MediaPipelineController$RenderManagerDelegateImpl$3";
    public final /* synthetic */ C8D6 A00;

    public AP9(C8D6 c8d6) {
        this.A00 = c8d6;
    }

    @Override // java.lang.Runnable
    public void run() {
        C53937QjI c53937QjI;
        C8E2 c8e2 = this.A00.A00.A03;
        if (c8e2 != null) {
            C8D2 c8d2 = c8e2.A00;
            if (A0G.A00(c8d2.A0Q) || (c53937QjI = c8d2.A0S) == null) {
                return;
            }
            c53937QjI.A06(null, null);
        }
    }
}
