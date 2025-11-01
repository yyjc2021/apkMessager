package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DfK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28697DfK implements Runnable {
    public static final String __redex_internal_original_name = "AiBotImmersiveActiveFragment$observeUiState$1$1$4$1$1";
    public final /* synthetic */ B6C A00;
    public final /* synthetic */ E6C A01;

    @NeverInline
    public RunnableC28697DfK(B6C b6c, E6C e6c) {
        this.A00 = b6c;
        this.A01 = e6c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B6C b6c = this.A00;
        E6C e6c = this.A01;
        if (e6c instanceof BUu) {
            b6c.ARf(((BUu) e6c).A00);
        } else if (e6c instanceof DK8) {
            AbstractC22360AkL.A11(b6c);
        } else {
            if (!C24750yX.areEqual(e6c, DK9.A00)) {
                throw C18N.A16();
            }
            AbstractC27813D5o.A02(b6c.requireContext(), AbstractC22352AkD.A0w(b6c.viewModel$delegate.getValue(), 25));
        }
    }
}
