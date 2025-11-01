package p000X;

/* renamed from: X.Tto, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59609Tto implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$audioDeviceStartRecording$1";
    public final /* synthetic */ TFD A00;

    public RunnableC59609Tto(TFD tfd) {
        this.A00 = tfd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TFD tfd = this.A00;
        C78333kU.A01("AndroidAudioStateManager", "startRecordingInternal::begin");
        tfd.A03.startRecording();
        C78333kU.A01("AndroidAudioStateManager", "startRecordingInternal::end");
    }
}
