package p000X;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;

/* loaded from: classes6.dex */
public final class DEi implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ GeneratedThemeCreationFragment A00;

    public DEi(GeneratedThemeCreationFragment generatedThemeCreationFragment) {
        this.A00 = generatedThemeCreationFragment;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C24750yX.A0I(view, windowInsets);
        Insets insets = windowInsets.getInsets(WindowInsets.Type.ime() | WindowInsets.Type.systemBars());
        C24750yX.A0C(insets);
        GeneratedThemeCreationFragment generatedThemeCreationFragment = this.A00;
        generatedThemeCreationFragment.A0V = windowInsets.isVisible(WindowInsets.Type.ime());
        view.setPadding(view.getPaddingLeft(), insets.top, view.getPaddingRight(), insets.bottom);
        AbstractC22353AkE.A1M(generatedThemeCreationFragment.A0q, insets.bottom);
        GeneratedThemeCreationFragment.A0L(generatedThemeCreationFragment);
        return WindowInsets.CONSUMED;
    }
}
