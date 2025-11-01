package p000X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* renamed from: X.KTe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42978KTe implements Runnable {
    public static final String __redex_internal_original_name = "ViewUtils$1";
    public final /* synthetic */ View A00;

    public RunnableC42978KTe(View view) {
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.A00;
        ((InputMethodManager) AbstractC36438HSt.A0q(view)).showSoftInput(view, 1);
    }
}
