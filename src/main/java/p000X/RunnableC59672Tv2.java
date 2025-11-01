package p000X;

import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioTransport;
import java.util.Map;

/* renamed from: X.Tv2, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59672Tv2 implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$audioDeviceSetTransport$1";
    public final /* synthetic */ TFD A00;
    public final /* synthetic */ AppDrivenAudioTransport A01;

    public RunnableC59672Tv2(TFD tfd, AppDrivenAudioTransport appDrivenAudioTransport) {
        this.A00 = tfd;
        this.A01 = appDrivenAudioTransport;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C78333kU.A01("AndroidAudioStateManager", "audioDeviceSetTransport::begin");
        TFD tfd = this.A00;
        Map mapA0D = C05A.A0D(C18N.A17("app_driven_audio_setup_for_rtc_begin", String.valueOf(tfd.A00)), C18N.A17("app_driven_audio_setup_for_rtc_end", String.valueOf(tfd.A01)));
        AppDrivenAudioTransport appDrivenAudioTransport = this.A01;
        appDrivenAudioTransport.notifyStringEvents(2, mapA0D);
        tfd.A03.setTransport(appDrivenAudioTransport);
        C78333kU.A01("AndroidAudioStateManager", "audioDeviceSetTransport::end");
    }
}
