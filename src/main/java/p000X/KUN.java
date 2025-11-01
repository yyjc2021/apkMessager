package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class KUN implements Runnable {
    public static final String __redex_internal_original_name = "HorizontalScrollLithoView$setScrollPosition$$inlined$doOnPreDraw$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C37313HnJ A01;

    public KUN(View view, C37313HnJ c37313HnJ) {
        this.A00 = view;
        this.A01 = c37313HnJ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C37313HnJ c37313HnJ = this.A01;
        C40133J1x c40133J1x = c37313HnJ.A01;
        if (c40133J1x != null) {
            int i = c40133J1x.A00;
            if (i != -1) {
                c37313HnJ.setScrollX(i);
                return;
            }
            if (c37313HnJ.getLayoutDirection() == 1) {
                c37313HnJ.fullScroll(66);
            }
            c40133J1x.A00 = c37313HnJ.getScrollX();
        }
    }
}
