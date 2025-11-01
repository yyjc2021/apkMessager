package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;

/* renamed from: X.6ZL */
/* loaded from: classes4.dex */
public final class C6ZL {
    public static final void A00(Fragment fragment, FullScreenDialogFragment fullScreenDialogFragment) {
        Context context;
        View view;
        if (fragment.isResumed()) {
            if (!((C131596Hk) C28231Dh.A01(fragment.requireContext(), 67679)).A04 || (context = fragment.getContext()) == null || !AbstractC31971Xk.A00(context) || (view = fragment.mView) == null) {
                AbstractC33408Fp9.A00(fragment, fullScreenDialogFragment);
                return;
            }
            ((InputMethodManager) C28231Dh.A01(fragment.requireContext(), 131209)).hideSoftInputFromWindow(view.getWindowToken(), 0);
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC34519Gar(viewTreeObserver, fragment, fullScreenDialogFragment));
        }
    }
}
