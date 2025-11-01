package p000X;

import android.view.View;

/* renamed from: X.KQx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42919KQx implements Runnable {
    public static final String __redex_internal_original_name = "AccessibilityUtil$setFocusOnFirstAvailableView$1";
    public final /* synthetic */ View A00;

    public RunnableC42919KQx(View view) {
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewA01 = AbstractC49542Gf.A01(this.A00);
        if (viewA01 != null) {
            AbstractC49542Gf.A03(viewA01);
        }
    }
}
