package p000X;

import android.content.Context;

/* loaded from: classes8.dex */
public final class KSN implements Runnable {
    public static final String __redex_internal_original_name = "ZeroRatingTabNavGatingFragment$setupButton$1$1";
    public final /* synthetic */ C45411z9 A00;

    public KSN(C45411z9 c45411z9) {
        this.A00 = c45411z9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C45411z9 c45411z9 = this.A00;
        Context context = c45411z9.getContext();
        if (context != null) {
            new C149296xU(context, new KI9(c45411z9, 1)).A00(new KID(1), "upload_audio_interstitial", 2132018898);
        }
    }
}
