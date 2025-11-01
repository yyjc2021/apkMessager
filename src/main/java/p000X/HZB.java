package p000X;

import com.meta.wearable.comms.calling.hera.engine.base.EngineEnhancer;
import com.meta.wearable.comms.calling.hera.engine.base.EngineEnhancerRecorder;
import com.meta.wearable.comms.calling.hera.engine.base.ModuleInterface;

/* loaded from: classes8.dex */
public final class HZB implements InterfaceC44568Kyo {
    public EngineEnhancerRecorder A00;
    public final C51179Olz A01;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, new HZH(this, 40));

    public HZB(C51179Olz c51179Olz) {
        this.A01 = c51179Olz;
    }

    @Override // p000X.InterfaceC44568Kyo
    public EngineEnhancer getNativeEnhancer() {
        EngineEnhancerRecorder engineEnhancerRecorder = this.A00;
        if (engineEnhancerRecorder != null) {
            return engineEnhancerRecorder.getEnhancer();
        }
        C24750yX.A0O("recorder");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44568Kyo
    public ModuleInterface getNativeModule() {
        return null;
    }

    @Override // p000X.InterfaceC44568Kyo
    public Object load(InterfaceC09350Kg interfaceC09350Kg) {
        this.A00 = EngineEnhancerRecorder.CppProxy.create("CALL_SERVICE_MESSENGER", (short) 0);
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC44568Kyo
    public void loadNativeLibraries() {
    }
}
