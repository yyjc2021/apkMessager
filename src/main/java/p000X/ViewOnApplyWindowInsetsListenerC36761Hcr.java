package p000X;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: X.Hcr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnApplyWindowInsetsListenerC36761Hcr implements View.OnApplyWindowInsetsListener {
    public static final ViewOnApplyWindowInsetsListenerC36761Hcr A00 = new ViewOnApplyWindowInsetsListenerC36761Hcr();

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C24750yX.A0I(view, windowInsets);
        AbstractC36438HSt.A1C(view, view.getPaddingLeft(), windowInsets.getSystemWindowInsetTop());
        return windowInsets;
    }
}
