package p000X;

/* loaded from: classes9.dex */
public final class LE8 implements Runnable {
    public static final String __redex_internal_original_name = "CDSBottomSheetContainerView$fadeOutGradientBackground$1$1";
    public final /* synthetic */ C36830Hdz A00;
    public final /* synthetic */ LDY A01;

    public LE8(C36830Hdz c36830Hdz, LDY ldy) {
        this.A00 = c36830Hdz;
        this.A01 = ldy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C36830Hdz c36830Hdz = this.A00;
        c36830Hdz.post(new LFP(c36830Hdz, this.A01));
    }
}
