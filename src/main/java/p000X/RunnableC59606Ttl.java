package p000X;

/* renamed from: X.Ttl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59606Ttl implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$audioDeviceReleasePlayout$1";
    public final /* synthetic */ TFD A00;

    public RunnableC59606Ttl(TFD tfd) {
        this.A00 = tfd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C78333kU.A01("AndroidAudioStateManager", "audioDeviceReleasePlayout::begin");
        this.A00.A03.releasePlayout();
        C78333kU.A01("AndroidAudioStateManager", "audioDeviceReleasePlayout::end");
    }
}
