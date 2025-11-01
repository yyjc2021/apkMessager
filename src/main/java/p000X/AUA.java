package p000X;

import com.facebook.p104rp.platform.p105ui.participant.video.surfaceview.SurfaceViewVideoViewController;

/* loaded from: classes5.dex */
public final class AUA implements Runnable {
    public static final String __redex_internal_original_name = "FrameCallback$onFrame$1$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ SurfaceViewVideoViewController A02;

    public AUA(SurfaceViewVideoViewController surfaceViewVideoViewController, int i, int i2) {
        this.A02 = surfaceViewVideoViewController;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C206109q5 c206109q5 = this.A02.A03;
        if (c206109q5 != null) {
            c206109q5.A00.A05.onVideoSizeChanged(this.A01, this.A00);
        }
    }
}
