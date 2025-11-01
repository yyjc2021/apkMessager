package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Dcy */
/* loaded from: classes6.dex */
public final class RunnableC28570Dcy implements Runnable {
    public static final String __redex_internal_original_name = "CollectionPreparationManager$updateViewportRunnable$1";
    public final /* synthetic */ C27557CxW A00;

    public RunnableC28570Dcy(C27557CxW c27557CxW) {
        this.A00 = c27557CxW;
    }

    @Override // java.lang.Runnable
    public void run() {
        C27557CxW c27557CxW = this.A00;
        RecyclerView recyclerView = c27557CxW.A02;
        if (recyclerView == null || !recyclerView.A1P()) {
            C1xM c1xM = c27557CxW.A09;
            if (c1xM.A04()) {
                c1xM.A00(1);
            }
        } else if (recyclerView.A0Z && recyclerView.getVisibility() != 8) {
            int i = c27557CxW.A01;
            if (i < 3) {
                c27557CxW.A01 = i + 1;
                recyclerView.postOnAnimation(this);
                return;
            }
            c27557CxW.A01 = 0;
            C1xM c1xM2 = c27557CxW.A09;
            if (c1xM2.A04()) {
                c1xM2.A00(1);
                return;
            }
            return;
        }
        c27557CxW.A01 = 0;
    }
}
