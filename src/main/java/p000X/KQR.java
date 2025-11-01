package p000X;

/* loaded from: classes8.dex */
public final class KQR implements Runnable {
    public static final String __redex_internal_original_name = "ListPopupWindow$ListSelectorHider";
    public final /* synthetic */ K24 A00;

    public KQR(K24 k24) {
        this.A00 = k24;
    }

    @Override // java.lang.Runnable
    public void run() {
        C37335Ho0 c37335Ho0 = this.A00.A0A;
        if (c37335Ho0 != null) {
            c37335Ho0.A08 = true;
            c37335Ho0.requestLayout();
        }
    }
}
