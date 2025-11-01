package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;

/* loaded from: classes10.dex */
public final class RT8 implements Runnable {
    public static final String __redex_internal_original_name = "FrontFlashController$2";
    public final /* synthetic */ long A00;
    public final /* synthetic */ QZf A01;
    public final /* synthetic */ C53458QIe A02;

    public RT8(QZf qZf, C53458QIe c53458QIe, long j) {
        this.A01 = qZf;
        this.A00 = j;
        this.A02 = c53458QIe;
    }

    @Override // java.lang.Runnable
    public void run() {
        Window window;
        QZf qZf = this.A01;
        long j = this.A00;
        C53458QIe c53458QIe = this.A02;
        LinearLayout.LayoutParams layoutParams = QZf.A05;
        View view = qZf.A01;
        if (view != null) {
            Context context = view.getContext();
            if (!(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null) {
                return;
            }
            qZf.A02 = true;
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = 1.0f;
            window.setAttributes(attributes);
            window.addContentView(view, QZf.A05);
            view.setAlpha(0.5f);
            view.setVisibility(0);
            view.animate().alpha(1.0f).setDuration(200L).setListener(new C51674OxS(qZf, c53458QIe));
            ((P35) qZf.A03).A00.postDelayed(qZf.A04, j);
        }
    }
}
