package com.facebook.distribgw.client;

import com.facebook.distribgw.client.ConnectivityManagerOptions;
import com.facebook.distribgw.client.DGWStreamGroupRetryableLayerConfig;
import com.facebook.tigon.tigonhuc.HucClient;
import p000X.AbstractC683539q;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C3H8;
import p000X.InterfaceC881048o;

/* loaded from: classes2.dex */
public class DGWClientConfig {
    public static final String FB_GATEWAY_DOMAIN = "gateway.facebook.com";
    public static final String WP_GATEWAY_DOMAIN = "gateway.workplace.com";
    public boolean allowRetriableWithConnectivityAwareLayer;
    public final String appId;
    public final String appVersion;
    public final boolean avoidCopyingBuffer;
    public final boolean closeConnectionWhenNoRequests;
    public final long closeMnsConnectionThrottlingMs;
    public final boolean closeNetworkConnectionOnTimeout;
    public boolean closeNetworkRequestOnTunnelStreamDestruct;
    public final ConnectivityManagerOptions connectivityManagerOptions;
    public final boolean debugCallbackCrashes2;
    public final String deviceId;
    public final String deviceOS;
    public final boolean disableCancellationForTigonRequests;
    public final boolean disableRetriableLayer;
    public final boolean eagerStreamGroupEnabled;
    public final boolean enableCallingSgErrorOnlyOnceInSgt;
    public final boolean enableEarlyData;
    public final boolean enableEligibilityHashHeader;
    public final boolean enableFetchRegionHintFromWww;
    public final boolean enableHTTP3;
    public final boolean enableHttpVersionCache;
    public final boolean enableLogoutOnAuthFailure;
    public final boolean enableQlog;
    public final boolean enableSeparateHTTPClientForTunnel;
    public final boolean enableStreamGroupLoadShedding;
    public final boolean enableTunnelRetriableLayer;
    public final DGWFallbackConfig fallbackConfig;
    public final String familyDeviceId;
    public final boolean forceHTTP2ForTunnel;
    public String gatewayDomain;
    public final long h2MaxRequestsPerConnection;
    public final long h2PingIntervalSeconds;
    public final boolean highPriorityEvLoopThread;
    public final boolean isWorkBuild;
    public final boolean keepStreamGroupAliveAfterLastStream;
    public final boolean matchMqttWakeup;
    public final long maxQlogLines;
    public boolean msysBufferRequestWhileNoConnectivity;
    public boolean msysNotifyStreamGroupOnPubAckTimeout;
    public int msysStreamGroupTransportSampleRate;
    public int msysStreamLifecycleSampleRate;
    public final long mvfstKeepAliveTimeoutSeconds;
    public final boolean mvfstUseHandshakeTimeout;
    public final boolean mvfstUseUDPSocketConnect;
    public final DGWPersonalizationConfig personalizationConfig;
    public final boolean preferIPv6ForBothTCPAndQUIC;
    public final long qlogSamplingRate;
    public final long quicIdleTimeoutSec;
    public final long quicKeepaliveTimeoutSec;
    public final String quicKnobs;
    public final boolean quicUseMvfstMobileLibrary;
    public final long regionHintCacheTtlHours;
    public final boolean removeAsyncExecutorFromTunnelNetworkCallbacks;
    public final String responseCompression;
    public final DGWStreamGroupRetryableLayerConfig retryableLayerConfig;
    public final boolean sendHeadersImmediately;
    public final long streamGroupPingPeriod;
    public final long streamGroupPingTimeout;
    public final long streamGroupStopBgPingDelay;
    public final int streamGroupTrafficTracingSamplingRate;
    public final long streamIdleTimeoutMs;
    public final boolean subscribeSgPingertoAppStatusCallbacks;
    public final long tcpDelayMs;
    public final boolean triggerMsysHighSignalSyncOnAllConnections;
    public final boolean tunnelConnectAckDisableConnectionClosure;
    public final boolean useCachedStreamGroupsStatus;
    public final boolean useExecutorProxies;
    public boolean useTigon;
    public boolean useTigonJava;
    public boolean useTigonZeroRating;
    public final boolean useTunnelExecutor;
    public final String userAgent;
    public final InterfaceC881048o zeroRatingCachingEnabled;
    public final InterfaceC881048o zeroRatingEnabled;
    public final InterfaceC881048o zeroUrlRewritingV2Enabled;

    public DGWClientConfig(int i, String str, String str2, String str3, ConnectivityManagerOptions connectivityManagerOptions, boolean z, String str4, String str5, long j, String str6, boolean z2, InterfaceC881048o interfaceC881048o, InterfaceC881048o interfaceC881048o2, InterfaceC881048o interfaceC881048o3, String str7, long j2, long j3, long j4, boolean z3, DGWPersonalizationConfig dGWPersonalizationConfig, DGWStreamGroupRetryableLayerConfig dGWStreamGroupRetryableLayerConfig, boolean z4, boolean z5, boolean z6, boolean z7, long j5, long j6, boolean z8, boolean z9, boolean z10, long j7, boolean z11, boolean z12, boolean z13, boolean z14, DGWFallbackConfig dGWFallbackConfig, boolean z15, String str8, boolean z16, boolean z17, int i2, int i3, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, long j8, long j9, boolean z25, long j10, boolean z26, long j11, boolean z27, String str9, boolean z28, boolean z29, boolean z30, boolean z31, long j12, boolean z32, boolean z33, boolean z34, boolean z35, long j13, boolean z36, boolean z37, boolean z38, boolean z39, boolean z40, long j14, boolean z41, boolean z42) {
        this.streamGroupTrafficTracingSamplingRate = i;
        this.deviceOS = str3;
        this.deviceId = str;
        this.familyDeviceId = str2;
        this.connectivityManagerOptions = connectivityManagerOptions;
        this.isWorkBuild = z;
        this.appId = str4;
        this.appVersion = str5;
        this.streamIdleTimeoutMs = j;
        this.responseCompression = str6;
        this.enableHTTP3 = z2;
        this.zeroRatingEnabled = interfaceC881048o;
        this.zeroUrlRewritingV2Enabled = interfaceC881048o2;
        this.zeroRatingCachingEnabled = interfaceC881048o3;
        this.gatewayDomain = str7;
        this.streamGroupPingPeriod = j2;
        this.streamGroupPingTimeout = j3;
        this.streamGroupStopBgPingDelay = j4;
        this.enableStreamGroupLoadShedding = z3;
        this.personalizationConfig = dGWPersonalizationConfig;
        this.retryableLayerConfig = dGWStreamGroupRetryableLayerConfig;
        this.debugCallbackCrashes2 = z4;
        this.useCachedStreamGroupsStatus = z5;
        this.closeNetworkConnectionOnTimeout = z6;
        this.enableQlog = z7;
        this.qlogSamplingRate = j5;
        this.maxQlogLines = j6;
        this.eagerStreamGroupEnabled = z8;
        this.keepStreamGroupAliveAfterLastStream = z9;
        this.enableFetchRegionHintFromWww = z10;
        this.regionHintCacheTtlHours = j7;
        this.matchMqttWakeup = z11;
        this.enableTunnelRetriableLayer = z12;
        this.useExecutorProxies = z13;
        this.avoidCopyingBuffer = z14;
        this.fallbackConfig = dGWFallbackConfig;
        this.enableEligibilityHashHeader = z15;
        this.userAgent = str8;
        this.removeAsyncExecutorFromTunnelNetworkCallbacks = z16;
        this.enableCallingSgErrorOnlyOnceInSgt = z17;
        this.msysStreamGroupTransportSampleRate = i2;
        this.msysStreamLifecycleSampleRate = i3;
        this.msysNotifyStreamGroupOnPubAckTimeout = z18;
        this.closeNetworkRequestOnTunnelStreamDestruct = z19;
        this.useTigon = z20;
        this.useTigonJava = z21;
        this.useTigonZeroRating = z22;
        this.allowRetriableWithConnectivityAwareLayer = z23;
        this.msysBufferRequestWhileNoConnectivity = z24;
        this.quicIdleTimeoutSec = j8;
        this.quicKeepaliveTimeoutSec = j9;
        this.enableEarlyData = z25;
        this.tcpDelayMs = j10;
        this.highPriorityEvLoopThread = z26;
        this.h2PingIntervalSeconds = j11;
        this.enableHttpVersionCache = z27;
        this.quicKnobs = str9;
        this.quicUseMvfstMobileLibrary = z28;
        this.mvfstUseHandshakeTimeout = z29;
        this.preferIPv6ForBothTCPAndQUIC = z30;
        this.closeConnectionWhenNoRequests = z31;
        this.closeMnsConnectionThrottlingMs = j12;
        this.disableRetriableLayer = z32;
        this.disableCancellationForTigonRequests = z33;
        this.subscribeSgPingertoAppStatusCallbacks = z34;
        this.triggerMsysHighSignalSyncOnAllConnections = z35;
        this.h2MaxRequestsPerConnection = j13;
        this.mvfstUseUDPSocketConnect = z36;
        this.enableLogoutOnAuthFailure = z37;
        this.useTunnelExecutor = z38;
        this.tunnelConnectAckDisableConnectionClosure = z39;
        this.sendHeadersImmediately = z40;
        this.mvfstKeepAliveTimeoutSeconds = j14;
        this.enableSeparateHTTPClientForTunnel = z41;
        this.forceHTTP2ForTunnel = z42;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.3H8] */
    public static C3H8 newBuilder() {
        return new Object() { // from class: X.3H8
            public ConnectivityManagerOptions A00;
            public DGWStreamGroupRetryableLayerConfig A01;

            {
                C69793Hi c69793Hi = new C69793Hi();
                this.A00 = new ConnectivityManagerOptions(false, 60000L, c69793Hi.A00, c69793Hi.A01, c69793Hi.A02, true, false, false, 0, true, false, 200L, 1000L, false, false, false, false, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, false, false, false, false, false);
                this.A01 = new DGWStreamGroupRetryableLayerConfig(false, 10, 10, 0, new C3GI().A00, true, false, false, false);
            }
        };
    }

    public String getDeviceOS(String str) {
        String str2 = this.deviceOS;
        return str2 == null ? str : str2;
    }

    public DGWFallbackConfig getFallbackConfig() {
        DGWFallbackConfig dGWFallbackConfig = this.fallbackConfig;
        return dGWFallbackConfig == null ? new DGWFallbackConfig(false, "", 0, "") : dGWFallbackConfig;
    }

    public String getGatewayDomain() {
        String str = this.gatewayDomain;
        return str == null ? this.isWorkBuild ? WP_GATEWAY_DOMAIN : FB_GATEWAY_DOMAIN : str;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{deviceOS:");
        sbA0k.append(this.deviceOS);
        sbA0k.append(",isWorkBuild:");
        sbA0k.append(this.isWorkBuild);
        sbA0k.append(",appVersion:");
        sbA0k.append(this.appVersion);
        sbA0k.append(",appId:");
        sbA0k.append(this.appId);
        sbA0k.append(",streamIdleTimeoutMs:");
        sbA0k.append(this.streamIdleTimeoutMs);
        sbA0k.append(",responseCompression:");
        sbA0k.append(this.responseCompression);
        sbA0k.append(",enableHTTP3:");
        sbA0k.append(this.enableHTTP3);
        sbA0k.append(",zeroRatingEnabled:");
        sbA0k.append(this.zeroRatingEnabled.AWF());
        sbA0k.append(",zeroUrlRewritingV2Enabled:");
        sbA0k.append(this.zeroUrlRewritingV2Enabled.AWF());
        sbA0k.append(",zeroRatingCachingEnabled:");
        sbA0k.append(this.zeroRatingCachingEnabled.AWF());
        sbA0k.append(",gatewayDomain:");
        sbA0k.append(this.gatewayDomain);
        sbA0k.append(",streamGroupPingPeriod:");
        sbA0k.append(this.streamGroupPingPeriod);
        sbA0k.append(",streamGroupPingTimeout:");
        sbA0k.append(this.streamGroupPingTimeout);
        sbA0k.append(",streamGroupStopBgPingDelay:");
        sbA0k.append(this.streamGroupStopBgPingDelay);
        sbA0k.append(",debugCallbackCrashes2:");
        sbA0k.append(this.debugCallbackCrashes2);
        sbA0k.append(",useCachedStreamGroupsStatus:");
        sbA0k.append(this.useCachedStreamGroupsStatus);
        sbA0k.append(",closeNetworkConnectionOnTimeout:");
        sbA0k.append(this.closeNetworkConnectionOnTimeout);
        sbA0k.append(",connectivityManagerOptions:");
        sbA0k.append(this.connectivityManagerOptions);
        sbA0k.append(",personalizationConfig:");
        sbA0k.append(this.personalizationConfig);
        sbA0k.append(",eagerStreamGroupEnabled:");
        sbA0k.append(this.eagerStreamGroupEnabled);
        sbA0k.append(",keepStreamGroupAliveAfterLastStream:");
        sbA0k.append(this.keepStreamGroupAliveAfterLastStream);
        sbA0k.append(",enableFetchRegionHintFromWww:");
        sbA0k.append(this.enableFetchRegionHintFromWww);
        sbA0k.append(",regionHintCacheTtlHours:");
        sbA0k.append(this.regionHintCacheTtlHours);
        sbA0k.append(",matchMqttWakeup:");
        sbA0k.append(this.matchMqttWakeup);
        sbA0k.append(",enableTunnelRetriableLayer:");
        sbA0k.append(this.enableTunnelRetriableLayer);
        sbA0k.append(",useExecutorProxies:");
        sbA0k.append(this.useExecutorProxies);
        sbA0k.append(",avoidCopyingBuffer:");
        sbA0k.append(this.avoidCopyingBuffer);
        sbA0k.append(",fallbackConfig:");
        sbA0k.append(this.fallbackConfig);
        sbA0k.append(",retryableLayerConfig:");
        sbA0k.append(this.retryableLayerConfig);
        sbA0k.append(",enableEligibilityHashHeader:");
        sbA0k.append(this.enableEligibilityHashHeader);
        sbA0k.append(",userAgent:");
        sbA0k.append(this.userAgent);
        sbA0k.append(",removeAsyncExecutorFromTunnelNetworkCallbacks:");
        sbA0k.append(this.removeAsyncExecutorFromTunnelNetworkCallbacks);
        sbA0k.append(",enableCallingSgErrorOnlyOnceInSgt:");
        sbA0k.append(this.enableCallingSgErrorOnlyOnceInSgt);
        sbA0k.append(",msysStreamGroupTransportSampleRate:");
        sbA0k.append(this.msysStreamGroupTransportSampleRate);
        sbA0k.append(",msysStreamLifecycleSampleRate:");
        sbA0k.append(this.msysStreamLifecycleSampleRate);
        sbA0k.append(",msysNotifyStreamGroupOnPubAckTimeout:");
        sbA0k.append(this.msysNotifyStreamGroupOnPubAckTimeout);
        sbA0k.append(",closeNetworkRequestOnTunnelStreamDestruct:");
        sbA0k.append(this.closeNetworkRequestOnTunnelStreamDestruct);
        sbA0k.append(",useTigon:");
        sbA0k.append(this.useTigon);
        sbA0k.append(",useTigonJava:");
        sbA0k.append(this.useTigonJava);
        sbA0k.append(",useTigonZeroRating:");
        sbA0k.append(this.useTigonZeroRating);
        sbA0k.append(",allowRetriableWithConnectivityAwareLayer:");
        sbA0k.append(this.allowRetriableWithConnectivityAwareLayer);
        sbA0k.append(",msysBufferRequestWhileNoConnectivity:");
        sbA0k.append(this.msysBufferRequestWhileNoConnectivity);
        sbA0k.append(", disableRetriableLayer:");
        sbA0k.append(this.disableRetriableLayer);
        sbA0k.append(", disableCancellationForTigonRequests:");
        sbA0k.append(this.disableCancellationForTigonRequests);
        sbA0k.append(", subscribeSgPingertoAppStatusCallbacks:");
        sbA0k.append(this.subscribeSgPingertoAppStatusCallbacks);
        sbA0k.append(", triggerMsysHighSignalSyncOnAllConnections:");
        sbA0k.append(this.triggerMsysHighSignalSyncOnAllConnections);
        sbA0k.append(", h2MaxRequestsPerConnection:");
        sbA0k.append(this.h2MaxRequestsPerConnection);
        sbA0k.append(", mvfstUseUDPSocketConnect:");
        sbA0k.append(this.mvfstUseUDPSocketConnect);
        sbA0k.append(", enableLogoutOnAuthFailure:");
        sbA0k.append(this.enableLogoutOnAuthFailure);
        sbA0k.append(", useTunnelExecutor:");
        sbA0k.append(this.useTunnelExecutor);
        sbA0k.append(", tunnelConnectAckDisableConnectionClosure:");
        sbA0k.append(this.tunnelConnectAckDisableConnectionClosure);
        sbA0k.append(", mvfstKeepAliveTimeoutSeconds:");
        sbA0k.append(this.mvfstKeepAliveTimeoutSeconds);
        sbA0k.append(", enableSeparateHTTPClientForTunnel:");
        sbA0k.append(this.enableSeparateHTTPClientForTunnel);
        sbA0k.append(", forceHTTP2ForTunnel:");
        sbA0k.append(this.forceHTTP2ForTunnel);
        return C18O.A0n(sbA0k);
    }

    public /* synthetic */ DGWClientConfig(int i, String str, String str2, String str3, ConnectivityManagerOptions connectivityManagerOptions, boolean z, String str4, String str5, long j, String str6, boolean z2, InterfaceC881048o interfaceC881048o, InterfaceC881048o interfaceC881048o2, InterfaceC881048o interfaceC881048o3, String str7, long j2, long j3, long j4, boolean z3, DGWPersonalizationConfig dGWPersonalizationConfig, DGWStreamGroupRetryableLayerConfig dGWStreamGroupRetryableLayerConfig, boolean z4, boolean z5, boolean z6, boolean z7, long j5, long j6, boolean z8, boolean z9, boolean z10, long j7, boolean z11, boolean z12, boolean z13, boolean z14, DGWFallbackConfig dGWFallbackConfig, boolean z15, String str8, boolean z16, boolean z17, int i2, int i3, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, long j8, long j9, boolean z25, long j10, boolean z26, long j11, boolean z27, String str9, boolean z28, boolean z29, boolean z30, boolean z31, long j12, boolean z32, boolean z33, boolean z34, boolean z35, long j13, boolean z36, boolean z37, boolean z38, boolean z39, boolean z40, long j14, boolean z41, boolean z42, AbstractC683539q abstractC683539q) {
        this(i, str, str2, str3, connectivityManagerOptions, z, str4, str5, j, str6, z2, interfaceC881048o, interfaceC881048o2, interfaceC881048o3, str7, j2, j3, j4, z3, dGWPersonalizationConfig, dGWStreamGroupRetryableLayerConfig, z4, z5, z6, z7, j5, j6, z8, z9, z10, j7, z11, z12, z13, z14, dGWFallbackConfig, z15, str8, z16, z17, i2, i3, z18, z19, z20, z21, z22, z23, z24, j8, j9, z25, j10, z26, j11, z27, str9, z28, z29, z30, z31, j12, z32, z33, z34, z35, j13, z36, z37, z38, z39, z40, j14, z41, z42);
    }
}
