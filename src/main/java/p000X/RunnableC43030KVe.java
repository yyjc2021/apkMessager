package p000X;

import android.widget.AutoCompleteTextView;

/* renamed from: X.KVe */
/* loaded from: classes8.dex */
public final class RunnableC43030KVe implements Runnable {
    public static final String __redex_internal_original_name = "DropdownMenuEndIconDelegate$5$1";
    public final /* synthetic */ AutoCompleteTextView A00;
    public final /* synthetic */ C42721KIt A01;

    public RunnableC43030KVe(AutoCompleteTextView autoCompleteTextView, C42721KIt c42721KIt) {
        this.A01 = c42721KIt;
        this.A00 = autoCompleteTextView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.removeTextChangedListener(this.A01.A00.A04);
    }
}
