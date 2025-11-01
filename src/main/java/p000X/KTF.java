package p000X;

import com.facebook.p116ui.search.SearchEditText;

/* loaded from: classes8.dex */
public final class KTF implements Runnable {
    public static final String __redex_internal_original_name = "SearchEditText$2";
    public final /* synthetic */ SearchEditText A00;

    public KTF(SearchEditText searchEditText) {
        this.A00 = searchEditText;
    }

    @Override // java.lang.Runnable
    public void run() {
        SearchEditText.A01(this.A00, true);
    }
}
