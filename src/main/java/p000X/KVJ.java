package p000X;

import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class KVJ implements Runnable {
    public static final String __redex_internal_original_name = "PlaybackControllerImpl$issueDelayedSeek$mDelaySeekRunnable$1";
    public final /* synthetic */ C51056OjJ A00;
    public final /* synthetic */ AtomicReference A01;

    public KVJ(C51056OjJ c51056OjJ, AtomicReference atomicReference) {
        this.A00 = c51056OjJ;
        this.A01 = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6JV c6jv;
        Object obj;
        VideoPlayerParams videoPlayerParamsAi8;
        C6IC c6ic;
        C51056OjJ c51056OjJ = this.A00;
        if (c51056OjJ.A0H != null) {
            C82663sU c82663sU = (C82663sU) this.A01.get();
            c51056OjJ.A0p.set(null);
            c51056OjJ.A0o.set(null);
            if (c82663sU == null || (c6jv = (C6JV) c82663sU.A01) == null || (obj = c82663sU.A00) == null || (videoPlayerParamsAi8 = c51056OjJ.A09.Ai8()) == null || !C24750yX.areEqual(videoPlayerParamsAi8.A0u, obj) || (c6ic = c51056OjJ.A0H) == null) {
                return;
            }
            c6ic.A0A(new C6JV(c6jv.A03, c6jv.A02, c6jv.A01, c6jv.A00, false, false));
        }
    }
}
