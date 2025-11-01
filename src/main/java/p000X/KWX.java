package p000X;

import android.graphics.RectF;
import com.facebook.messaging.montage.composer.ColorAdjustmentGLSurfaceView;

/* loaded from: classes8.dex */
public final class KWX implements Runnable {
    public static final String __redex_internal_original_name = "ColorAdjustmentGLSurfaceView$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ RectF A01;
    public final /* synthetic */ ColorAdjustmentGLSurfaceView A02;

    public KWX(RectF rectF, ColorAdjustmentGLSurfaceView colorAdjustmentGLSurfaceView, int i) {
        this.A02 = colorAdjustmentGLSurfaceView;
        this.A01 = rectF;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C42117Jvk c42117Jvk = this.A02.A00;
        RectF rectF = this.A01;
        int i = this.A00;
        c42117Jvk.A0B = rectF;
        C42117Jvk.A02(c42117Jvk, i);
        C42117Jvk.A00(c42117Jvk);
        C42117Jvk.A01(c42117Jvk);
    }
}
