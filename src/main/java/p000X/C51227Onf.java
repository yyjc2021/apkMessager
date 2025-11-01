package p000X;

import com.meta.wearable.comms.calling.hera.engine.base.Engine;
import com.meta.wearable.comms.calling.hera.engine.base.EngineEnhancer;
import com.meta.wearable.comms.calling.hera.engine.base.ModuleInterface;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCamera;

/* renamed from: X.Onf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51227Onf implements InterfaceC44568Kyo {
    public FeatureCamera A00;
    public final C0K4 A01 = AnonymousClass016.A00(C0RG.A0C, new HZH(this, 42));
    public final C51179Olz A02;

    public C51227Onf(C51179Olz c51179Olz) {
        this.A02 = c51179Olz;
    }

    @Override // p000X.InterfaceC44568Kyo
    public EngineEnhancer getNativeEnhancer() {
        return null;
    }

    @Override // p000X.InterfaceC44568Kyo
    public ModuleInterface getNativeModule() {
        FeatureCamera featureCamera = this.A00;
        if (featureCamera != null) {
            return featureCamera.getModule();
        }
        C24750yX.A0O("featureCamera");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44568Kyo
    public Object load(InterfaceC09350Kg interfaceC09350Kg) {
        C51179Olz c51179Olz = this.A02;
        Engine engineA00 = c51179Olz.A00;
        if (engineA00 == null) {
            engineA00 = c51179Olz.A00();
        }
        this.A00 = FeatureCamera.CppProxy.create(engineA00);
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC44568Kyo
    public void loadNativeLibraries() {
        C20050pB.loadLibrary("callenginecamera");
    }
}
