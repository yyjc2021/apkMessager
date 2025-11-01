package p000X;

import android.widget.ImageView;

/* loaded from: classes7.dex */
public final class HBV implements Runnable {
    public static final String __redex_internal_original_name = "DefaultSelfieReviewFragment$onViewCreated$3";
    public final /* synthetic */ C32380FDq A00;

    public HBV(C32380FDq c32380FDq) {
        this.A00 = c32380FDq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C32380FDq c32380FDq = this.A00;
        ImageView imageView = c32380FDq.A05;
        C24750yX.A0F(imageView);
        imageView.requestLayout();
        ImageView imageView2 = c32380FDq.A05;
        C24750yX.A0F(imageView2);
        imageView2.animate().alpha(1.0f).start();
    }
}
