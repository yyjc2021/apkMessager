package p000X;

import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy;
import com.facebook.rsys.audiomixerholder.gen.AudioMixerHolder;
import com.facebook.rsys.audiomodule.gen.AudioModule;
import com.facebook.rsys.callmanager.gen.CallManagerClient;
import com.facebook.rsys.environmentvariables.gen.EnvironmentVariablesProxy;
import com.facebook.rsys.execution.gen.TaskExecutor;

/* renamed from: X.90Y, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C90Y extends CallManagerClient {
    public final AnonymousClass912 A00;
    public final C0K4 A01 = C191228zL.A00(this, 30);
    public final TaskExecutor A02;

    public C90Y(AnonymousClass912 anonymousClass912) {
        this.A00 = anonymousClass912;
        this.A02 = anonymousClass912.A03;
    }

    @Override // com.facebook.rsys.callmanager.gen.CallManagerClient
    public AudioMixerHolder getAudioMixerHolder() {
        return null;
    }

    @Override // com.facebook.rsys.callmanager.gen.CallManagerClient
    public AudioModule getAudioModule() {
        return (AudioModule) this.A01.getValue();
    }

    @Override // com.facebook.rsys.callmanager.gen.CallManagerClient
    public AudioStateManagerProxy getAudioStateManagerProxy() {
        return null;
    }

    @Override // com.facebook.rsys.callmanager.gen.CallManagerClient
    public EnvironmentVariablesProxy getEnvironmentVariables() {
        return this.A00.A01;
    }

    @Override // com.facebook.rsys.callmanager.gen.CallManagerClient
    public TaskExecutor getTaskExecutor() {
        return this.A02;
    }
}
