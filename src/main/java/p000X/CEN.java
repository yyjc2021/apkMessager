package p000X;

import android.graphics.Canvas;
import android.graphics.Path;
import com.facebook.litho.LithoView;
import com.facebook.resources.p103ui.FbFrameLayout;

/* loaded from: classes6.dex */
public final class CEN extends FbFrameLayout {
    public Path A00;
    public LithoView A01;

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
