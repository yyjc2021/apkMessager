package p000X;

import android.media.MediaCodec;

/* loaded from: classes10.dex */
public final class RLY implements Runnable {
    public static final String __redex_internal_original_name = "SyncAudioEncoder$1";
    public final /* synthetic */ C51653Ox4 A00;

    public RLY(C51653Ox4 c51653Ox4) {
        this.A00 = c51653Ox4;
    }

    @Override // java.lang.Runnable
    public void run() {
        MediaCodec mediaCodec;
        C51653Ox4 c51653Ox4 = this.A00;
        if (c51653Ox4.A08 != C0RG.A0C || (mediaCodec = ((AbstractC54342R1p) c51653Ox4).A01) == null) {
            return;
        }
        try {
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(-1L);
            iA01 = iDequeueInputBuffer >= 0 ? c51653Ox4.A01(((AbstractC54342R1p) c51653Ox4).A01, iDequeueInputBuffer) : 1;
            C51653Ox4.A00(((AbstractC54342R1p) c51653Ox4).A01, c51653Ox4);
        } catch (Exception e) {
            c51653Ox4.A04.C3K(e);
        }
        c51653Ox4.A03.postDelayed(c51653Ox4.A01, iA01 == 0 ? 0L : c51653Ox4.A00);
    }
}
