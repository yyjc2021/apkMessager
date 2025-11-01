package com.facebook.distribgw.client.mns;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C1Y2;
import p000X.C3DJ;

/* loaded from: classes2.dex */
public final class MNSDGWNetworkStackConfig {
    public static final C1Y2 Companion = new C1Y2();
    public final long closeConnectionThrottlingWindowMs;
    public final boolean closeWhenNoRequests;
    public final String dnsCacheDir;
    public final boolean enableHttpVersionCache;
    public final boolean enableQlog;
    public final boolean enableQuicEarlyData;
    public final boolean enableSeparateHTTPClientForTunnel;
    public final boolean forceHTTP2ForTunnel;
    public final boolean highPriorityEvLoopThread;
    public final long http2MaxRequestsPerConnection;
    public final long http2PingIntervalSec;
    public final long maxQlogLines;
    public final long mvfstKeepAliveTimeoutSeconds;
    public final boolean mvfstUseHandshakeTimeout;
    public final boolean mvfstUseUDPSocketConnect;
    public final boolean preferIPv6ForBothTCPAndQUIC;
    public final boolean quicEnabled;
    public final long quicHandshakeTimeoutSec;
    public final long quicIdleTimeoutSec;
    public final long quicKeepAliveTimeoutSec;
    public final String quicKnobs;
    public final boolean quicUseMvfstMobileLibrary;
    public final long tcpConnectTimeoutSec;
    public final long tcpDelayMs;
    public final boolean trustSandboxCertificates;
    public final boolean useTigon;
    public final String userAgent;

    public MNSDGWNetworkStackConfig(String str, boolean z, long j, long j2, long j3, long j4, long j5, String str2, boolean z2, long j6, long j7, boolean z3, boolean z4, String str3, boolean z5, boolean z6, boolean z7, long j8, boolean z8, boolean z9, boolean z10, long j9, boolean z11, boolean z12, long j10, boolean z13, boolean z14) {
        this.dnsCacheDir = str;
        this.quicEnabled = z;
        this.quicIdleTimeoutSec = j;
        this.quicKeepAliveTimeoutSec = j2;
        this.quicHandshakeTimeoutSec = j3;
        this.http2PingIntervalSec = j4;
        this.http2MaxRequestsPerConnection = j5;
        this.userAgent = str2;
        this.enableQuicEarlyData = z2;
        this.tcpDelayMs = j6;
        this.tcpConnectTimeoutSec = j7;
        this.highPriorityEvLoopThread = z3;
        this.enableHttpVersionCache = z4;
        this.quicKnobs = str3;
        this.trustSandboxCertificates = z5;
        this.quicUseMvfstMobileLibrary = z6;
        this.enableQlog = z7;
        this.maxQlogLines = j8;
        this.mvfstUseHandshakeTimeout = z8;
        this.preferIPv6ForBothTCPAndQUIC = z9;
        this.closeWhenNoRequests = z10;
        this.closeConnectionThrottlingWindowMs = j9;
        this.useTigon = z11;
        this.mvfstUseUDPSocketConnect = z12;
        this.mvfstKeepAliveTimeoutSeconds = j10;
        this.enableSeparateHTTPClientForTunnel = z13;
        this.forceHTTP2ForTunnel = z14;
    }

    public static final C3DJ newBuilder() {
        return new C3DJ();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MNSDGWNetworkStackConfig: dnsCacheDir:");
        sbA0k.append(this.dnsCacheDir);
        sbA0k.append(", quicEnabled:");
        sbA0k.append(this.quicEnabled);
        sbA0k.append(", quicIdleTimeoutSec:");
        sbA0k.append(this.quicIdleTimeoutSec);
        sbA0k.append(", quicKeepAliveTimeoutSec:");
        sbA0k.append(this.quicKeepAliveTimeoutSec);
        sbA0k.append(", quicHandshakeTimeoutSec:");
        sbA0k.append(this.quicHandshakeTimeoutSec);
        sbA0k.append(", http2PingIntervalSec:");
        sbA0k.append(this.http2PingIntervalSec);
        sbA0k.append(", http2MaxRequestsPerConnection:");
        sbA0k.append(this.http2MaxRequestsPerConnection);
        sbA0k.append(", userAgent:");
        sbA0k.append(this.userAgent);
        sbA0k.append(", enableQuicEarlyData:");
        sbA0k.append(this.enableQuicEarlyData);
        sbA0k.append(", tcpDelayMs:");
        sbA0k.append(this.tcpDelayMs);
        sbA0k.append(", tcpConnectTimeoutSec:");
        sbA0k.append(this.tcpConnectTimeoutSec);
        sbA0k.append(", highPriorityEvLoopThread:");
        sbA0k.append(this.highPriorityEvLoopThread);
        sbA0k.append(", enableHttpVersionCache:");
        sbA0k.append(this.enableHttpVersionCache);
        sbA0k.append(", quicKnobs:");
        sbA0k.append(this.quicKnobs);
        sbA0k.append(", trustSandboxCertificates:");
        sbA0k.append(this.trustSandboxCertificates);
        sbA0k.append(", quicUseMvfstMobileLibrary:");
        sbA0k.append(this.quicUseMvfstMobileLibrary);
        sbA0k.append(", enableQlog:");
        sbA0k.append(this.enableQlog);
        sbA0k.append(", maxQlogLines:");
        sbA0k.append(this.maxQlogLines);
        sbA0k.append(", mvfstUseHandshakeTimeout:");
        sbA0k.append(this.mvfstUseHandshakeTimeout);
        sbA0k.append(", preferIPv6ForBothTCPAndQUIC:");
        sbA0k.append(this.preferIPv6ForBothTCPAndQUIC);
        sbA0k.append(", closeWhenNoRequests:");
        sbA0k.append(this.closeWhenNoRequests);
        sbA0k.append(",  closeConnectionThrottlingWindowMs:");
        sbA0k.append(this.closeConnectionThrottlingWindowMs);
        sbA0k.append(", useTigon:");
        sbA0k.append(this.useTigon);
        sbA0k.append(", mvfstUseUDPSocketConnect:");
        sbA0k.append(this.mvfstUseUDPSocketConnect);
        sbA0k.append(", mvfstKeepAliveTimeoutSeconds:");
        sbA0k.append(this.mvfstKeepAliveTimeoutSeconds);
        sbA0k.append(", enableSeparateHTTPClientForTunnel:");
        sbA0k.append(this.enableSeparateHTTPClientForTunnel);
        sbA0k.append(", forceHTTP2ForTunnel:");
        sbA0k.append(this.forceHTTP2ForTunnel);
        return sbA0k.toString();
    }

    public /* synthetic */ MNSDGWNetworkStackConfig(String str, boolean z, long j, long j2, long j3, long j4, long j5, String str2, boolean z2, long j6, long j7, boolean z3, boolean z4, String str3, boolean z5, boolean z6, boolean z7, long j8, boolean z8, boolean z9, boolean z10, long j9, boolean z11, boolean z12, long j10, boolean z13, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, j, j2, j3, j4, j5, str2, z2, j6, j7, z3, z4, str3, z5, z6, z7, j8, z8, z9, z10, j9, z11, z12, j10, z13, z14);
    }
}
