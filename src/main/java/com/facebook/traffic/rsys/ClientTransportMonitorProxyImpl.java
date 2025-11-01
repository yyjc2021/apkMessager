package com.facebook.traffic.rsys;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.rsys.clienttransportmonitor.gen.ClientTransportMonitorProxy;
import com.facebook.rsys.clienttransportmonitor.gen.RetinaStats;
import com.facebook.rsys.clienttransportmonitor.gen.SocketStateStats;
import com.facebook.traffic.ctm.api.ClientTransportMonitorHolder;
import com.facebook.traffic.ctm.api.IClientTransportMonitor;
import com.facebook.traffic.ctm.api.RsysCallStatus;
import com.facebook.traffic.ctm.api.RsysThrottlingOptions;
import com.facebook.traffic.rsys.C0263MC;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.C072509z;
import p000X.C0Js;
import p000X.C0K8;
import p000X.C0RG;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28471Ev;
import p000X.C40601pw;
import p000X.C78343kV;
import p000X.C8BY;
import p000X.C8Q6;
import p000X.C8Q7;
import p000X.C8Q9;
import p000X.C8QA;
import p000X.InterfaceC90164Io;
import p000X.InterfaceC90234Iy;

/* loaded from: classes5.dex */
public final class ClientTransportMonitorProxyImpl extends ClientTransportMonitorProxy {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(ClientTransportMonitorProxyImpl.class, "monoClock", "getMonoClock()Lcom/facebook/common/time/MonotonicClock;")};
    public static final Companion Companion = new Companion();
    public static final String TAG = "ClientTransportMonitorProxyImpl";
    public RsysThrottlingOptions lastRsysThrottlingOption;
    public Long startCallTs;
    public final C273418w monoClock$delegate = C273518x.A00(65750);
    public final RsysThrottlingOptions.Builder rsysThrottlingOptionsBuilder = new RsysThrottlingOptions.Builder();
    public final RsysCallStatus.Builder rsysCallStatusBuilder = new RsysCallStatus.Builder();

    /* loaded from: classes10.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[C0RG.A00(9).length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[6] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[5] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[8] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final C0Js getMonoClock() {
        return (C0Js) this.monoClock$delegate.A00.get();
    }

    private final void logThrottlingOptionOnUpdate(FbUserSession fbUserSession, RsysThrottlingOptions rsysThrottlingOptions, RsysThrottlingOptions rsysThrottlingOptions2) {
        if (rsysThrottlingOptions == null || !rsysThrottlingOptions.equals(rsysThrottlingOptions2)) {
            C78343kV.A03.A05(TAG, "throttling change - uplink: [%d], downlink: [%d]", Long.valueOf(rsysThrottlingOptions2.maxUplinkBitsPerSecond), Long.valueOf(rsysThrottlingOptions2.maxDownlinkBitsPerSecond));
        }
    }

    @Override // com.facebook.rsys.clienttransportmonitor.gen.ClientTransportMonitorProxy
    public long getCumulativeBytesReceived() {
        IClientTransportMonitor iClientTransportMonitor = ClientTransportMonitorHolder.ctm;
        if (iClientTransportMonitor == null) {
            return -1L;
        }
        return iClientTransportMonitor.getCumulativeConnectionStats().cumulativeBytesReceived;
    }

    @Override // com.facebook.rsys.clienttransportmonitor.gen.ClientTransportMonitorProxy
    public long getCumulativeBytesSent() {
        IClientTransportMonitor iClientTransportMonitor = ClientTransportMonitorHolder.ctm;
        if (iClientTransportMonitor == null) {
            return -1L;
        }
        return iClientTransportMonitor.getCumulativeConnectionStats().cumulativeBytesSent;
    }

    @Override // com.facebook.rsys.clienttransportmonitor.gen.ClientTransportMonitorProxy
    public SocketStateStats getSocketStateStats() {
        IClientTransportMonitor iClientTransportMonitor = ClientTransportMonitorHolder.ctm;
        if (iClientTransportMonitor == null) {
            return new SocketStateStats(-1L, -1L, -1L);
        }
        com.facebook.traffic.ctm.api.SocketStateStats socketStateStats = iClientTransportMonitor.getCumulativeConnectionStats().socketStateStats;
        C24750yX.A0C(socketStateStats);
        return new SocketStateStats(socketStateStats.open, socketStateStats.downlinkThrottlingEnabled, socketStateStats.uplinkThrottlingEnabled);
    }

    @Override // com.facebook.rsys.clienttransportmonitor.gen.ClientTransportMonitorProxy
    public void onCallCompleted(RetinaStats retinaStats) {
        C24750yX.A0G(retinaStats, 0);
        IClientTransportMonitor iClientTransportMonitor = ClientTransportMonitorHolder.ctm;
        if (iClientTransportMonitor != null) {
            iClientTransportMonitor.onRsysCallCompleted(new com.facebook.traffic.ctm.api.RetinaStats(retinaStats.configEngineEnabled, retinaStats.wasCallConnected, retinaStats.edgerayIps, retinaStats.relayIp, retinaStats.uuid));
        }
    }

    @Override // com.facebook.rsys.clienttransportmonitor.gen.ClientTransportMonitorProxy
    public void updateCallStatus(com.facebook.rsys.clienttransportmonitor.gen.RsysCallStatus rsysCallStatus, long j) {
        IClientTransportMonitor iClientTransportMonitor;
        RsysThrottlingOptions.Builder builder;
        C28471Ev c28471Ev;
        C24750yX.A0G(rsysCallStatus, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (!interfaceC90164IoA08.Ac6(C0263MC.rp_ctm_network_throttling.rate_limiter_enabled) || (iClientTransportMonitor = ClientTransportMonitorHolder.ctm) == null) {
            return;
        }
        RsysCallStatus.Builder builder2 = this.rsysCallStatusBuilder;
        builder2.heartbeatMs = j;
        long jAxK = -1;
        if (rsysCallStatus.state == 1) {
            this.startCallTs = null;
            builder2.state = RsysCallStatus.State.ENDED;
            RsysThrottlingOptions.Builder builder3 = this.rsysThrottlingOptionsBuilder;
            builder3.maxUplinkBitsPerSecond = -1L;
            builder3.maxDownlinkBitsPerSecond = -1L;
            RsysThrottlingOptions rsysThrottlingOptions = new RsysThrottlingOptions(builder3);
            iClientTransportMonitor.updateRsysCallStatus(new RsysCallStatus(builder2), rsysThrottlingOptions);
            logThrottlingOptionOnUpdate(fbUserSessionA06, this.lastRsysThrottlingOption, rsysThrottlingOptions);
            this.lastRsysThrottlingOption = null;
            return;
        }
        builder2.state = RsysCallStatus.State.ONGOING;
        if (this.startCallTs == null) {
            this.startCallTs = Long.valueOf(getMonoClock().now());
        }
        long jNow = getMonoClock().now();
        Long l = this.startCallTs;
        if (l == null) {
            C24750yX.A0F(l);
        }
        if (jNow - l.longValue() <= interfaceC90164IoA08.AxK(C0263MC.rp_ctm_network_throttling.initial_throttle_delay_ms)) {
            builder = this.rsysThrottlingOptionsBuilder;
            builder.maxUplinkBitsPerSecond = -1L;
        } else {
            C8Q6 c8q6 = (C8Q6) AbstractC29061Hl.A06(fbUserSessionA06, 68206);
            switch ((((C40601pw) c8q6.A04.A00.get()).A05() ? C0RG.A01 : (((C8Q7) c8q6.A03.A00.get()).A00 || ((C8Q9) c8q6.A02.A00.get()).A00) ? C0RG.A0C : ((C8QA) c8q6.A01.A00.get()).A08 ? C0RG.A0Y : !((C8BY) c8q6.A00.A00.get()).A0v() ? C0RG.A0j : C0RG.A00).intValue()) {
                case 0:
                    this.rsysThrottlingOptionsBuilder.maxUplinkBitsPerSecond = interfaceC90164IoA08.AxK(C0263MC.rp_ctm_network_throttling.not_in_pip_max_uplink_bps);
                    builder = this.rsysThrottlingOptionsBuilder;
                    c28471Ev = C0263MC.rp_ctm_network_throttling.not_in_pip_max_downlink_bps;
                    break;
                case 1:
                case 2:
                case 3:
                case 5:
                    this.rsysThrottlingOptionsBuilder.maxUplinkBitsPerSecond = interfaceC90164IoA08.AxK(C0263MC.rp_ctm_network_throttling.in_pip_max_uplink_bps);
                    builder = this.rsysThrottlingOptionsBuilder;
                    c28471Ev = C0263MC.rp_ctm_network_throttling.in_pip_max_downlink_bps;
                    break;
            }
            jAxK = interfaceC90164IoA08.AxK(c28471Ev);
        }
        builder.maxDownlinkBitsPerSecond = jAxK;
        RsysThrottlingOptions rsysThrottlingOptions2 = new RsysThrottlingOptions(this.rsysThrottlingOptionsBuilder);
        logThrottlingOptionOnUpdate(fbUserSessionA06, this.lastRsysThrottlingOption, rsysThrottlingOptions2);
        this.lastRsysThrottlingOption = rsysThrottlingOptions2;
        iClientTransportMonitor.updateRsysCallStatus(new RsysCallStatus(this.rsysCallStatusBuilder), rsysThrottlingOptions2);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }
}
