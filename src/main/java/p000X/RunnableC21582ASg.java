package p000X;

import com.facebook.rsys.audio.gen.AudioDeviceApi;

/* renamed from: X.ASg, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21582ASg implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioProxy$setAudioOn$runnable$1$1$audioOnRunnable$1";
    public final /* synthetic */ C9U0 A00;
    public final /* synthetic */ boolean A01;

    public RunnableC21582ASg(C9U0 c9u0, boolean z) {
        this.A00 = c9u0;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioDeviceApi audioDeviceApi = this.A00.A01;
        if (audioDeviceApi != null) {
            audioDeviceApi.setAudioActivationState(this.A01 ? 2 : 0);
        }
    }
}
