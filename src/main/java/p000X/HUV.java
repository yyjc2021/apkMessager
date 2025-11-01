package p000X;

import androidx.appcompat.widget.SearchView;

/* loaded from: classes8.dex */
public final class HUV implements Runnable {
    public static final String __redex_internal_original_name = "SearchView$2";
    public final /* synthetic */ SearchView A00;

    public HUV(SearchView searchView) {
        this.A00 = searchView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC37283HmO abstractC37283HmO = this.A00.mSuggestionsAdapter;
        if (abstractC37283HmO instanceof ViewOnClickListenerC37415Hq9) {
            abstractC37283HmO.AEU(null);
        }
    }
}
