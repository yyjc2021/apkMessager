package p000X;

import android.view.LayoutInflater;
import android.view.ViewGroup;

/* loaded from: classes11.dex */
public final class TtM implements Runnable {
    public static final String __redex_internal_original_name = "LayoutsPreloaderUtil$preloadMontageViewerLayouts$1";
    public final /* synthetic */ LayoutInflater A00;

    public TtM(LayoutInflater layoutInflater) {
        this.A00 = layoutInflater;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C02M.A05("LayoutsPreloaderUtil:preloadMontageViewerLayouts", -1445384597);
        try {
            int[] iArr = TFA.A05;
            int i = 0;
            do {
                try {
                    this.A00.inflate(iArr[i], (ViewGroup) null);
                } catch (Throwable unused) {
                }
                i++;
            } while (i < 9);
            C02M.A00(2091101765);
        } catch (Throwable th) {
            C02M.A00(56359608);
            throw th;
        }
    }
}
