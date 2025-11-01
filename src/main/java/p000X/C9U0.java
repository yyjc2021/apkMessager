package p000X;

import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.audio.gen.AudioDeviceModule;
import com.facebook.rsys.audio.gen.AudioInputRoute;
import com.facebook.rsys.audio.gen.AudioOutputRoute;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* renamed from: X.9U0 */
/* loaded from: classes5.dex */
public final class C9U0 extends C9U2 {
    public AudioApi A00;
    public AudioDeviceApi A01;
    public C201509hJ A02;
    public InterfaceC22218Ahv A03;
    public C210439zu A04;
    public Object A05;
    public String A06;
    public Collection A07;
    public Executor A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public AudioDeviceModule A0H;
    public volatile AudioOutputRoute A0I;

    public final void A00(boolean z) {
        synchronized (this.A05) {
            AudioDeviceModule audioDeviceModule = this.A0H;
            if (audioDeviceModule != null) {
                if (z) {
                    audioDeviceModule.startRecording();
                } else {
                    audioDeviceModule.stopRecording();
                }
            }
        }
    }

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
        C24750yX.A0G(audioDeviceModule, 0);
        synchronized (this.A05) {
            this.A0H = audioDeviceModule;
        }
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setAudioInputRoute(AudioInputRoute audioInputRoute) {
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setAudioOn(boolean z, boolean z2) {
        RunnableC21583ASh runnableC21583ASh = new RunnableC21583ASh(this, z);
        Executor executor = this.A08;
        if (executor == null) {
            runnableC21583ASh.run();
        } else {
            executor.execute(runnableC21583ASh);
        }
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setAudioOutputRoute(AudioOutputRoute audioOutputRoute, boolean z) {
        C24750yX.A0G(audioOutputRoute, 0);
        AUB aub = new AUB(audioOutputRoute, this, z);
        Executor executor = this.A08;
        if (executor == null) {
            aub.run();
        } else {
            executor.execute(aub);
        }
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setDeviceApi(AudioDeviceApi audioDeviceApi) {
        C24750yX.A0G(audioDeviceApi, 0);
        this.A01 = audioDeviceApi;
        Collection collection = this.A07;
        C24750yX.A0B(collection);
        synchronized (collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            collection.clear();
        }
    }

    @Override // com.facebook.rsys.audio.gen.AudioProxy
    public void setIsCallActive(boolean z) {
        RunnableC21584ASi runnableC21584ASi = new RunnableC21584ASi(this, z);
        Executor executor = this.A08;
        if (executor == null) {
            runnableC21584ASi.run();
        } else {
            executor.execute(runnableC21584ASi);
        }
    }
}
