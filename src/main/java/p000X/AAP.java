package p000X;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rsys.transport.gen.SignalingProtocolParams;
import com.facebook.rsys.transport.gen.UllcParams;

/* loaded from: classes5.dex */
public final class AAP implements InterfaceC881448s {

    /* renamed from: $t */
    public final int f754$t;

    public AAP(int i) {
        this.f754$t = i;
    }

    @Override // p000X.InterfaceC881448s
    public /* bridge */ /* synthetic */ Object AIL(McfReference mcfReference) {
        switch (this.f754$t) {
            case 0:
                AbstractC118495hp.A00();
                return SignalingMessage.createFromMcfType(mcfReference);
            case 1:
                AbstractC118495hp.A00();
                return SignalingProtocolParams.createFromMcfType(mcfReference);
            case 2:
                AbstractC118495hp.A00();
                return UllcParams.createFromMcfType(mcfReference);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public Class B0o() {
        switch (this.f754$t) {
            case 0:
                return SignalingMessage.class;
            case 1:
                return SignalingProtocolParams.class;
            case 2:
                return UllcParams.class;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public long BLZ() {
        switch (this.f754$t) {
            case 0:
                AbstractC118495hp.A00();
                long j = SignalingMessage.sMcfTypeId;
                if (j != 0) {
                    return j;
                }
                long jNativeGetMcfTypeId = SignalingMessage.nativeGetMcfTypeId();
                SignalingMessage.sMcfTypeId = jNativeGetMcfTypeId;
                return jNativeGetMcfTypeId;
            case 1:
                AbstractC118495hp.A00();
                long j2 = SignalingProtocolParams.sMcfTypeId;
                if (j2 != 0) {
                    return j2;
                }
                long jNativeGetMcfTypeId2 = SignalingProtocolParams.nativeGetMcfTypeId();
                SignalingProtocolParams.sMcfTypeId = jNativeGetMcfTypeId2;
                return jNativeGetMcfTypeId2;
            case 2:
                AbstractC118495hp.A00();
                long j3 = UllcParams.sMcfTypeId;
                if (j3 != 0) {
                    return j3;
                }
                long jNativeGetMcfTypeId3 = UllcParams.nativeGetMcfTypeId();
                UllcParams.sMcfTypeId = jNativeGetMcfTypeId3;
                return jNativeGetMcfTypeId3;
            default:
                return 0L;
        }
    }
}
