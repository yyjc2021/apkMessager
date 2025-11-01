package p000X;

import android.view.View;

/* loaded from: classes10.dex */
public final class RRU implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerImpl$maybeSetKeepScreenOn$1";
    public final /* synthetic */ C50905Ogl A00;
    public final /* synthetic */ boolean A01;

    public RRU(C50905Ogl c50905Ogl, boolean z) {
        this.A00 = c50905Ogl;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A00.A05;
        if (view != null) {
            view.setKeepScreenOn(this.A01);
        }
    }
}
