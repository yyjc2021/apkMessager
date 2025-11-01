package p000X;

import android.graphics.Rect;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.CanvasOverlayCropViewFragment;

/* loaded from: classes8.dex */
public final class JVQ {
    public final /* synthetic */ CanvasOverlayCropViewFragment A00;

    public JVQ(CanvasOverlayCropViewFragment canvasOverlayCropViewFragment) {
        this.A00 = canvasOverlayCropViewFragment;
    }

    public void A00(Rect rect) {
        View view;
        int i;
        CanvasOverlayCropViewFragment canvasOverlayCropViewFragment = this.A00;
        CallerContext callerContext = CanvasOverlayCropViewFragment.A0J;
        if ((rect == null || canvasOverlayCropViewFragment.A0E.equals(rect)) && canvasOverlayCropViewFragment.A00 == 0) {
            view = canvasOverlayCropViewFragment.A07;
            i = 8;
        } else {
            view = canvasOverlayCropViewFragment.A07;
            i = 0;
        }
        view.setVisibility(i);
    }
}
