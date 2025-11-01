package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.core.widget.NestedScrollView;

/* loaded from: classes8.dex */
public final class KV7 implements Runnable {
    public static final String __redex_internal_original_name = "ConfirmationView$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C37332Hnu A01;

    public KV7(View view, C37332Hnu c37332Hnu) {
        this.A01 = c37332Hnu;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        C37332Hnu c37332Hnu = this.A01;
        NestedScrollView nestedScrollView = c37332Hnu.A04;
        View view = this.A00;
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        c37332Hnu.A04.getDrawingRect(rectA0Y);
        float f = rectA0Y.bottom;
        float bottom = view.getBottom();
        NestedScrollView.A0C(nestedScrollView, 0, f > bottom ? 0 : (int) (bottom - f), false);
    }
}
