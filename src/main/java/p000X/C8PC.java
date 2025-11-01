package p000X;

import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.audio.gen.AudioDeviceModule;
import com.facebook.rsys.audio.gen.AudioInputRoute;
import com.facebook.rsys.audio.gen.AudioOutputRoute;

/* renamed from: X.8PC */
/* loaded from: classes5.dex */
public final class C8PC extends C9U2 {
    public AudioApi A00;
    public AudioDeviceApi A01;

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public AudioInputRoute createInitialAudioInputRoute() {
        AudioInputRoute audioInputRoute = AudioInputRoute.DEFAULT;
        C24750yX.A0D(audioInputRoute);
        return audioInputRoute;
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public AudioOutputRoute createInitialAudioOutputRoute() {
        AudioOutputRoute audioOutputRoute = AudioOutputRoute.UNKNOWN;
        C24750yX.A0D(audioOutputRoute);
        return audioOutputRoute;
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setApi(AudioApi audioApi) {
        C24750yX.A0G(audioApi, 0);
        this.A00 = audioApi;
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setAudioDeviceModule(AudioDeviceModule audioDeviceModule) {
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setAudioInputRoute(AudioInputRoute audioInputRoute) {
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setAudioOn(boolean z, boolean z2) {
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setAudioOutputRoute(AudioOutputRoute audioOutputRoute, boolean z) {
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setDeviceApi(AudioDeviceApi audioDeviceApi) {
        C24750yX.A0G(audioDeviceApi, 0);
        this.A01 = audioDeviceApi;
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setIsCallActive(boolean z) {
    }
}
