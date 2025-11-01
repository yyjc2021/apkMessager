package p000X;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;

/* renamed from: X.RLi */
/* loaded from: classes10.dex */
public final class RunnableC54738RLi implements Runnable {
    public static final String __redex_internal_original_name = "FrontFlashController$3";
    public final /* synthetic */ QZf A00;

    public RunnableC54738RLi(QZf qZf) {
        this.A00 = qZf;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view;
        QZf qZf = this.A00;
        LinearLayout.LayoutParams layoutParams = QZf.A05;
        if (qZf.A02 && (view = qZf.A01) != null && (view.getContext() instanceof Activity)) {
            qZf.A02 = false;
            view.animate().alpha(0.5f).setDuration(200L).setListener(new C51675OxT(view, qZf));
        }
    }
}
