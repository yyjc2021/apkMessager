package p000X;

import android.content.Context;
import com.facebook.drawingview.DrawingView;

/* loaded from: classes8.dex */
public final class KUF implements Runnable {
    public static final String __redex_internal_original_name = "DrawingView$idleStrokeTimeoutRunnable$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ DrawingView A01;

    public KUF(Context context, DrawingView drawingView) {
        this.A00 = context;
        this.A01 = drawingView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC93754aD.A14(this.A00);
        DrawingView.A04(this.A01, C0RG.A0N);
    }
}
