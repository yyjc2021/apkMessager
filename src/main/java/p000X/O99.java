package p000X;

import android.widget.ListView;

/* loaded from: classes9.dex */
public final class O99 implements Runnable {
    public static final String __redex_internal_original_name = "FbPreferenceFragment$1";
    public final /* synthetic */ LT4 A00;

    public O99(LT4 lt4) {
        this.A00 = lt4;
    }

    @Override // java.lang.Runnable
    public void run() {
        ListView listView = this.A00.A02;
        listView.focusableViewAvailable(listView);
    }
}
