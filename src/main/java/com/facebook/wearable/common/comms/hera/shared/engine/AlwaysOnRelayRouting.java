package com.facebook.wearable.common.comms.hera.shared.engine;

import com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint;
import java.nio.ByteBuffer;
import p000X.C24750yX;
import p000X.InterfaceC56071RvL;
import p000X.InterfaceC56183RxX;

/* loaded from: classes10.dex */
public final class AlwaysOnRelayRouting implements IRemoteRtcEndpoint {
    public InterfaceC56071RvL onCoordinationCallback;
    public final InterfaceC56183RxX relay;
    public final IRemoteRtcEndpoint remoteRtcEndpoint;

    public AlwaysOnRelayRouting(IRemoteRtcEndpoint iRemoteRtcEndpoint, InterfaceC56183RxX interfaceC56183RxX) {
        C24750yX.A0G(iRemoteRtcEndpoint, 1);
        this.remoteRtcEndpoint = iRemoteRtcEndpoint;
        this.relay = interfaceC56183RxX;
        iRemoteRtcEndpoint.setOnCoordinationCallback(new InterfaceC56071RvL() { // from class: com.facebook.wearable.common.comms.hera.shared.engine.AlwaysOnRelayRouting.1
            @Override // p000X.InterfaceC56071RvL
            public final void onCoordination(int i, int i2, ByteBuffer byteBuffer) {
                C24750yX.A0G(byteBuffer, 2);
                InterfaceC56071RvL interfaceC56071RvL = AlwaysOnRelayRouting.this.onCoordinationCallback;
                if (interfaceC56071RvL != null) {
                    interfaceC56071RvL.onCoordination(i, i2, byteBuffer);
                }
            }
        });
        if (interfaceC56183RxX != null) {
            interfaceC56183RxX.setOnCoordinationCallback(new InterfaceC56071RvL() { // from class: com.facebook.wearable.common.comms.hera.shared.engine.AlwaysOnRelayRouting.2
                @Override // p000X.InterfaceC56071RvL
                public final void onCoordination(int i, int i2, ByteBuffer byteBuffer) {
                    C24750yX.A0G(byteBuffer, 2);
                    InterfaceC56071RvL interfaceC56071RvL = AlwaysOnRelayRouting.this.onCoordinationCallback;
                    if (interfaceC56071RvL != null) {
                        interfaceC56071RvL.onCoordination(i, i2, byteBuffer);
                    }
                }
            });
        }
    }

    public InterfaceC56071RvL getOnCoordinationCallback() {
        return this.onCoordinationCallback;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint
    public void sendCoordinationUpdate(int i, int i2, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 2);
        this.remoteRtcEndpoint.sendCoordinationUpdate(i, i2, byteBuffer);
        InterfaceC56183RxX interfaceC56183RxX = this.relay;
        if (interfaceC56183RxX != null) {
            interfaceC56183RxX.sendCoordinationUpdate(i, i2, byteBuffer);
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint
    public void setOnCoordinationCallback(InterfaceC56071RvL interfaceC56071RvL) {
        this.onCoordinationCallback = interfaceC56071RvL;
    }
}
