package p000X;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;

/* renamed from: X.2si */
/* loaded from: classes2.dex */
public final class C62742si implements InterfaceC881448s {

    /* renamed from: $t */
    public final int f194$t;

    public C62742si(int i) {
        this.f194$t = i;
    }

    @Override // p000X.InterfaceC881448s
    public /* bridge */ /* synthetic */ Object AIL(McfReference mcfReference) {
        switch (this.f194$t) {
            case 0:
                C8Pm.A00();
                return CallModel.createFromMcfType(mcfReference);
            case 1:
                if (!C8Pl.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsysstatejni");
                    C8Pl.A00 = true;
                }
                return State.createFromMcfType(mcfReference);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public Class B0o() {
        switch (this.f194$t) {
            case 0:
                return CallModel.class;
            case 1:
                return State.class;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public long BLZ() {
        switch (this.f194$t) {
            case 0:
                C8Pm.A00();
                long j = CallModel.sMcfTypeId;
                if (j != 0) {
                    return j;
                }
                long jNativeGetMcfTypeId = CallModel.nativeGetMcfTypeId();
                CallModel.sMcfTypeId = jNativeGetMcfTypeId;
                return jNativeGetMcfTypeId;
            case 1:
                if (!C8Pl.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsysstatejni");
                    C8Pl.A00 = true;
                }
                long j2 = State.sMcfTypeId;
                if (j2 != 0) {
                    return j2;
                }
                long jNativeGetMcfTypeId2 = State.nativeGetMcfTypeId();
                State.sMcfTypeId = jNativeGetMcfTypeId2;
                return jNativeGetMcfTypeId2;
            default:
                return 0L;
        }
    }
}
