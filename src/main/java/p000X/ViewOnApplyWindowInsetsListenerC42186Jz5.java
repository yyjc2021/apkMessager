package p000X;

import android.graphics.Rect;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.util.List;

/* renamed from: X.Jz5 */
/* loaded from: classes8.dex */
public final class ViewOnApplyWindowInsetsListenerC42186Jz5 implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ JPV A00;

    public ViewOnApplyWindowInsetsListenerC42186Jz5(JPV jpv) {
        this.A00 = jpv;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        List<Rect> boundingRects;
        List<Rect> boundingRects2;
        DisplayCutout displayCutout;
        DisplayCutout displayCutout2;
        C24750yX.A0I(view, windowInsets);
        JPV jpv = this.A00;
        WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsets);
        C131606Hl c131606Hl = jpv.A01;
        if (c131606Hl.A00 == -1 && c131606Hl.A01 == -1) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null || (displayCutout2 = rootWindowInsets.getDisplayCutout()) == null) {
                boundingRects = C17700kr.A00;
            } else {
                boundingRects = displayCutout2.getBoundingRects();
                C24750yX.A0C(boundingRects);
            }
            int iHeight = 0;
            for (Rect rect : boundingRects) {
                if (rect.height() > iHeight) {
                    iHeight = rect.height();
                }
            }
            c131606Hl.A00 = iHeight;
            WindowInsets rootWindowInsets2 = view.getRootWindowInsets();
            if (rootWindowInsets2 == null || (displayCutout = rootWindowInsets2.getDisplayCutout()) == null) {
                boundingRects2 = C17700kr.A00;
            } else {
                boundingRects2 = displayCutout.getBoundingRects();
                C24750yX.A0C(boundingRects2);
            }
            int iHeight2 = 0;
            for (Rect rect2 : boundingRects2) {
                if (rect2.top == 0 && rect2.height() > iHeight2) {
                    iHeight2 = rect2.height();
                }
            }
            c131606Hl.A01 = iHeight2;
            InterfaceC44219Kt1 interfaceC44219Kt1 = jpv.A00;
            if (interfaceC44219Kt1 != null) {
                interfaceC44219Kt1.Ct9();
            }
        }
        return windowInsetsOnApplyWindowInsets;
    }
}
