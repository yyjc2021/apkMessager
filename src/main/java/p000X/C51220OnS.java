package p000X;

import com.meta.wearable.comms.calling.hera.engine.base.Engine;
import com.meta.wearable.comms.calling.hera.engine.base.EngineEnhancer;
import com.meta.wearable.comms.calling.hera.engine.base.ModuleInterface;
import com.meta.wearable.comms.calling.hera.engine.core.FeatureCore;

/* renamed from: X.OnS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51220OnS implements InterfaceC44568Kyo {
    public FeatureCore A00;
    public final C51179Olz A01;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, new HZH(this, 46));

    public C51220OnS(C51179Olz c51179Olz) {
        this.A01 = c51179Olz;
    }

    @Override // p000X.InterfaceC44568Kyo
    public EngineEnhancer getNativeEnhancer() {
        return null;
    }

    @Override // p000X.InterfaceC44568Kyo
    public ModuleInterface getNativeModule() {
        FeatureCore featureCore = this.A00;
        if (featureCore != null) {
            return featureCore.getModule();
        }
        C24750yX.A0O("featureCore");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44568Kyo
    public Object load(InterfaceC09350Kg interfaceC09350Kg) {
        C51179Olz c51179Olz = this.A01;
        Engine engineA00 = c51179Olz.A00;
        if (engineA00 == null) {
            engineA00 = c51179Olz.A00();
        }
        this.A00 = FeatureCore.CppProxy.create(engineA00);
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC44568Kyo
    public void loadNativeLibraries() {
        C20050pB.loadLibrary("callenginecore");
    }
}
