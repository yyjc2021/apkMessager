package p000X;

import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.rsys.codecavatarstatesync.gen.CodecavatarstatesyncApi;
import com.facebook.rsys.state.gen.State;
import com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatarProxy;

/* loaded from: classes10.dex */
public final class PbH extends FeatureCodecAvatarProxy {
    public final /* synthetic */ RsysBridge A00;

    public PbH(RsysBridge rsysBridge) {
        this.A00 = rsysBridge;
    }

    @Override // com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatarProxy
    public void setCodecAvatarOn(String str, boolean z) {
        String str2;
        C24750yX.A0G(str, 0);
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) C273418w.A0D(this.A00.A09)).A01();
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        State state = (State) abstractC186988qxA01.A05(interfaceC881448s);
        if (str.equals(state != null ? state.localCallId : null)) {
            InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(str);
            if (interfaceC186928qq != null) {
                InterfaceC881448s interfaceC881448s2 = CodecavatarstatesyncApi.CONVERTER;
                C24750yX.A0D(interfaceC881448s2);
                CodecavatarstatesyncApi codecavatarstatesyncApi = (CodecavatarstatesyncApi) interfaceC186928qq.AZE(interfaceC881448s2);
                if (codecavatarstatesyncApi != null) {
                    codecavatarstatesyncApi.setCodecAvatarMode(z ? 1 : 0);
                    return;
                }
            }
            str2 = "codec avatar api is null when invoking setCodecAvatarOn";
        } else {
            str2 = "callId is different from current app model local call id when invoking setCodecAvatarOn";
        }
        C18960nH.A0E("RsysBridge", str2);
    }
}
