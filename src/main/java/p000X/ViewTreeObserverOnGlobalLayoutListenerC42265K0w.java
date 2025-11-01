package p000X;

import android.view.ViewTreeObserver;
import androidx.compose.p002ui.platform.AndroidComposeView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.threadview.messagelist.item.video.ThreadViewVideoDialogFragment;

/* renamed from: X.K0w */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC42265K0w implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: $t */
    public final int f2327$t;
    public final Object A00;

    public ViewTreeObserverOnGlobalLayoutListenerC42265K0w(Object obj, int i) {
        this.f2327$t = i;
        this.A00 = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f2327$t) {
            case 0:
                AndroidComposeView.A0E((AndroidComposeView) this.A00);
                return;
            case 1:
                KD9 kd9 = (KD9) this.A00;
                Integer num = KD9.A0c;
                CanvasEditorView canvasEditorView = kd9.A0L;
                int visibility = canvasEditorView.getVisibility();
                Object tag = canvasEditorView.getTag();
                if (tag != null && (tag instanceof Integer) && visibility == AnonymousClass001.A01(tag)) {
                    return;
                }
                canvasEditorView.setTag(Integer.valueOf(visibility));
                JVW jvw = kd9.A0K;
                boolean zA1O = AnonymousClass001.A1O(visibility);
                C42349K4c c42349K4c = jvw.A00;
                CallerContext callerContext = C42349K4c.A1j;
                c42349K4c.A11.A0x(zA1O);
                c42349K4c.A0T();
                if (zA1O) {
                    C42349K4c.A0C(c42349K4c);
                    C42349K4c.A0D(c42349K4c);
                    return;
                }
                return;
            default:
                C138126dU c138126dU = ((ThreadViewVideoDialogFragment) this.A00).A01;
                if (c138126dU != null) {
                    C113475Ty c113475Ty = c138126dU.A0v;
                    if (c113475Ty == null) {
                        C24750yX.A0O("fullScreenSpring");
                        throw C0RU.createAndThrow();
                    }
                    if (c113475Ty.A01 == 0.0d) {
                        C138126dU.A09(c138126dU);
                        C138126dU.A03(c138126dU);
                        c138126dU.post(new KSL(c138126dU));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
