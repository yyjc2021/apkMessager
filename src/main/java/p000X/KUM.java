package p000X;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes8.dex */
public final class KUM implements Runnable {
    public static final String __redex_internal_original_name = "EditTextWithEventHandlers$showKeyboard$1";
    public final /* synthetic */ InputMethodManager A00;
    public final /* synthetic */ C37291Hmd A01;

    public KUM(InputMethodManager inputMethodManager, C37291Hmd c37291Hmd) {
        this.A01 = c37291Hmd;
        this.A00 = inputMethodManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C37291Hmd c37291Hmd = this.A01;
        if (c37291Hmd.A0F) {
            this.A00.showSoftInput(c37291Hmd, 0);
        }
        c37291Hmd.A0F = false;
    }
}
