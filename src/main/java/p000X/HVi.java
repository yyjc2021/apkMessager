package p000X;

import androidx.appcompat.widget.SearchView;

/* loaded from: classes8.dex */
public final class HVi implements Runnable {
    public static final String __redex_internal_original_name = "SearchView$1";
    public final /* synthetic */ SearchView A00;

    public HVi(SearchView searchView) {
        this.A00 = searchView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.updateFocusedState();
    }
}
