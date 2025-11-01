package com.facebook.wearable.common.comms.hera.shared.connectivity;

import com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;
import p000X.AbstractC50864Ofz;
import p000X.AnonymousClass001;
import p000X.BTR;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.InterfaceC55741Rnh;
import p000X.InterfaceC55742Rni;
import p000X.InterfaceC56071RvL;

/* loaded from: classes10.dex */
public final class RemoteRtcEndpointsMux implements IRemoteRtcEndpoint, InterfaceC55742Rni {
    public final List availableNodesForEndpoints;
    public final List endpoints;
    public InterfaceC56071RvL onCoordinationCallback;
    public InterfaceC55741Rnh onRemoteAvailability;

    public RemoteRtcEndpointsMux(List list) {
        C24750yX.A0G(list, 1);
        this.endpoints = list;
        int size = list.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        for (int i = 0; i < size; i++) {
            arrayListA0u.add(new LinkedHashSet());
        }
        this.availableNodesForEndpoints = arrayListA0u;
        Iterator it = this.endpoints.iterator();
        while (it.hasNext()) {
            ((IRemoteRtcEndpoint) it.next()).setOnCoordinationCallback(new InterfaceC56071RvL() { // from class: com.facebook.wearable.common.comms.hera.shared.connectivity.RemoteRtcEndpointsMux$1$1
                @Override // p000X.InterfaceC56071RvL
                public final void onCoordination(int i2, int i3, ByteBuffer byteBuffer) {
                    C24750yX.A0G(byteBuffer, 2);
                    InterfaceC56071RvL interfaceC56071RvL = this.this$0.onCoordinationCallback;
                    if (interfaceC56071RvL != null) {
                        interfaceC56071RvL.onCoordination(i2, i3, byteBuffer);
                    }
                }
            });
        }
    }

    private final boolean isRemoteNodeIdAvailable(int i) {
        Iterator it = this.availableNodesForEndpoints.iterator();
        while (it.hasNext()) {
            if (((Set) it.next()).contains(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    private final void onRemoteAvailability(int i, boolean z, BTR btr) {
        InterfaceC55741Rnh interfaceC55741Rnh = this.onRemoteAvailability;
        if (interfaceC55741Rnh != null) {
            interfaceC55741Rnh.onRemoteAvailability(i, z, btr);
        }
    }

    public InterfaceC56071RvL getOnCoordinationCallback() {
        return this.onCoordinationCallback;
    }

    public InterfaceC55741Rnh getOnRemoteAvailability() {
        return this.onRemoteAvailability;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint
    public void sendCoordinationUpdate(int i, int i2, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 2);
        List<Set> list = this.availableNodesForEndpoints;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Set set : list) {
                Integer numValueOf = Integer.valueOf(i);
                if (set.contains(numValueOf)) {
                    int i3 = 0;
                    for (Object obj : this.availableNodesForEndpoints) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        if (((Set) obj).contains(numValueOf)) {
                            ((IRemoteRtcEndpoint) this.endpoints.get(i3)).sendCoordinationUpdate(i, i2, byteBuffer);
                            return;
                        }
                        i3 = i4;
                    }
                    return;
                }
            }
        }
        C18960nH.A0E(RemoteRtcEndpointsMuxKt.TAG, AbstractC10760Rg.A0C(i, this.availableNodesForEndpoints.size(), "No available endpoints for remote node ", ". Number of available nodes: "));
    }

    public final void setEndpointAvailability(int i, int i2, boolean z, BTR btr) {
        boolean z2;
        StringBuilder sbA18 = AbstractC50864Ofz.A18(btr, 3);
        sbA18.append("Setting endpoint availability for idx: ");
        sbA18.append(i);
        sbA18.append(", remoteNodeId: ");
        sbA18.append(i2);
        C18960nH.A0F(RemoteRtcEndpointsMuxKt.TAG, AbstractC50864Ofz.A17(", and available: ", sbA18, z));
        boolean zIsRemoteNodeIdAvailable = isRemoteNodeIdAvailable(i2);
        Set set = (Set) this.availableNodesForEndpoints.get(i);
        Integer numValueOf = Integer.valueOf(i2);
        if (z) {
            set.add(numValueOf);
            if (zIsRemoteNodeIdAvailable) {
                return;
            } else {
                z2 = true;
            }
        } else {
            set.remove(numValueOf);
            if (zIsRemoteNodeIdAvailable == isRemoteNodeIdAvailable(i2)) {
                return;
            } else {
                z2 = false;
            }
        }
        onRemoteAvailability(i2, z2, btr);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint
    public void setOnCoordinationCallback(InterfaceC56071RvL interfaceC56071RvL) {
        this.onCoordinationCallback = interfaceC56071RvL;
    }

    @Override // p000X.InterfaceC55742Rni
    public void setOnRemoteAvailability(InterfaceC55741Rnh interfaceC55741Rnh) {
        this.onRemoteAvailability = interfaceC55741Rnh;
    }
}
