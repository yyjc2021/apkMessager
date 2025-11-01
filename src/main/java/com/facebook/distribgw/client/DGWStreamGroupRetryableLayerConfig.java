package com.facebook.distribgw.client;

import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C3GI;

/* loaded from: classes2.dex */
public class DGWStreamGroupRetryableLayerConfig {
    public final int bgTeardownDelaySeconds;
    public final boolean bufferBgRequestsAfterTeardown;
    public final boolean closeConnectionOnNetworkInterfaceChange;
    public final DGWConnectSchedulerConfig connectSchedulerConfig;
    public final int connectTimeoutSeconds;
    public final boolean enableEarlyFailOnSuspended;
    public final int maxRetries;
    public final boolean stopPingsOnSuspended;
    public final boolean useStreamGroupsForConnectivity;

    public DGWStreamGroupRetryableLayerConfig(boolean z, int i, int i2, int i3, DGWConnectSchedulerConfig dGWConnectSchedulerConfig, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.useStreamGroupsForConnectivity = z;
        this.maxRetries = i;
        this.connectTimeoutSeconds = i2;
        this.bgTeardownDelaySeconds = i3;
        this.connectSchedulerConfig = dGWConnectSchedulerConfig;
        this.closeConnectionOnNetworkInterfaceChange = z2;
        this.enableEarlyFailOnSuspended = z3;
        this.bufferBgRequestsAfterTeardown = z4;
        this.stopPingsOnSuspended = z5;
    }

    public static C3GI newBuilder() {
        return new C3GI();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{useStreamGroupsForConnectivity: ");
        sbA0k.append(this.useStreamGroupsForConnectivity);
        sbA0k.append(", maxRetries: ");
        sbA0k.append(this.maxRetries);
        sbA0k.append(", connectTimeoutSeconds: ");
        sbA0k.append(this.connectTimeoutSeconds);
        sbA0k.append(", bgTeardownDelaySeconds: ");
        sbA0k.append(this.bgTeardownDelaySeconds);
        sbA0k.append(", connectSchedulerConfig: ");
        AnonymousClass001.A1H(sbA0k, this.connectSchedulerConfig);
        sbA0k.append(", closeConnectionOnNetworkInterfaceChange: ");
        sbA0k.append(this.closeConnectionOnNetworkInterfaceChange);
        sbA0k.append(", enableEarlyFailOnSuspended: ");
        sbA0k.append(this.enableEarlyFailOnSuspended);
        sbA0k.append(", bufferBgRequestsAfterTeardown: ");
        sbA0k.append(this.bufferBgRequestsAfterTeardown);
        sbA0k.append(", stopPingsOnSuspended: ");
        sbA0k.append(this.stopPingsOnSuspended);
        return C18O.A0n(sbA0k);
    }
}
