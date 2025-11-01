package p000X;

import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.audio.gen.AudioOutputRoute;

/* renamed from: X.ASf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21581ASf implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioProxy$onAudioRouteChanged$audioOutputRunnable$1";
    public final /* synthetic */ AudioOutputRoute A00;
    public final /* synthetic */ C9U0 A01;

    public RunnableC21581ASf(AudioOutputRoute audioOutputRoute, C9U0 c9u0) {
        this.A01 = c9u0;
        this.A00 = audioOutputRoute;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9U0 c9u0 = this.A01;
        AudioOutputRoute audioOutputRoute = this.A00;
        AbstractC12320Yq.A01("AndroidAudioProxy.onAudioRouteChanged");
        try {
            AudioDeviceApi audioDeviceApi = c9u0.A01;
            if (audioDeviceApi != null) {
                audioDeviceApi.setAudioOutputRoute(audioOutputRoute);
            }
            C24750yX.areEqual(AudioOutputRoute.UNKNOWN, audioOutputRoute);
        } finally {
            AbstractC12330Yr.A00();
        }
    }
}
