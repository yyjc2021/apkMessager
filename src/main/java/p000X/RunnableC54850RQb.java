package p000X;

import android.media.PlaybackParams;

/* renamed from: X.RQb */
/* loaded from: classes10.dex */
public final class RunnableC54850RQb implements Runnable {
    public static final String __redex_internal_original_name = "ExoPlayerImpl$setPlaybackParams$1";
    public final /* synthetic */ PlaybackParams A00;
    public final /* synthetic */ R5H A01;

    public RunnableC54850RQb(PlaybackParams playbackParams, R5H r5h) {
        this.A01 = r5h;
        this.A00 = playbackParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC165147nR interfaceC165147nR = this.A01.A00;
        float speed = this.A00.getSpeed();
        C132586Ll c132586Ll = (C132586Ll) interfaceC165147nR;
        C132586Ll.A0E(c132586Ll);
        interfaceC165147nR.D2u(new C6K1(speed, c132586Ll.A0G.A04.A00));
    }
}
