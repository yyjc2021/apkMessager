package p000X;

import com.facebook.distribgw.rtc.holder.gen.DgwAuth;
import com.facebook.distribgw.rtc.holder.gen.DgwConfig;
import com.facebook.distribgw.rtc.holder.gen.DgwLoggerConfig;
import com.facebook.distribgw.rtc.holder.gen.DgwServiceHolder;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.webrtc.lite.SignalMessageProcessingInfo;
import com.facebook.webrtc.lite.SignalingHandler;

/* renamed from: X.LAt */
/* loaded from: classes9.dex */
public final class C44895LAt implements InterfaceC881448s {

    /* renamed from: $t */
    public final int f2682$t;

    public C44895LAt(int i) {
        this.f2682$t = i;
    }

    @Override // p000X.InterfaceC881448s
    public /* bridge */ /* synthetic */ Object AIL(McfReference mcfReference) {
        switch (this.f2682$t) {
            case 0:
                AbstractC47494Mj3.A00();
                return DgwAuth.createFromMcfType(mcfReference);
            case 1:
                AbstractC47494Mj3.A00();
                return DgwConfig.createFromMcfType(mcfReference);
            case 2:
                AbstractC47494Mj3.A00();
                return DgwLoggerConfig.createFromMcfType(mcfReference);
            case 3:
                return DgwServiceHolder.CProxy.createFromMcfType(mcfReference);
            case 4:
                return SignalMessageProcessingInfo.createFromMcfType(mcfReference);
            case 5:
                return SignalingHandler.CProxy.createFromMcfType(mcfReference);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public Class B0o() {
        switch (this.f2682$t) {
            case 0:
                return DgwAuth.class;
            case 1:
                return DgwConfig.class;
            case 2:
                return DgwLoggerConfig.class;
            case 3:
                return DgwServiceHolder.class;
            case 4:
                return SignalMessageProcessingInfo.class;
            case 5:
                return SignalingHandler.class;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public long BLZ() {
        switch (this.f2682$t) {
            case 0:
                AbstractC47494Mj3.A00();
                long j = DgwAuth.sMcfTypeId;
                if (j != 0) {
                    return j;
                }
                long jNativeGetMcfTypeId = DgwAuth.nativeGetMcfTypeId();
                DgwAuth.sMcfTypeId = jNativeGetMcfTypeId;
                return jNativeGetMcfTypeId;
            case 1:
                AbstractC47494Mj3.A00();
                long j2 = DgwConfig.sMcfTypeId;
                if (j2 != 0) {
                    return j2;
                }
                long jNativeGetMcfTypeId2 = DgwConfig.nativeGetMcfTypeId();
                DgwConfig.sMcfTypeId = jNativeGetMcfTypeId2;
                return jNativeGetMcfTypeId2;
            case 2:
                AbstractC47494Mj3.A00();
                long j3 = DgwLoggerConfig.sMcfTypeId;
                if (j3 != 0) {
                    return j3;
                }
                long jNativeGetMcfTypeId3 = DgwLoggerConfig.nativeGetMcfTypeId();
                DgwLoggerConfig.sMcfTypeId = jNativeGetMcfTypeId3;
                return jNativeGetMcfTypeId3;
            case 3:
                long j4 = DgwServiceHolder.CProxy.sMcfTypeId;
                if (j4 != 0) {
                    return j4;
                }
                long jNativeGetMcfTypeId4 = DgwServiceHolder.CProxy.nativeGetMcfTypeId();
                DgwServiceHolder.CProxy.sMcfTypeId = jNativeGetMcfTypeId4;
                return jNativeGetMcfTypeId4;
            case 4:
                long j5 = SignalMessageProcessingInfo.sMcfTypeId;
                if (j5 != 0) {
                    return j5;
                }
                long jNativeGetMcfTypeId5 = SignalMessageProcessingInfo.nativeGetMcfTypeId();
                SignalMessageProcessingInfo.sMcfTypeId = jNativeGetMcfTypeId5;
                return jNativeGetMcfTypeId5;
            case 5:
                long j6 = SignalingHandler.CProxy.sMcfTypeId;
                if (j6 != 0) {
                    return j6;
                }
                long jNativeGetMcfTypeId6 = SignalingHandler.CProxy.nativeGetMcfTypeId();
                SignalingHandler.CProxy.sMcfTypeId = jNativeGetMcfTypeId6;
                return jNativeGetMcfTypeId6;
            default:
                return 0L;
        }
    }
}
