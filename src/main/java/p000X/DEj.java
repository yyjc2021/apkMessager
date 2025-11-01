package p000X;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes6.dex */
public final class DEj implements View.OnApplyWindowInsetsListener {
    public static final DEj A00 = new DEj();

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C24750yX.A0I(view, windowInsets);
        Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
        C24750yX.A0C(insets);
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return WindowInsets.CONSUMED;
    }
}
