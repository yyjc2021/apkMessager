package p000X;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* loaded from: classes10.dex */
public final class RLM implements Runnable {
    public static final String __redex_internal_original_name = "StaggeredGridLayoutManager$1";
    public final /* synthetic */ StaggeredGridLayoutManager A00;

    public RLM(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.A00 = staggeredGridLayoutManager;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A1s();
    }
}
