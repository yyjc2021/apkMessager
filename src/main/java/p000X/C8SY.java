package p000X;

import com.facebook.rsys.audio.gen.AudioPipelineContext;
import com.facebook.rsys.audiomodule.gen.AudioModule;
import com.facebook.rsys.environmentvariables.gen.EnvironmentVariablesProxy;
import com.facebook.rsys.overlayconfigmanager.OverlayConfigManagerHolder;

/* renamed from: X.8SY */
/* loaded from: classes5.dex */
public final class C8SY {
    public static final AudioModule A00(EnvironmentVariablesProxy environmentVariablesProxy, OverlayConfigManagerHolder overlayConfigManagerHolder) {
        C24750yX.A0G(environmentVariablesProxy, 1);
        C24750yX.A0G(overlayConfigManagerHolder, 2);
        AudioModule audioModuleCreateImp = AudioModule.CProxy.createImp(new AudioPipelineContext(null, null, null, null, environmentVariablesProxy.copyValue(13), environmentVariablesProxy.copyValue(9), environmentVariablesProxy.copyValue(10)), overlayConfigManagerHolder);
        C24750yX.A0C(audioModuleCreateImp);
        return audioModuleCreateImp;
    }
}
