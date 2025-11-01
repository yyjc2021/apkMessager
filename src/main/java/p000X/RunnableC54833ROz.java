package p000X;

/* renamed from: X.ROz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54833ROz implements Runnable {
    public static final String __redex_internal_original_name = "EglRenderer$1";
    public final /* synthetic */ SurfaceHolderCallbackC54154QxH A00;

    public RunnableC54833ROz(SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH) {
        this.A00 = surfaceHolderCallbackC54154QxH;
    }

    @Override // java.lang.Runnable
    public void run() {
        SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH = this.A00;
        synchronized (surfaceHolderCallbackC54154QxH.A0G) {
            surfaceHolderCallbackC54154QxH.A0Q = null;
        }
    }
}
