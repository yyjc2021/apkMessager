package p000X;

import android.graphics.Canvas;
import android.graphics.Path;
import com.facebook.litho.LithoView;
import com.facebook.resources.p103ui.FbFrameLayout;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Ie3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38990Ie3 extends FbFrameLayout {
    public Path A00;
    public LithoView A01;

    @NeverInline
    public final void A00() {
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            removeView(lithoView);
            lithoView.A12(null);
        }
        this.A01 = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Path path = this.A00;
        if (path == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        try {
            canvas.clipPath(path);
            super.dispatchDraw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }
}
