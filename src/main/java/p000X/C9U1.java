package p000X;

import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.audio.gen.AudioDeviceModule;
import com.facebook.rsys.audio.gen.AudioInputRoute;
import com.facebook.rsys.audio.gen.AudioOutputRoute;
import com.facebook.rsys.audio.gen.AudioProxy;

/* renamed from: X.9U1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9U1 extends C9U2 {
    public AudioApi A00;
    public final AudioProxy A01;

    public C9U1(AudioProxy audioProxy) {
        this.A01 = audioProxy;
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public AudioInputRoute createInitialAudioInputRoute() {
        AudioInputRoute audioInputRouteCreateInitialAudioInputRoute = this.A01.createInitialAudioInputRoute();
        C24750yX.A0C(audioInputRouteCreateInitialAudioInputRoute);
        return audioInputRouteCreateInitialAudioInputRoute;
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public AudioOutputRoute createInitialAudioOutputRoute() {
        AudioOutputRoute audioOutputRouteCreateInitialAudioOutputRoute = this.A01.createInitialAudioOutputRoute();
        C24750yX.A0C(audioOutputRouteCreateInitialAudioOutputRoute);
        return audioOutputRouteCreateInitialAudioOutputRoute;
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setApi(AudioApi audioApi) {
        C24750yX.A0G(audioApi, 0);
        this.A00 = audioApi;
        this.A01.setApi(audioApi);
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setAudioDeviceModule(AudioDeviceModule audioDeviceModule) {
        C24750yX.A0G(audioDeviceModule, 0);
        this.A01.setAudioDeviceModule(audioDeviceModule);
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setAudioInputRoute(AudioInputRoute audioInputRoute) {
        C24750yX.A0G(audioInputRoute, 0);
        this.A01.setAudioInputRoute(audioInputRoute);
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setAudioOn(boolean z, boolean z2) {
        this.A01.setAudioOn(z, z2);
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setAudioOutputRoute(AudioOutputRoute audioOutputRoute, boolean z) {
        C24750yX.A0G(audioOutputRoute, 0);
        this.A01.setAudioOutputRoute(audioOutputRoute, z);
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setDeviceApi(AudioDeviceApi audioDeviceApi) {
        C24750yX.A0G(audioDeviceApi, 0);
        this.A01.setDeviceApi(audioDeviceApi);
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setIsCallActive(boolean z) {
        this.A01.setIsCallActive(z);
    }
}
