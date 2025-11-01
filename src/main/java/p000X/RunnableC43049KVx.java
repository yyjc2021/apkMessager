package p000X;

import android.view.View;

/* renamed from: X.KVx */
/* loaded from: classes8.dex */
public final class RunnableC43049KVx implements Runnable {
    public static final String __redex_internal_original_name = "DialtoneBannerTooltipUtil$2";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C41692Jlt A01;
    public final /* synthetic */ AbstractC42488K9m A02;

    public RunnableC43049KVx(View view, C41692Jlt c41692Jlt, AbstractC42488K9m abstractC42488K9m) {
        this.A01 = c41692Jlt;
        this.A00 = view;
        this.A02 = abstractC42488K9m;
    }

    @Override // java.lang.Runnable
    public void run() {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        View view = this.A00;
        view.getLocationInWindow(iArrA1Z);
        if (iArrA1Z[0] == 0 && iArrA1Z[1] == 0) {
            view.removeCallbacks(this);
        } else {
            view.removeCallbacks(this);
            this.A02.A01(view);
        }
    }
}
