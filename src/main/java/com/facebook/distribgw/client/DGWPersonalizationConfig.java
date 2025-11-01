package com.facebook.distribgw.client;

import p000X.AnonymousClass001;
import p000X.C18O;

/* loaded from: classes2.dex */
public class DGWPersonalizationConfig {
    public static final DGWPersonalizationProperty DEFAULT_CONFIG = new DGWPersonalizationProperty(0, 0, 0, 0);
    public final boolean personalizationEnabled;
    public final DGWPersonalizationProperty publishTimeoutInSeconds;
    public final boolean resetPersonalizationClassOnTimeout;
    public DGWPersonalizationProperty sgConnectTimeoutInSeconds;
    public DGWPersonalizationProperty sgPingTimeoutInSeconds;
    public final DGWPersonalizationThreshold streamEstablishmentLatencyInMs;
    public final DGWPersonalizationProperty streamEstablishmentTimeoutInSeconds;
    public boolean trackSgDataLatency;
    public DGWPersonalizationProperty tunnelConnectAckTimeoutInSeconds;
    public DGWPersonalizationProperty tunnelConnectTimeoutInSeconds;

    public DGWPersonalizationConfig(DGWPersonalizationThreshold dGWPersonalizationThreshold, DGWPersonalizationProperty dGWPersonalizationProperty, DGWPersonalizationProperty dGWPersonalizationProperty2, boolean z, boolean z2) {
        this.streamEstablishmentLatencyInMs = dGWPersonalizationThreshold;
        this.streamEstablishmentTimeoutInSeconds = dGWPersonalizationProperty;
        this.publishTimeoutInSeconds = dGWPersonalizationProperty2;
        this.personalizationEnabled = z;
        this.resetPersonalizationClassOnTimeout = z2;
        DGWPersonalizationProperty dGWPersonalizationProperty3 = DEFAULT_CONFIG;
        this.sgConnectTimeoutInSeconds = dGWPersonalizationProperty3;
        this.sgPingTimeoutInSeconds = dGWPersonalizationProperty3;
        this.tunnelConnectTimeoutInSeconds = dGWPersonalizationProperty3;
        this.tunnelConnectAckTimeoutInSeconds = dGWPersonalizationProperty3;
        this.trackSgDataLatency = false;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{enabled:");
        sbA0k.append(this.personalizationEnabled);
        sbA0k.append(",streamEstablishmentLatencyInMs:");
        sbA0k.append(this.streamEstablishmentLatencyInMs);
        sbA0k.append(",streamEstablishmentTimeoutInSeconds:");
        sbA0k.append(this.streamEstablishmentTimeoutInSeconds);
        sbA0k.append(",publishTimeoutInSeconds:");
        sbA0k.append(this.publishTimeoutInSeconds);
        sbA0k.append(",resetPersonalizationClassOnTimeout:");
        sbA0k.append(this.resetPersonalizationClassOnTimeout);
        sbA0k.append(",sgConnectTimeoutInSeconds:");
        sbA0k.append(this.sgConnectTimeoutInSeconds);
        sbA0k.append(",sgPingTimeoutInSeconds:");
        sbA0k.append(this.sgPingTimeoutInSeconds);
        sbA0k.append(",tunnelConnectTimeoutInSeconds:");
        sbA0k.append(this.tunnelConnectTimeoutInSeconds);
        sbA0k.append(",tunnelConnectAckTimeoutInSeconds:");
        sbA0k.append(this.tunnelConnectAckTimeoutInSeconds);
        sbA0k.append(",trackSgDataLatency:");
        sbA0k.append(this.trackSgDataLatency);
        return C18O.A0n(sbA0k);
    }
}
