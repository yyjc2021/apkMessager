package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.DeC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28627DeC implements Runnable {
    public static final String __redex_internal_original_name = "MsgrQuicksnapComposerCaptureButtonsAdapter$onAttachedToRecyclerView$1";
    public final /* synthetic */ RecyclerView A00;

    public RunnableC28627DeC(RecyclerView recyclerView) {
        this.A00 = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.A00;
        int width = recyclerView.getWidth() / 2;
        recyclerView.setPadding(width, 0, width, 0);
        recyclerView.setClipToPadding(false);
    }
}
