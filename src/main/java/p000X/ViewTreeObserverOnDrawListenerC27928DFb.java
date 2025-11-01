package p000X;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.widget.NestedScrollView;

/* renamed from: X.DFb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewTreeObserverOnDrawListenerC27928DFb implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ AwE A00;

    public ViewTreeObserverOnDrawListenerC27928DFb(AwE awE) {
        this.A00 = awE;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        int height;
        int height2;
        AwE awE = this.A00;
        ViewGroup viewGroup = awE.A02;
        float translationY = 0.0f;
        float translationY2 = 0.0f;
        if (viewGroup != null && (height2 = viewGroup.getHeight()) > 0) {
            translationY2 = (viewGroup.getTranslationY() / height2) * 100.0f;
        }
        float f = 100.0f + translationY2;
        NestedScrollView nestedScrollView = awE.A05;
        if (nestedScrollView != null && (height = nestedScrollView.getHeight()) > 0) {
            translationY = (nestedScrollView.getTranslationY() / height) * 100.0f;
        }
        AwE.A02(awE, C18N.A17(Float.valueOf(f), Float.valueOf(100.0f - translationY)));
        float f2 = ((float) (awE.A09.A09.A00 / (awE.A01 - awE.A00))) * 100.0f;
        if (f2 > 100.0f) {
            f2 = 100.0f;
        }
        AwE.A01(awE, (int) f2);
    }
}
