package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1rz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC41631rz {
    public static final Rect A00 = new Rect();

    public static final void A00(final View view, final InterfaceC75653dP interfaceC75653dP) {
        C24750yX.A0G(view, 0);
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.1s0
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                boolean zA97;
                C24750yX.A0G(view2, 0);
                C24750yX.A0G(windowInsets, 1);
                try {
                    if (((MobileConfigUnsafeContext) ((C27251CrP) AbstractC272018e.A05(82093)).A00).Ac4(72339378253792504L)) {
                        C0PO c0poA0C = C0A1.A01(view, windowInsets).A00.A0C(7);
                        C24750yX.A0C(c0poA0C);
                        zA97 = interfaceC75653dP.A97(c0poA0C.A01, c0poA0C.A03, c0poA0C.A02, c0poA0C.A00);
                    } else {
                        zA97 = interfaceC75653dP.A97(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                    }
                    if (zA97) {
                    }
                    return view2.onApplyWindowInsets(windowInsets);
                } finally {
                    view.setOnApplyWindowInsetsListener(null);
                }
            }
        });
        view.requestApplyInsets();
    }

    @NeverInline
    public static final void A01(final View view, final Runnable runnable) {
        if (view != null) {
            if (view.isLaidOut()) {
                runnable.run();
            } else {
                final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.2wn
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        try {
                            runnable.run();
                        } finally {
                            ViewTreeObserver viewTreeObserver2 = viewTreeObserver;
                            if (!viewTreeObserver2.isAlive()) {
                                viewTreeObserver2 = view.getViewTreeObserver();
                                C24750yX.A0C(viewTreeObserver2);
                            }
                            AbstractC41631rz.A02(this, viewTreeObserver2);
                        }
                    }
                });
            }
        }
    }

    public static final void A02(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener, ViewTreeObserver viewTreeObserver) {
        C24750yX.A0G(viewTreeObserver, 0);
        if (!viewTreeObserver.isAlive()) {
            throw new IllegalArgumentException("Given dead view tree observer.");
        }
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }
}
