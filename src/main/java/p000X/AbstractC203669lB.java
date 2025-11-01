package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy;
import com.facebook.rsys.appstate.gen.AppstateFeatureFactory;
import com.facebook.rsys.audiomodule.gen.AudioModule;
import com.facebook.rsys.audiomodule.gen.AudioModuleFeatureFactory;
import com.facebook.rsys.callinfo.gen.CallInfoFeatureFactory;
import com.facebook.rsys.callinfo.gen.CallInfoStore;
import com.facebook.rsys.connectfunnel.gen.ConnectFunnelFeatureFactory;
import com.facebook.rsys.metaaivoicestate.feature.gen.MetaAiVoiceStateFeatureFactory;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy;
import com.facebook.rsys.videoinput.feature.gen.VideoInputFeatureFactory;
import java.util.ArrayList;

/* renamed from: X.9lB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203669lB {
    public static final ArrayList A00(FbUserSession fbUserSession, AudioStateManagerProxy audioStateManagerProxy, AudioModule audioModule, CallInfoStore callInfoStore, MetaAiVoiceStateProxy metaAiVoiceStateProxy) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(1, audioModule, metaAiVoiceStateProxy, callInfoStore);
        AbstractC272018e.A05(68194);
        return AbstractC16250gj.A1D(AudioModuleFeatureFactory.CProxy.create(audioModule, audioStateManagerProxy, true), ConnectFunnelFeatureFactory.CProxy.create(new C8OO(fbUserSession, FbInjector.A00()), false), MetaAiVoiceStateFeatureFactory.CProxy.create(metaAiVoiceStateProxy, null, null, null), CallInfoFeatureFactory.CProxy.create(callInfoStore), AppstateFeatureFactory.CProxy.create(), VideoInputFeatureFactory.CProxy.create());
    }
}
