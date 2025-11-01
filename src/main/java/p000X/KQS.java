package p000X;

/* loaded from: classes8.dex */
public final class KQS implements Runnable {
    public static final String __redex_internal_original_name = "ListPopupWindow$ResizePopupRunnable";
    public final /* synthetic */ K24 A00;

    public KQS(K24 k24) {
        this.A00 = k24;
    }

    @Override // java.lang.Runnable
    public void run() {
        K24 k24 = this.A00;
        C37335Ho0 c37335Ho0 = k24.A0A;
        if (c37335Ho0 == null || !c37335Ho0.isAttachedToWindow() || k24.A0A.getCount() <= k24.A0A.getChildCount()) {
            return;
        }
        k24.A0A.getChildCount();
        k24.A09.setInputMethodMode(2);
        k24.D9M();
    }
}
