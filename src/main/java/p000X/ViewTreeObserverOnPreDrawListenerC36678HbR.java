package p000X;

import android.view.View;
import android.view.ViewTreeObserver;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HbR */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnPreDrawListenerC36678HbR implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public ViewTreeObserver A00;
    public final View A01;
    public final C36701Hbo A02;

    @NeverInline
    public ViewTreeObserverOnPreDrawListenerC36678HbR(View view, C36701Hbo c36701Hbo) {
        this.A02 = c36701Hbo;
        this.A01 = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        C36701Hbo c36701Hbo = this.A02;
        if (c36701Hbo.A0D) {
            View view = c36701Hbo.A0B;
            View view2 = this.A01;
            if (view == view2) {
                float fA04 = AbstractC36435HSq.A04(view2);
                float f = c36701Hbo.A09;
                view2.setTranslationX(AbstractC36438HSt.A02(f, fA04, f, c36701Hbo.A0H ? 1 : 0));
                float fA05 = AbstractC36435HSq.A05(view2);
                float f2 = c36701Hbo.A0A;
                view2.setTranslationY(AbstractC36438HSt.A02(f2, fA05, f2, c36701Hbo.A0I ? 1 : 0));
                if (c36701Hbo.A0E) {
                    float fA042 = AbstractC36435HSq.A04(view2);
                    float f3 = c36701Hbo.A02;
                    view2.setPivotX(AbstractC36438HSt.A02(f3, fA042, f3, c36701Hbo.A0F ? 1 : 0));
                    float fA052 = AbstractC36435HSq.A05(view2);
                    float f4 = c36701Hbo.A03;
                    view2.setPivotY(AbstractC36438HSt.A02(f4, fA052, f4, c36701Hbo.A0G ? 1 : 0));
                }
            }
        }
        AbstractC36436HSr.A1C(this.A01, this);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        C24750yX.A0G(view, 0);
        this.A00 = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        C24750yX.A0G(view, 0);
        view.removeOnAttachStateChangeListener(this);
    }
}
