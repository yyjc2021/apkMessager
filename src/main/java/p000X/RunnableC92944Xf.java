package p000X;

import android.view.inputmethod.InputMethodManager;
import com.facebook.widget.text.BetterEditTextView;

/* renamed from: X.4Xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC92944Xf implements Runnable {
    public static final String __redex_internal_original_name = "MessageComposerEditor$showSoftInputWithDelay$1";
    public final /* synthetic */ C866241k A00;

    public RunnableC92944Xf(C866241k c866241k) {
        this.A00 = c866241k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C866241k c866241k = this.A00;
        BetterEditTextView betterEditTextView = c866241k.A02;
        betterEditTextView.requestFocus();
        ((InputMethodManager) C273418w.A0D(c866241k.A00)).showSoftInput(betterEditTextView, 0);
    }
}
