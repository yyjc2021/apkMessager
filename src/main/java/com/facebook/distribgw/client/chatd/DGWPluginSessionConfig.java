package com.facebook.distribgw.client.chatd;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C32691aW;

/* loaded from: classes2.dex */
public final class DGWPluginSessionConfig {
    public static final C32691aW Companion = new C32691aW();
    public final long connectAckTimeoutS;
    public final long connectTimeoutS;
    public final long eagerStreamGroupConnectTimeoutS;
    public final boolean enableRegionHinting;
    public final boolean enableWaMetaForceDisconnectTransport;
    public final boolean httpTransactionHighUrgency;
    public final long maxRetries;
    public final boolean tunnelEnableSessionPath;
    public final boolean tunnelMCLLoggingEnabled;

    @NeverInline
    public DGWPluginSessionConfig(long j, boolean z, boolean z2, boolean z3, long j2, long j3, long j4, boolean z4, boolean z5) {
        this.eagerStreamGroupConnectTimeoutS = j;
        this.enableRegionHinting = z;
        this.tunnelMCLLoggingEnabled = z2;
        this.tunnelEnableSessionPath = z3;
        this.maxRetries = j2;
        this.connectTimeoutS = j3;
        this.connectAckTimeoutS = j4;
        this.httpTransactionHighUrgency = z4;
        this.enableWaMetaForceDisconnectTransport = z5;
    }

    public final long getConnectAckTimeoutS() {
        return this.connectAckTimeoutS;
    }

    public final long getConnectTimeoutS() {
        return this.connectTimeoutS;
    }

    public final long getEagerStreamGroupConnectTimeoutS() {
        return this.eagerStreamGroupConnectTimeoutS;
    }

    public final boolean getEnableRegionHinting() {
        return this.enableRegionHinting;
    }

    public final boolean getEnableWaMetaForceDisconnectTransport() {
        return this.enableWaMetaForceDisconnectTransport;
    }

    public final boolean getHttpTransactionHighUrgency() {
        return this.httpTransactionHighUrgency;
    }

    public final long getMaxRetries() {
        return this.maxRetries;
    }

    public final boolean getTunnelEnableSessionPath() {
        return this.tunnelEnableSessionPath;
    }

    public final boolean getTunnelMCLLoggingEnabled() {
        return this.tunnelMCLLoggingEnabled;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DGWPluginSessionConfig: eagerStreamGroupConnectTimeoutS:");
        sbA0k.append(this.eagerStreamGroupConnectTimeoutS);
        sbA0k.append(", enableRegionHinting:");
        sbA0k.append(this.enableRegionHinting);
        sbA0k.append(", tunnelMCLLoggingEnabled:");
        sbA0k.append(this.tunnelMCLLoggingEnabled);
        sbA0k.append(", httpTransactionHighUrgency:");
        sbA0k.append(this.httpTransactionHighUrgency);
        sbA0k.append(", tunnelEnableSessionPath:");
        sbA0k.append(this.tunnelEnableSessionPath);
        sbA0k.append(", maxRetries:");
        sbA0k.append(this.maxRetries);
        sbA0k.append(", connectTimeoutS:");
        sbA0k.append(this.connectTimeoutS);
        sbA0k.append(", connectAckTimeoutS:");
        sbA0k.append(this.connectAckTimeoutS);
        sbA0k.append(", enableWaMetaForceDisconnectTransport:");
        sbA0k.append(this.enableWaMetaForceDisconnectTransport);
        return AnonymousClass001.A0e(", ", sbA0k);
    }

    public /* synthetic */ DGWPluginSessionConfig(long j, boolean z, boolean z2, boolean z3, long j2, long j3, long j4, boolean z4, boolean z5, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, z, z2, z3, j2, j3, j4, z4, z5);
    }
}
