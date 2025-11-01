package p000X;

import android.util.Pair;

/* loaded from: classes10.dex */
public final /* synthetic */ class RLI implements Runnable {
    public static final String __redex_internal_original_name = "PreloadMediaSource$$ExternalSyntheticLambda0";
    public final /* synthetic */ C51454Otb A00;

    public /* synthetic */ RLI(C51454Otb c51454Otb) {
        this.A00 = c51454Otb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51454Otb c51454Otb = this.A00;
        c51454Otb.A0C = false;
        c51454Otb.A00 = -9223372036854775807L;
        c51454Otb.A0A = false;
        Pair pair = c51454Otb.A04;
        if (pair != null) {
            ((AbstractC51022Oig) c51454Otb).A00.Cmz(((C54284Qze) pair.first).A01);
            c51454Otb.A04 = null;
        }
        c51454Otb.A0B();
        c51454Otb.A01.removeCallbacksAndMessages(null);
        c51454Otb.A02.removeCallbacksAndMessages(null);
    }
}
