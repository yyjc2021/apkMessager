package com.facebook.traffic.ttrc;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.traffic.monitor.api.ITrafficTransportMonitor;
import com.facebook.traffic.ttrc.C0265MC;
import java.util.UUID;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C271818c;
import p000X.C45U;
import p000X.InterfaceC164907mx;
import p000X.InterfaceC90164Io;
import p000X.InterfaceC90234Iy;

/* loaded from: classes4.dex */
public class TrafficTtrcEventListener implements InterfaceC164907mx {
    public final C0M4 mConfigParser = new C271818c(49377);
    public final C0M4 mTrafficTransportMonitor = new C271818c(147525);

    /* renamed from: _UL__ULSEP_com_facebook_traffic_ttrc_TrafficTtrcEventListener_ULSEP_FACTORY_METHOD */
    public static final TrafficTtrcEventListener m360x4c9589ce(int i, C45U c45u, Object obj) {
        return new TrafficTtrcEventListener();
    }

    public String getMarkerUuid(int i, int i2) {
        UUID markerInstanceUuid = ((ITrafficTransportMonitor) this.mTrafficTransportMonitor.get()).getMarkerInstanceUuid(i, i2);
        return markerInstanceUuid == null ? "" : AbstractC93744aC.A0u("uid=", markerInstanceUuid);
    }

    public void onMarkerDropped(int i, int i2) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerEnd(int i, int i2, long j, long j2, short s) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerPoint(int i, int i2, String str, String str2, long j) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerStart(int i, int i2, long j) {
        ((ITrafficTransportMonitor) this.mTrafficTransportMonitor.get()).registerQplMarkerInstance(i, i2);
    }

    public boolean shouldAttachListener(int i) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (interfaceC90164IoA08.Ac6(C0265MC.android_traffic_qoe.enable_traffic_ttrc_event_listener)) {
            return ((TrafficTtrcMobileConfigParser) this.mConfigParser.get()).parseMarkerIds(interfaceC90164IoA08.BGF(C0265MC.android_traffic_qoe.qpl_marker_ids_to_attach_traffic_ttrc_event_listener)).contains(Integer.valueOf(i));
        }
        return false;
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, double d) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, int i3) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, long j) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, String str2) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, boolean z) {
    }

    public void onMarkerAnnotate(int i, int i2, String str, double[] dArr) {
    }

    public void onMarkerAnnotate(int i, int i2, String str, int[] iArr) {
    }

    public void onMarkerAnnotate(int i, int i2, String str, long[] jArr) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, String[] strArr) {
    }

    public void onMarkerAnnotate(int i, int i2, String str, boolean[] zArr) {
    }
}
