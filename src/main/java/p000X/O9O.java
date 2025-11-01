package p000X;

import android.view.View;

/* loaded from: classes9.dex */
public final class O9O implements Runnable {
    public static final String __redex_internal_original_name = "SharedElementContainerTransition$setupTransition$1$1";
    public final /* synthetic */ View A00;

    public O9O(View view) {
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.setVisibility(0);
    }
}
