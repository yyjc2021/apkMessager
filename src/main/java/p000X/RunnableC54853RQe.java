package p000X;

import android.media.PlaybackParams;

/* renamed from: X.RQe */
/* loaded from: classes10.dex */
public final class RunnableC54853RQe implements Runnable {
    public static final String __redex_internal_original_name = "MsgrGrootPlayerImpl$setPlaybackParams$1";
    public final /* synthetic */ PlaybackParams A00;
    public final /* synthetic */ R96 A01;

    public RunnableC54853RQe(PlaybackParams playbackParams, R96 r96) {
        this.A01 = r96;
        this.A00 = playbackParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.A01.A02.D2z(this.A00.getSpeed());
        } catch (Exception e) {
            C18960nH.A0H("MsgrGrootPlayerImpl", "Error setting playback params", e);
        }
    }
}
