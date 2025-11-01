package p000X;

import android.R;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* renamed from: X.0Uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C11460Uk extends AbstractC11450Uj {
    public final View A00;

    @Override // p000X.AbstractC11450Uj
    public void A01() {
        View view = this.A00;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // p000X.AbstractC11450Uj
    public void A02() {
        final View viewFindFocus = this.A00;
        if (viewFindFocus != null) {
            if (viewFindFocus.isInEditMode() || viewFindFocus.onCheckIsTextEditor()) {
                viewFindFocus.requestFocus();
            } else {
                viewFindFocus = viewFindFocus.getRootView().findFocus();
                if (viewFindFocus == null && (viewFindFocus = viewFindFocus.getRootView().findViewById(R.id.content)) == null) {
                    return;
                }
            }
            if (viewFindFocus.hasWindowFocus()) {
                viewFindFocus.post(new Runnable() { // from class: X.0Ui
                    public static final String __redex_internal_original_name = "SoftwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view = viewFindFocus;
                        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                    }
                });
            }
        }
    }

    public C11460Uk(View view) {
        this.A00 = view;
    }
}
