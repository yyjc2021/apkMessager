package p000X;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* renamed from: X.Jz7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnApplyWindowInsetsListenerC42188Jz7 implements View.OnApplyWindowInsetsListener {
    public static final ViewOnApplyWindowInsetsListenerC42188Jz7 A00 = new ViewOnApplyWindowInsetsListenerC42188Jz7();

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C24750yX.A0I(view, windowInsets);
        Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.ime());
        C24750yX.A0C(insets);
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return WindowInsets.CONSUMED;
    }
}
