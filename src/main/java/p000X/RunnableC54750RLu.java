package p000X;

import com.facebook.cameracore.mediapipeline.capturemode.boomerang.VideoOnlyRecorder;

/* renamed from: X.RLu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54750RLu implements Runnable {
    public static final String __redex_internal_original_name = "BoomerangOutputFrameHandler$4";
    public final /* synthetic */ R3H A00;

    public RunnableC54750RLu(R3H r3h) {
        this.A00 = r3h;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        R3H r3h = this.A00;
        QEO qeo = r3h.A09;
        long jA07 = AbstractC93734aB.A07((r3h.A03 - 1) * r3h.A08.A01);
        R72 r72 = qeo.A00;
        VideoOnlyRecorder videoOnlyRecorder = r72.A04;
        if (videoOnlyRecorder != null) {
            videoOnlyRecorder.A0D = jA07;
        }
        r72.A03 = null;
        R72.A04(r72);
        R72.A03(r72);
    }
}
