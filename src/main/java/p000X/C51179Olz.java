package p000X;

import com.meta.wearable.comms.calling.hera.engine.base.Any;
import com.meta.wearable.comms.calling.hera.engine.base.Engine;
import com.meta.wearable.comms.calling.hera.engine.base.EngineEnhancer;
import com.meta.wearable.comms.calling.hera.engine.base.EngineFactory;
import com.meta.wearable.comms.calling.hera.engine.base.EngineState;
import com.meta.wearable.comms.calling.hera.engine.base.ModuleInterface;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Olz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51179Olz implements InterfaceC55927Rsd, InterfaceC44568Kyo, InterfaceC55850Rr1, InterfaceC55782RpU {
    public Engine A00;
    public final InterfaceC12090Wz A01;
    public final C0WF A02;
    public final C0WF A03;
    public final InterfaceC44808L6n A04;

    public C51179Olz(EngineState engineState, C4D0 c4d0, InterfaceC44808L6n interfaceC44808L6n) {
        boolean zA1Z = AbstractC22357AkI.A1Z(engineState);
        this.A04 = interfaceC44808L6n;
        InterfaceC17500kW interfaceC17500kWA00 = C0B4.A00(C0RG.A00, C0G6.A00(new C36551HYe(null, this)), Integer.MAX_VALUE);
        C0KO c0ko = C07320Ag.A00;
        C07380Ap c07380ApA01 = AbstractC07350Aj.A01(c4d0, interfaceC17500kWA00, c0ko, zA1Z ? 1 : 0);
        this.A01 = c07380ApA01;
        C07290Ad c07290AdA02 = AbstractC07350Aj.A02(null, c4d0, c07380ApA01, c0ko);
        this.A03 = c07290AdA02;
        this.A02 = AbstractC07350Aj.A02(engineState, c4d0, new C18A((InterfaceC17500kW) c07290AdA02, 4), c0ko);
    }

    public Engine A00() {
        Engine engine = this.A00;
        if (engine != null) {
            return engine;
        }
        C24750yX.A0O("nativeEngine");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55850Rr1
    public Object DLK(InterfaceC09350Kg interfaceC09350Kg) {
        return this.A04.DLK(interfaceC09350Kg);
    }

    @Override // p000X.InterfaceC55850Rr1
    public Object DLL(Function0 function0) {
        return this.A04.DLL(function0);
    }

    @Override // p000X.InterfaceC55782RpU
    public void dispatchBlocking(Any any) {
        C24750yX.A0G(any, 0);
        DLL(new HZE(20, this, any));
    }

    @Override // p000X.InterfaceC44568Kyo
    public EngineEnhancer getNativeEnhancer() {
        return null;
    }

    @Override // p000X.InterfaceC44568Kyo
    public ModuleInterface getNativeModule() {
        return null;
    }

    @Override // p000X.InterfaceC55927Rsd
    public EngineState getState() {
        Object objDLL = this.A04.DLL(new HZH(this, 38));
        C24750yX.A0C(objDLL);
        return (EngineState) objDLL;
    }

    @Override // p000X.InterfaceC55927Rsd
    public C0WF getStateFlow() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55927Rsd
    public C0WF getStateFlowOpt() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55927Rsd
    public InterfaceC12090Wz getStateFlowOptNonConflated() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44568Kyo
    public Object load(InterfaceC09350Kg interfaceC09350Kg) {
        Engine engineCreate = EngineFactory.CppProxy.create();
        C24750yX.A0G(engineCreate, 0);
        this.A00 = engineCreate;
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC44568Kyo
    public void loadNativeLibraries() {
        C20050pB.loadLibrary("callenginebase");
    }

    public C51179Olz() {
        this(EngineState.DEFAULT_INSTANCE, AbstractC42831uN.A02(AbstractC42501to.A00), new HZ8());
    }
}
