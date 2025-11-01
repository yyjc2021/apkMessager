package p000X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.OverScroller;

/* renamed from: X.TuQ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59635TuQ implements Runnable {
    public static final String __redex_internal_original_name = "ZoomableViewController$gestureListener$2$1$onFling$runnable$1";
    public final /* synthetic */ SKU A00;
    public final /* synthetic */ C59143Tj7 A01;

    public RunnableC59635TuQ(SKU sku, C59143Tj7 c59143Tj7) {
        this.A01 = c59143Tj7;
        this.A00 = sku;
    }

    @Override // java.lang.Runnable
    public void run() {
        C59143Tj7 c59143Tj7 = this.A01;
        FrameLayout.LayoutParams layoutParams = C59143Tj7.A0b;
        OverScroller overScroller = c59143Tj7.A0K;
        overScroller.computeScrollOffset();
        c59143Tj7.A04 = overScroller.getCurrX();
        c59143Tj7.A05 = overScroller.getCurrY();
        float currX = overScroller.getCurrX();
        float currY = overScroller.getCurrY();
        View view = c59143Tj7.A0H;
        view.setTranslationX(currX);
        view.setTranslationY(currY);
        if (overScroller.isFinished()) {
            C59143Tj7.A01(c59143Tj7);
        } else {
            this.A00.postOnAnimation(this);
        }
    }
}
