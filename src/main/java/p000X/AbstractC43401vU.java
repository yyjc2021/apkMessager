package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;

/* renamed from: X.1vU */
/* loaded from: classes2.dex */
public abstract class AbstractC43401vU {
    public static final void A00(Activity activity, Window window, int i) {
        View viewFindViewById;
        A01(activity, window, i);
        Context context = window.getContext();
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        Context context2 = window.getContext();
        C24750yX.A0C(context2);
        if (AbstractC41561rs.A01(context2) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378182232852922706L) && (viewFindViewById = window.findViewById(R.id._name_removed__res_0x7f0b162f)) != null) {
            viewFindViewById.setBackgroundColor(i);
        }
    }

    public static final void A01(Activity activity, final Window window, final int i) {
        if (!C24750yX.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            window.addFlags(Integer.MIN_VALUE);
            window.setNavigationBarColor(i);
            return;
        }
        if (activity == null) {
            Context context = window.getContext();
            if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
                return;
            }
        }
        activity.runOnUiThread(new Runnable() { // from class: X.3YX
            public static final String __redex_internal_original_name = "SystemNavigationBarUtil$setNavigationBarColorInternal$1";

            @Override // java.lang.Runnable
            public final void run() {
                Window window2 = window;
                window2.addFlags(Integer.MIN_VALUE);
                window2.setNavigationBarColor(i);
            }
        });
    }

    public static final void A02(View view, Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 30) {
            if (z) {
                window.setDecorFitsSystemWindows(false);
                return;
            } else {
                window.setDecorFitsSystemWindows(true);
                return;
            }
        }
        int systemUiVisibility = view.getSystemUiVisibility();
        int i = systemUiVisibility | 512;
        if (!z) {
            i = systemUiVisibility & (-513);
        }
        view.setSystemUiVisibility(i);
    }

    public static final void A03(Window window, int i) {
        C24750yX.A0G(window, 0);
        Context context = window.getContext();
        A00(context instanceof Activity ? (Activity) context : null, window, i);
    }

    public static final void A04(Window window, boolean z) {
        if (C0BY.A00()) {
            A05(window, z);
            return;
        }
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        View decorView = window.getDecorView();
        int i = systemUiVisibility | 16;
        if (z) {
            i = systemUiVisibility & (-17);
        }
        decorView.setSystemUiVisibility(i);
    }

    public static final void A05(Window window, boolean z) {
        WindowInsetsController windowInsetsController = window.getDecorView().getWindowInsetsController();
        if (windowInsetsController != null) {
            windowInsetsController.setSystemBarsAppearance(z ? 0 : 16, 16);
        }
    }
}
