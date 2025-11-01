package p000X;

import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* renamed from: X.N6v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48478N6v {
    public static WeakReference A00 = AbstractC44811L6q.A0p();

    public static void A00(LJS ljs, float f) {
        ViewGroup.LayoutParams layoutParams = ljs.getLayoutParams();
        if (layoutParams instanceof WindowManager.LayoutParams) {
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            layoutParams2.verticalMargin = f;
            ViewManager viewManager = (ViewManager) ljs.getContext().getSystemService("window");
            if (viewManager == null) {
                throw AnonymousClass001.A0P("Window manager required but not found.");
            }
            viewManager.updateViewLayout(ljs, layoutParams2);
        }
    }
}
