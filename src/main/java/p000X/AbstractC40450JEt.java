package p000X;

import android.graphics.Rect;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.util.List;

/* renamed from: X.JEt */
/* loaded from: classes8.dex */
public abstract class AbstractC40450JEt {
    public static final boolean A00(View view) {
        List<Rect> boundingRects;
        DisplayCutout displayCutout;
        C24750yX.A0G(view, 0);
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) {
            boundingRects = C17700kr.A00;
        } else {
            boundingRects = displayCutout.getBoundingRects();
            C24750yX.A0C(boundingRects);
        }
        if (!boundingRects.isEmpty()) {
            try {
                Class<?> clsLoadClass = view.getContext().getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
                Object objInvoke = clsLoadClass.getMethod("hasNotchInScreen", null).invoke(clsLoadClass, null);
                C24750yX.A0K(objInvoke, C18M.A00(1));
                if (!AnonymousClass001.A1U(objInvoke)) {
                    return true;
                }
            } catch (Throwable unused) {
                return true;
            }
        }
        return false;
    }
}
