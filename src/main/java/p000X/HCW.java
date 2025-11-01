package p000X;

import com.facebook.messaging.threadview.params.ThreadViewParams;

/* loaded from: classes7.dex */
public final class HCW implements Runnable {
    public static final String __redex_internal_original_name = "ArmadilloThreadViewLauncher$launchThreadView$1$1$onSuccess$1";
    public final /* synthetic */ C34041dG A00;
    public final /* synthetic */ ThreadViewParams A01;

    public HCW(C34041dG c34041dG, ThreadViewParams threadViewParams) {
        this.A00 = c34041dG;
        this.A01 = threadViewParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34041dG c34041dG = this.A00;
        C34011dC.A05(c34041dG.A00, this.A01);
    }
}
