package p000X;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: X.Hcs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnApplyWindowInsetsListenerC36762Hcs implements View.OnApplyWindowInsetsListener {
    public static final ViewOnApplyWindowInsetsListenerC36762Hcs A00 = new ViewOnApplyWindowInsetsListenerC36762Hcs();

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C24750yX.A0I(view, windowInsets);
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsets.getSystemWindowInsetBottom());
        return windowInsets;
    }
}
