package p000X;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: X.Jz6 */
/* loaded from: classes8.dex */
public final class ViewOnApplyWindowInsetsListenerC42187Jz6 implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ View A00;
    public final /* synthetic */ JS0 A01;

    public ViewOnApplyWindowInsetsListenerC42187Jz6(View view, JS0 js0) {
        this.A01 = js0;
        this.A00 = view;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        boolean zA0Q = C24750yX.A0Q(0, view, windowInsets);
        try {
            JS0 js0 = this.A01;
            int systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
            int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
            int systemWindowInsetRight = windowInsets.getSystemWindowInsetRight();
            int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
            Js3.A02((View) js0.A01.element, systemWindowInsetTop, false);
            Js3.A02((View) js0.A02.element, systemWindowInsetBottom, zA0Q);
            js0.A00.setPadding(systemWindowInsetLeft, systemWindowInsetTop, systemWindowInsetRight, systemWindowInsetBottom);
            return view.onApplyWindowInsets(windowInsets);
        } catch (Throwable th) {
            this.A00.setOnApplyWindowInsetsListener(null);
            throw th;
        }
    }
}
