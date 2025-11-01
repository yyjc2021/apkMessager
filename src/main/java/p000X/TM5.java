package p000X;

import android.view.Choreographer;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes11.dex */
public final class TM5 {
    public static final TM5 A01 = new TM5();
    public Choreographer A00 = Choreographer.getInstance();

    @NeverInline
    public void A00(C58525TKw c58525TKw) {
        Choreographer.FrameCallback choreographerFrameCallbackC56304Rzw = c58525TKw.A00;
        if (choreographerFrameCallbackC56304Rzw == null) {
            choreographerFrameCallbackC56304Rzw = new ChoreographerFrameCallbackC56304Rzw(c58525TKw, 1);
            c58525TKw.A00 = choreographerFrameCallbackC56304Rzw;
        }
        this.A00.postFrameCallback(choreographerFrameCallbackC56304Rzw);
    }
}
