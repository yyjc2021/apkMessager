package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class KQQ implements Runnable {
    public static final String __redex_internal_original_name = "ListPopupWindow$2";
    public final /* synthetic */ K24 A00;

    public KQQ(K24 k24) {
        this.A00 = k24;
    }

    @Override // java.lang.Runnable
    public void run() {
        K24 k24 = this.A00;
        View view = k24.A06;
        if (view == null || view.getWindowToken() == null) {
            return;
        }
        k24.D9M();
    }
}
