package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import com.facebook.common.dextricks.Constants;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.resources.compat.RedexResourcesCompat;
import kotlin.Deprecated;

/* renamed from: X.1vV */
/* loaded from: classes2.dex */
public final class C43411vV {
    public static int A00 = -1;
    public static final C43411vV A01 = new C43411vV();

    @Deprecated(message = "For APIs >= 20, you should instead rely on {@link WindowInsets}. See {@link\n   *     ViewUtil#onSystemWindowInsets}")
    public static final int A00(Resources resources) {
        int dimensionPixelSize;
        C24750yX.A0G(resources, 0);
        synchronized (A01) {
            if (A05()) {
                dimensionPixelSize = A00;
            } else {
                int identifier = RedexResourcesCompat.getIdentifier(resources, "status_bar_height", "dimen", "android");
                dimensionPixelSize = identifier <= 0 ? 0 : resources.getDimensionPixelSize(identifier);
            }
        }
        return dimensionPixelSize;
    }

    @Deprecated(message = "For APIs >= 20, you should instead rely on {@link WindowInsets}. See {@link\n   *     ViewUtil#onSystemWindowInsets}")
    public static final int A01(Resources resources, Window window) {
        int iA00;
        int i;
        int iA002;
        C24750yX.A0G(resources, 0);
        C43411vV c43411vV = A01;
        synchronized (c43411vV) {
            if (A05()) {
                iA00 = A00;
            } else {
                if (window != null) {
                    Context context = window.getContext();
                    C24750yX.A0C(context);
                    if (AbstractC41561rs.A01(context) && (iA002 = JFV.A00(window)) > 0) {
                        return iA002;
                    }
                }
                iA00 = A00(resources);
                if (iA00 <= 0) {
                    if (window != null) {
                        synchronized (c43411vV) {
                            if (A05()) {
                                i = A00;
                            } else {
                                Rect rect = new Rect();
                                window.getDecorView().getWindowVisibleDisplayFrame(rect);
                                i = rect.top;
                            }
                        }
                        if (i > 0) {
                            return i;
                        }
                    }
                    return (int) TypedValue.applyDimension(1, 25.0f, resources.getDisplayMetrics());
                }
            }
        }
        return iA00;
    }

    public static final void A02(Window window, int i) {
        View viewFindViewById;
        C24750yX.A0G(window, 0);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(i);
        C4A5 c4a5A03 = C1CO.A03();
        Context context = window.getContext();
        C24750yX.A0C(context);
        if (AbstractC41561rs.A01(context) && ((MobileConfigUnsafeContext) c4a5A03).Ac4(2378182232852922706L) && (viewFindViewById = window.findViewById(R.id._name_removed__res_0x7f0b1542)) != null) {
            viewFindViewById.setBackgroundColor(i);
        }
    }

    public static final void A03(Window window, boolean z) {
        C24750yX.A0G(window, 0);
        if (C0BY.A00()) {
            AbstractC43381vS.A01(window, z);
        } else {
            A04(window, z);
        }
    }

    public static final void A04(Window window, boolean z) {
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        View decorView = window.getDecorView();
        int i = systemUiVisibility | Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
        if (z) {
            i = systemUiVisibility & (-8193);
        }
        decorView.setSystemUiVisibility(i);
    }

    public static final boolean A05() {
        boolean z;
        synchronized (A01) {
            z = A00 > 0;
        }
        return z;
    }
}
