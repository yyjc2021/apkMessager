package p000X;

import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioDevice;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerListener;

/* renamed from: X.TwF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59719TwF implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$setupAudioStateAndStartDevice$1";
    public final /* synthetic */ C194979Hm A00;
    public final /* synthetic */ TFD A01;
    public final /* synthetic */ AudioStateManagerListener A02;
    public final /* synthetic */ String A03;

    public RunnableC59719TwF(C194979Hm c194979Hm, TFD tfd, AudioStateManagerListener audioStateManagerListener, String str) {
        this.A01 = tfd;
        this.A03 = str;
        this.A00 = c194979Hm;
        this.A02 = audioStateManagerListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TFD tfd = this.A01;
        String str = this.A03;
        String str2 = tfd.A02;
        if (str2 != null) {
            C78333kU.A00.A06("AndroidAudioStateManager", AbstractC10760Rg.A0x("setupAudioStateForRtc called more than once without a corresponding shutdown. Current localCallId: ", str2, ", new localCallId: ", str), null);
            if (C24750yX.areEqual(tfd.A02, str)) {
                return;
            }
            String str3 = tfd.A02;
            if (str3 != null) {
                tfd.A00(str3);
            }
        }
        C194979Hm c194979Hm = this.A00;
        AudioStateManagerListener audioStateManagerListener = this.A02;
        C18P.A1I(c194979Hm, audioStateManagerListener);
        C78333kU.A01("AndroidAudioStateManager", "setupAudioStateForRtcInternal::begin");
        tfd.A00 = System.nanoTime() / 1000000;
        tfd.A02 = str;
        C201509hJ c201509hJ = tfd.A04;
        if (c201509hJ != null) {
            c201509hJ.A01(false);
        }
        AppDrivenAudioDevice appDrivenAudioDevice = tfd.A03;
        appDrivenAudioDevice.setListener(audioStateManagerListener);
        C08540Fu c08540FuA0E = C05A.A0E();
        appDrivenAudioDevice.setParameters(c08540FuA0E, c08540FuA0E, C05A.A0D(C18N.A17("preBufferingEnabled", Boolean.valueOf(c194979Hm.A01)), C18N.A17("ARCv2Enabled", Boolean.valueOf(c194979Hm.A00))));
        tfd.A01 = System.nanoTime() / 1000000;
        C78333kU.A01("AndroidAudioStateManager", "setupAudioStateForRtcInternal::end");
        C78333kU.A01("AndroidAudioStateManager", "initRecordingInternal::begin");
        appDrivenAudioDevice.initRecording(false);
        C78333kU.A01("AndroidAudioStateManager", "initRecordingInternal::end");
        C78333kU.A01("AndroidAudioStateManager", "startRecordingInternal::begin");
        appDrivenAudioDevice.startRecording();
        C78333kU.A01("AndroidAudioStateManager", "startRecordingInternal::end");
        C78333kU.A01("AndroidAudioStateManager", "initPlayoutInternal::begin");
        appDrivenAudioDevice.initPlayout(false);
        C78333kU.A01("AndroidAudioStateManager", "initPlayoutInternal::end");
        C78333kU.A01("AndroidAudioStateManager", "startPlayoutInternal::begin");
        appDrivenAudioDevice.startPlayout();
        C78333kU.A01("AndroidAudioStateManager", "startPlayoutInternal::end");
    }
}
