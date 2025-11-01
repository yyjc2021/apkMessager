package p000X;

import android.view.View;
import android.view.WindowInsetsController;

/* renamed from: X.0Uv */
/* loaded from: classes.dex */
public abstract class AbstractC11570Uv {
    public static C11670Vf A00(View view) {
        WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        if (windowInsetsController != null) {
            return C11670Vf.A00(windowInsetsController);
        }
        return null;
    }

    public static CharSequence A01(View view) {
        return view.getStateDescription();
    }

    public static void A02(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
