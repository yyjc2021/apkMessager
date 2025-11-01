package p000X;

import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;

/* loaded from: classes8.dex */
public final class KTP implements Runnable {
    public static final String __redex_internal_original_name = "TokenizedAutoCompleteTextView$1";
    public final /* synthetic */ TokenizedAutoCompleteTextView A00;

    public KTP(TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView) {
        this.A00 = tokenizedAutoCompleteTextView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.requestLayout();
    }
}
