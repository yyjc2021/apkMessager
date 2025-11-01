package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class KV3 implements Runnable {
    public static final String __redex_internal_original_name = "PaymentsViewHelper$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C41962JsX A01;

    public KV3(View view, C41962JsX c41962JsX) {
        this.A01 = c41962JsX;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.A00;
        view.requestFocus();
        if (AbstractC879047q.A00(view.getContext())) {
            view.sendAccessibilityEvent(8);
        }
    }
}
