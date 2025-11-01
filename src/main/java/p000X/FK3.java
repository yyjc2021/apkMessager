package p000X;

import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioProxy;

/* loaded from: classes7.dex */
public final class FK3 extends FeatureAudioProxy {
    public final /* synthetic */ RsysBridge A00;

    public FK3(RsysBridge rsysBridge) {
        this.A00 = rsysBridge;
    }

    @Override // com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioProxy
    public void setMicOn2(String str, boolean z) {
        RsysBridge rsysBridge = this.A00;
        C273418w.A0E(rsysBridge.A07).execute(new HDE(rsysBridge, z));
    }
}
