package p000X;

/* renamed from: X.Ttq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59611Ttq implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$audioDeviceStopRecording$1";
    public final /* synthetic */ TFD A00;

    public RunnableC59611Ttq(TFD tfd) {
        this.A00 = tfd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C78333kU.A01("AndroidAudioStateManager", "audioDeviceStopRecording::begin");
        this.A00.A03.stopRecording();
        C78333kU.A01("AndroidAudioStateManager", "audioDeviceStopRecording::end");
    }
}
