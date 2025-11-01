package p000X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* renamed from: X.HCh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36039HCh implements Runnable {
    public static final String __redex_internal_original_name = "M4OmnipickerSearchEditTextSpec$postShowKeyboard$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ InputMethodManager A01;

    public RunnableC36039HCh(View view, InputMethodManager inputMethodManager) {
        this.A00 = view;
        this.A01 = inputMethodManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A00;
        InputMethodManager inputMethodManager = this.A01;
        view.requestFocus();
        inputMethodManager.showSoftInput(view, 0);
    }
}
