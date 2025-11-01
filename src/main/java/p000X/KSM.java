package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;

/* loaded from: classes8.dex */
public final class KSM implements Runnable {
    public static final String __redex_internal_original_name = "ZeroRatingStatusBarFragment$onCreateView$2$1";
    public final /* synthetic */ C37776HxH A00;

    public KSM(C37776HxH c37776HxH) {
        this.A00 = c37776HxH;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C37776HxH c37776HxH = this.A00;
        Context context = ((Fragment) c37776HxH.mFragmentManager.A0U.A0B().get(0)).getContext();
        if (context != null) {
            new C149296xU(context, new KI9(c37776HxH, 0)).A00(new KID(0), "upload_audio_interstitial", 2132018877);
        }
    }
}
