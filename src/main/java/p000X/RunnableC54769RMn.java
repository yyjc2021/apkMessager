package p000X;

import android.view.Choreographer;

/* renamed from: X.RMn */
/* loaded from: classes10.dex */
public final class RunnableC54769RMn implements Runnable {
    public static final String __redex_internal_original_name = "VSyncRenderController$1";
    public final /* synthetic */ C54457R6q A00;

    public RunnableC54769RMn(C54457R6q c54457R6q) {
        this.A00 = c54457R6q;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54457R6q c54457R6q = this.A00;
        Choreographer choreographer = c54457R6q.A04;
        if (choreographer == null) {
            choreographer = Choreographer.getInstance();
            c54457R6q.A04 = choreographer;
        }
        ChoreographerFrameCallbackC54147Qx9 choreographerFrameCallbackC54147Qx9 = c54457R6q.A01;
        choreographer.removeFrameCallback(choreographerFrameCallbackC54147Qx9);
        choreographer.postFrameCallback(choreographerFrameCallbackC54147Qx9);
    }
}
