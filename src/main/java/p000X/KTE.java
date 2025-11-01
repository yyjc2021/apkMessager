package p000X;

import com.facebook.p116ui.search.SearchEditText;

/* loaded from: classes8.dex */
public final class KTE implements Runnable {
    public static final String __redex_internal_original_name = "SearchEditText$1";
    public final /* synthetic */ SearchEditText A00;

    public KTE(SearchEditText searchEditText) {
        this.A00 = searchEditText;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.clearFocus();
    }
}
