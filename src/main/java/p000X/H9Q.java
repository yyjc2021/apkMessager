package p000X;

import android.view.WindowManager;

/* loaded from: classes7.dex */
public final class H9Q implements Runnable {
    public static final String __redex_internal_original_name = "DelayedDialogBasedProgressIndicator$delayedBeginShowingProgress$1";
    public final /* synthetic */ C30629EYo A00;

    public H9Q(C30629EYo c30629EYo) {
        this.A00 = c30629EYo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            super/*X.Gfu*/.ABM();
        } catch (WindowManager.BadTokenException unused) {
            ((C34820Gfu) this.A00).A00 = null;
        }
    }
}
