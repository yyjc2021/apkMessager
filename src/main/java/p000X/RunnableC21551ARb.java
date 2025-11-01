package p000X;

import android.view.inputmethod.InputMethodManager;

/* renamed from: X.ARb */
/* loaded from: classes5.dex */
public final class RunnableC21551ARb implements Runnable {
    public static final String __redex_internal_original_name = "TextInputComponentSpec$EditTextWithEventHandlers$showKeyboard$1";
    public final /* synthetic */ InputMethodManager A00;
    public final /* synthetic */ C7yJ A01;

    public RunnableC21551ARb(InputMethodManager inputMethodManager, C7yJ c7yJ) {
        this.A01 = c7yJ;
        this.A00 = inputMethodManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7yJ c7yJ = this.A01;
        if (c7yJ.A0C) {
            this.A00.showSoftInput(c7yJ, 0);
        }
        c7yJ.A0C = false;
    }
}
