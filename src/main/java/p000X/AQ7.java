package p000X;

import android.view.View;

/* loaded from: classes5.dex */
public final class AQ7 implements Runnable {
    public static final String __redex_internal_original_name = "SidebarExtKt$animateShow$1";
    public final /* synthetic */ View A00;

    public AQ7(View view) {
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.setVisibility(0);
    }
}
