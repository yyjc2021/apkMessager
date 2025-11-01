package p000X;

import android.view.View;

/* loaded from: classes7.dex */
public final class HAB implements Runnable {
    public static final String __redex_internal_original_name = "PollStickerOverlayExperimentalController$3";
    public final /* synthetic */ TVv A00;

    public HAB(TVv tVv) {
        this.A00 = tVv;
    }

    @Override // java.lang.Runnable
    public void run() {
        C02M.A05("PollStickerOverlayController.Runnable1.run", -571641244);
        try {
            TVv tVv = this.A00;
            int[] iArr = TVv.A0c;
            View view = tVv.A05;
            if (view != null) {
                view.setVisibility(0);
            }
            tVv.A0A();
            C02M.A00(-823089451);
        } catch (Throwable th) {
            C02M.A00(-198645495);
            throw th;
        }
    }
}
