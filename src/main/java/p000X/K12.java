package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.widget.RoundedCornersFrameLayout;

/* loaded from: classes8.dex */
public final class K12 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C42349K4c A01;

    public K12(Context context, C42349K4c c42349K4c) {
        this.A01 = c42349K4c;
        this.A00 = context;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        C42349K4c c42349K4c = this.A01;
        CallerContext callerContext = C42349K4c.A1j;
        ViewGroup viewGroup = c42349K4c.A03;
        if (viewGroup.getViewTreeObserver().isAlive()) {
            AbstractC36436HSr.A1C(viewGroup, this);
        }
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
        if (width != 0 && height != 0) {
            int i = (width * 16) / 9;
            if (i > height) {
                width = (height * 9) / 16;
            } else {
                height = i;
            }
            CanvasEditorView canvasEditorView = c42349K4c.A1J;
            AbstractC36478HUu.A00(canvasEditorView, width, height);
            ViewGroup.LayoutParams layoutParams = canvasEditorView.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
            }
            InterfaceC44619Kzd interfaceC44619KzdA0V = canvasEditorView.A0V();
            if (interfaceC44619KzdA0V != null) {
                interfaceC44619KzdA0V.BNo().setClipBounds(new Rect(0, 0, width, height));
            }
            float fA04 = AbstractC165627oS.A04(this.A00);
            RoundedCornersFrameLayout.A02(canvasEditorView, fA04, fA04, fA04, fA04, true);
        }
        return true;
    }
}
