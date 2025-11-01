package p000X;

import com.facebook.resources.p103ui.FbProgressBar;

/* loaded from: classes5.dex */
public final class AQY implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewPhotoProgressView$stopProgress$1";
    public final /* synthetic */ C96B A00;

    public AQY(C96B c96b) {
        this.A00 = c96b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C96B c96b = this.A00;
        FbProgressBar fbProgressBar = c96b.A02;
        if (fbProgressBar == null) {
            C24750yX.A0O("progressCircleView");
            throw C0RU.createAndThrow();
        }
        fbProgressBar.setVisibility(8);
        C4EB c4eb = c96b.A01;
        if (c4eb != null) {
            c4eb.DGl();
        }
    }
}
