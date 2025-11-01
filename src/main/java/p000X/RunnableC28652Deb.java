package p000X;

import com.facebook.litho.LithoView;

/* renamed from: X.Deb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28652Deb implements Runnable {
    public static final String __redex_internal_original_name = "NoteViewerConsumptionFragment$onFragmentCreate$3$1";
    public final /* synthetic */ B55 A00;

    public RunnableC28652Deb(B55 b55) {
        this.A00 = b55;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B55 b55 = this.A00;
        LithoView lithoView = b55.A06;
        if (lithoView != null) {
            lithoView.setOnClickListener(new ViewOnClickListenerC27913DEm(b55, 1));
        }
    }
}
