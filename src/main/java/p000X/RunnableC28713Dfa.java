package p000X;

import com.facebook.litho.LithoView;

/* renamed from: X.Dfa */
/* loaded from: classes6.dex */
public final class RunnableC28713Dfa implements Runnable {
    public static final String __redex_internal_original_name = "SubThreadListFragment$maybeUpdateContent$1";
    public final /* synthetic */ C1GB A00;
    public final /* synthetic */ B69 A01;

    public RunnableC28713Dfa(C1GB c1gb, B69 b69) {
        this.A01 = b69;
        this.A00 = c1gb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LithoView lithoView;
        B69 b69 = this.A01;
        if (b69.getContext() == null || !b69.isAdded() || (lithoView = b69.A02) == null) {
            return;
        }
        lithoView.A11(this.A00);
    }
}
