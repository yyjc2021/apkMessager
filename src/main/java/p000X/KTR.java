package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class KTR implements Runnable {
    public static final String __redex_internal_original_name = "CustomizeThemeLongPressListener$onLongPress$1";
    public final /* synthetic */ View A00;

    public KTR(View view) {
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.performHapticFeedback(0);
    }
}
