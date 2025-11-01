package p000X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.KRe */
/* loaded from: classes8.dex */
public final class RunnableC42926KRe implements Runnable {
    public static final String __redex_internal_original_name = "FoldersInLayoutSheetController$1";
    public final /* synthetic */ C42552KBy A00;

    public RunnableC42926KRe(C42552KBy c42552KBy) {
        this.A00 = c42552KBy;
    }

    @Override // java.lang.Runnable
    public void run() {
        View viewA0N;
        RecyclerView recyclerView = this.A00.A03;
        if (recyclerView == null || (viewA0N = AbstractC36436HSr.A0N(recyclerView)) == null) {
            return;
        }
        viewA0N.requestFocus();
        viewA0N.sendAccessibilityEvent(8);
    }
}
