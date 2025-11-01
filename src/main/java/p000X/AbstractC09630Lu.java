package p000X;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: X.0Lu */
/* loaded from: classes.dex */
public abstract class AbstractC09630Lu {
    public static C0A1 A00(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        C0A1 c0a1A01 = C0A1.A01(null, rootWindowInsets);
        C08290Eo c08290Eo = c0a1A01.A00;
        c08290Eo.A0G(c0a1A01);
        c08290Eo.A0F(view.getRootView());
        return c0a1A01;
    }
}
