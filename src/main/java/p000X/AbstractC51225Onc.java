package p000X;

import com.meta.wearable.comms.calling.hera.engine.base.EngineEnhancer;
import com.meta.wearable.comms.calling.hera.engine.base.EngineErrno;
import com.meta.wearable.comms.calling.hera.engine.base.ModuleInterface;
import com.meta.wearable.comms.calling.hera.engine.consensus.DataListener;
import com.meta.wearable.comms.calling.hera.engine.consensus.EngineEnhancerPrimary;

/* renamed from: X.Onc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51225Onc implements InterfaceC44568Kyo {
    public EngineEnhancerPrimary primary;

    public final void forcePush() {
        EngineEnhancerPrimary engineEnhancerPrimary = this.primary;
        if (engineEnhancerPrimary == null) {
            C24750yX.A0O("primary");
            throw C0RU.createAndThrow();
        }
        engineEnhancerPrimary.forcePush();
    }

    @Override // p000X.InterfaceC44568Kyo
    public EngineEnhancer getNativeEnhancer() {
        EngineEnhancerPrimary engineEnhancerPrimary = this.primary;
        if (engineEnhancerPrimary != null) {
            return engineEnhancerPrimary.getEnhancer();
        }
        C24750yX.A0O("primary");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44568Kyo
    public ModuleInterface getNativeModule() {
        return null;
    }

    @Override // p000X.InterfaceC44568Kyo
    public Object load(InterfaceC09350Kg interfaceC09350Kg) {
        this.primary = EngineEnhancerPrimary.CppProxy.create();
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC44568Kyo
    public void loadNativeLibraries() {
        C20050pB.loadLibrary("fbjni");
        C20050pB.loadLibrary("callengineconsensus");
    }

    public EngineErrno provideAction(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        EngineEnhancerPrimary engineEnhancerPrimary = this.primary;
        if (engineEnhancerPrimary == null) {
            C24750yX.A0O("primary");
            throw C0RU.createAndThrow();
        }
        EngineErrno engineErrnoProvideAction = engineEnhancerPrimary.provideAction(bArr);
        C24750yX.A0C(engineErrnoProvideAction);
        return engineErrnoProvideAction;
    }

    public Object release(InterfaceC09350Kg interfaceC09350Kg) {
        return C0Es.A00;
    }

    public void setUpdateListener(DataListener dataListener) {
        EngineEnhancerPrimary engineEnhancerPrimary = this.primary;
        if (engineEnhancerPrimary == null) {
            C24750yX.A0O("primary");
            throw C0RU.createAndThrow();
        }
        engineEnhancerPrimary.setUpdateListener(dataListener);
    }
}
