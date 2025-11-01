package com.facebook.distribgw.client;

import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C69793Hi;

/* loaded from: classes2.dex */
public class ConnectivityManagerOptions {
    public final long bgPingIntervalMs;
    public final boolean disablePingWhileNoActiveStream;
    public final boolean disableTransportInitFromNetworkMonitor;
    public final boolean enableDeviceDataSettingsGetter;
    public final boolean enableNetworkMonitorV2;
    public final boolean enablePingInBackground;
    public int extendedFgIntervalSeconds;
    public final boolean ignoreOnNetworkDisconnectedSignalAndSendPing;
    public final boolean ignoreOnNetworkDisconnectedSignalForPing;
    public boolean initAppStateAsBackground;
    public final long initialUnreachableDelayBackOffMode;
    public final long initialUnreachableDelayFastMode;
    public final boolean markDisconnectedInBackground;
    public final DGWPersonalizationProperty pingIntervalInMs;
    public final DGWPersonalizationThreshold pingLatencyInMs;
    public final DGWPersonalizationProperty pingTimeoutInMs;
    public final int pingTrafficTracingSamplingRate;
    public final boolean sendPingOnAppForeground;
    public final boolean shouldSetNotStartedOnFg;
    public final boolean skipPingAfterIngressTraffic;
    public final boolean useExtendedFgInterval;
    public final boolean useExtendedFgIntervalNetworkChangeOnly;
    public final boolean useTigon;

    public static C69793Hi newBuilder() {
        return new C69793Hi();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{");
        sbA0k.append("enablePingInBackground:");
        sbA0k.append(this.enablePingInBackground);
        sbA0k.append(",bgPingIntervalMs:");
        sbA0k.append(this.bgPingIntervalMs);
        sbA0k.append(",pingIntervalInMs:");
        sbA0k.append(this.pingIntervalInMs);
        sbA0k.append(",pingTimeoutInMs:");
        sbA0k.append(this.pingTimeoutInMs);
        sbA0k.append(",pingLatencyInMs:");
        sbA0k.append(this.pingLatencyInMs);
        sbA0k.append(",skipPingAfterIngressTraffic:");
        sbA0k.append(this.skipPingAfterIngressTraffic);
        sbA0k.append(",disablePingWhileNoActiveStream:");
        sbA0k.append(this.disablePingWhileNoActiveStream);
        sbA0k.append(",sendPingOnAppForeground:");
        sbA0k.append(this.sendPingOnAppForeground);
        sbA0k.append(",pingTrafficTracingSamplingRate:");
        sbA0k.append(this.pingTrafficTracingSamplingRate);
        sbA0k.append(",initAppStateAsBackground:");
        sbA0k.append(this.initAppStateAsBackground);
        sbA0k.append(",ignoreOnNetworkDisconnectedSignalForPing:");
        sbA0k.append(this.ignoreOnNetworkDisconnectedSignalForPing);
        sbA0k.append(",initialUnreachableDelayFastMode:");
        sbA0k.append(this.initialUnreachableDelayBackOffMode);
        sbA0k.append(",ignoreOnNetworkDisconnectedSignalAndSendPing:");
        sbA0k.append(this.ignoreOnNetworkDisconnectedSignalAndSendPing);
        sbA0k.append(",markDisconnectedInBackground:");
        sbA0k.append(this.markDisconnectedInBackground);
        sbA0k.append(",shouldSetNotStartedOnFg:");
        sbA0k.append(this.shouldSetNotStartedOnFg);
        sbA0k.append(",enableNetworkMonitorV2:");
        sbA0k.append(this.enableNetworkMonitorV2);
        sbA0k.append(",extendedFgIntervalSeconds:");
        sbA0k.append(this.extendedFgIntervalSeconds);
        sbA0k.append(",useExtendedFgInterval:");
        sbA0k.append(this.useExtendedFgInterval);
        sbA0k.append(",disableTransportInitFromNetworkMonitor:");
        sbA0k.append(this.disableTransportInitFromNetworkMonitor);
        sbA0k.append(",useExtendedFgIntervalNetworkChangeOnly:");
        sbA0k.append(this.useExtendedFgIntervalNetworkChangeOnly);
        sbA0k.append(",useTigon:");
        sbA0k.append(this.useTigon);
        sbA0k.append(",enableDeviceDataSettingsGetter:");
        sbA0k.append(this.enableDeviceDataSettingsGetter);
        return C18O.A0n(sbA0k);
    }

    public ConnectivityManagerOptions(boolean z, long j, DGWPersonalizationProperty dGWPersonalizationProperty, DGWPersonalizationProperty dGWPersonalizationProperty2, DGWPersonalizationThreshold dGWPersonalizationThreshold, boolean z2, boolean z3, boolean z4, int i, boolean z5, boolean z6, long j2, long j3, boolean z7, boolean z8, boolean z9, boolean z10, int i2, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.enablePingInBackground = z;
        this.bgPingIntervalMs = j;
        this.pingIntervalInMs = dGWPersonalizationProperty;
        this.pingTimeoutInMs = dGWPersonalizationProperty2;
        this.pingLatencyInMs = dGWPersonalizationThreshold;
        this.skipPingAfterIngressTraffic = z2;
        this.disablePingWhileNoActiveStream = z3;
        this.sendPingOnAppForeground = z4;
        this.pingTrafficTracingSamplingRate = i;
        this.initAppStateAsBackground = z5;
        this.ignoreOnNetworkDisconnectedSignalForPing = z6;
        this.initialUnreachableDelayFastMode = j2;
        this.initialUnreachableDelayBackOffMode = j3;
        this.ignoreOnNetworkDisconnectedSignalAndSendPing = z7;
        this.markDisconnectedInBackground = z8;
        this.shouldSetNotStartedOnFg = z9;
        this.enableNetworkMonitorV2 = z10;
        this.extendedFgIntervalSeconds = i2;
        this.useExtendedFgInterval = z11;
        this.disableTransportInitFromNetworkMonitor = z12;
        this.useExtendedFgIntervalNetworkChangeOnly = z13;
        this.useTigon = z14;
        this.enableDeviceDataSettingsGetter = z15;
    }
}
