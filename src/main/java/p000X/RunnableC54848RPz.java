package p000X;

import com.facebook.cameracore.audiograph.AudioPipelineImpl;

/* renamed from: X.RPz */
/* loaded from: classes10.dex */
public final class RunnableC54848RPz implements Runnable {
    public static final String __redex_internal_original_name = "HeadsetDetector$1";
    public final /* synthetic */ C52783PtJ A00;
    public final /* synthetic */ boolean A01;

    public RunnableC54848RPz(C52783PtJ c52783PtJ, boolean z) {
        this.A00 = c52783PtJ;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        QEA qea = this.A00.A04;
        boolean z = this.A01;
        AudioPipelineImpl audioPipelineImpl = qea.A00.A03;
        if (audioPipelineImpl != null) {
            audioPipelineImpl.updateOutputRouteState(AbstractC165627oS.A00(z ? 1 : 0));
        }
    }
}
