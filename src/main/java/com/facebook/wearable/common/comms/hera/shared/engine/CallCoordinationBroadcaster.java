package com.facebook.wearable.common.comms.hera.shared.engine;

import com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165607oQ;
import p000X.BTR;
import p000X.C18P;
import p000X.C24750yX;
import p000X.InterfaceC55741Rnh;
import p000X.InterfaceC55742Rni;
import p000X.InterfaceC56071RvL;

/* loaded from: classes10.dex */
public final class CallCoordinationBroadcaster implements IRemoteRtcEndpoint {
    public final Set connectedRemoteIds;
    public InterfaceC56071RvL onCoordinationCallback;
    public final InterfaceC55742Rni remoteManagementEndpoint;
    public final IRemoteRtcEndpoint remoteRtcEndpoint;

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.CallCoordinationBroadcaster$1 */
    public final class C03011 implements InterfaceC56071RvL {
        public C03011() {
        }

        @Override // p000X.InterfaceC56071RvL
        public final void onCoordination(int i, int i2, ByteBuffer byteBuffer) {
            C24750yX.A0G(byteBuffer, 2);
            InterfaceC56071RvL interfaceC56071RvL = CallCoordinationBroadcaster.this.onCoordinationCallback;
            if (interfaceC56071RvL != null) {
                interfaceC56071RvL.onCoordination(0, i2, byteBuffer);
            }
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.CallCoordinationBroadcaster$2 */
    public final class C03022 implements InterfaceC55741Rnh {
        public C03022() {
        }

        @Override // p000X.InterfaceC55741Rnh
        public final void onRemoteAvailability(int i, boolean z, BTR btr) {
            CallCoordinationBroadcaster.this.onRemoteAvailability(i, z);
        }
    }

    public CallCoordinationBroadcaster(IRemoteRtcEndpoint iRemoteRtcEndpoint, InterfaceC55742Rni interfaceC55742Rni) {
        C18P.A1I(iRemoteRtcEndpoint, interfaceC55742Rni);
        this.remoteRtcEndpoint = iRemoteRtcEndpoint;
        this.remoteManagementEndpoint = interfaceC55742Rni;
        this.connectedRemoteIds = AbstractC165607oQ.A1B();
        iRemoteRtcEndpoint.setOnCoordinationCallback(new InterfaceC56071RvL() { // from class: com.facebook.wearable.common.comms.hera.shared.engine.CallCoordinationBroadcaster.1
            public C03011() {
            }

            @Override // p000X.InterfaceC56071RvL
            public final void onCoordination(int i, int i2, ByteBuffer byteBuffer) {
                C24750yX.A0G(byteBuffer, 2);
                InterfaceC56071RvL interfaceC56071RvL = CallCoordinationBroadcaster.this.onCoordinationCallback;
                if (interfaceC56071RvL != null) {
                    interfaceC56071RvL.onCoordination(0, i2, byteBuffer);
                }
            }
        });
        interfaceC55742Rni.setOnRemoteAvailability(new InterfaceC55741Rnh() { // from class: com.facebook.wearable.common.comms.hera.shared.engine.CallCoordinationBroadcaster.2
            public C03022() {
            }

            @Override // p000X.InterfaceC55741Rnh
            public final void onRemoteAvailability(int i, boolean z, BTR btr) {
                CallCoordinationBroadcaster.this.onRemoteAvailability(i, z);
            }
        });
    }

    public final void onRemoteAvailability(int i, boolean z) {
        synchronized (this.connectedRemoteIds) {
            if (z) {
                this.connectedRemoteIds.add(Integer.valueOf(i));
            } else {
                this.connectedRemoteIds.remove(Integer.valueOf(i));
            }
        }
    }

    public InterfaceC56071RvL getOnCoordinationCallback() {
        return this.onCoordinationCallback;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint
    public void sendCoordinationUpdate(int i, int i2, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 2);
        synchronized (this.connectedRemoteIds) {
            Iterator it = this.connectedRemoteIds.iterator();
            while (it.hasNext()) {
                this.remoteRtcEndpoint.sendCoordinationUpdate(C18P.A08(it), i2, byteBuffer);
            }
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint
    public void setOnCoordinationCallback(InterfaceC56071RvL interfaceC56071RvL) {
        this.onCoordinationCallback = interfaceC56071RvL;
    }
}
