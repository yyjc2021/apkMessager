package com.facebook.tigon.tigonmns;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass000;
import p000X.C17700kr;
import p000X.C18O;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C82013rF;

/* loaded from: classes3.dex */
public final class TigonMNSConfig {
    public static final C82013rF Companion = new C82013rF();
    public int bugReportMaxLastTelemetryEvents;
    public String cacheDirectory;
    public String certificateRevocationListJson;
    public String[] combinableResponseHeaders;
    public String debugOptions;
    public String dnsRefreshHosts;
    public long dnsRefreshIntervalMs;
    public boolean enableBugReport;
    public boolean enableCertificateVerificationWithProofOfPossession;
    public boolean enableConnectionUUIDHeader;
    public boolean enablePerRequestTransactionReceiveTimeout;
    public boolean enableQlog;
    public boolean enableTokenBindingCallback;
    public int eventLoopThreadPriority;
    public int eventLoopThreadStartPriority;
    public boolean fizzMobileEnabled;
    public boolean followRedirectInsideMNS;
    public boolean forceHttp2;
    public String[] fosProbeHostnames;
    public int http2MaxConnectionsPerHost;
    public int http2MaxInFlightRequestsPerConnection;
    public int http2PingIntervalMs;
    public boolean httpConnectionQplEnabled;
    public boolean mvfstEnablePacing;
    public boolean mvfstLeaveHeadroomForCwndLimited;
    public int mvfstMaxCwndInMss;
    public int mvfstMinAckDelay;
    public boolean mvfstOnlyGrowCwndWhenLimited;
    public boolean mvfstOrderedReadCallbacks;
    public boolean mvfstProcessReadCallbacksPerPacket;
    public int mvfstReadCoalescingSize;
    public boolean mvfstShouldUseRecvmmsgForBatchRecv;
    public int mvfstStreamFlowControlWindowSize;
    public boolean mvfstUnidirectionalStreamsReadCallbacksFirst;
    public boolean mvfstUseContinuousMemory;
    public boolean mvfstUseExperimentalPacer;
    public boolean mvfstUseHandshakeTimeout;
    public boolean mvfstUseInflightReorderingThreshold;
    public boolean mvfstWritesConnLimited;
    public String[] plaintextExceptionHostnames;
    public List preconnectHosts;
    public boolean preferIPv6ForBothTCPAndQUIC;
    public int qlogSampleRate;
    public String quicAckReceiveTimestampsAllowedHostSubstrings;
    public int quicAckReceiveTimestampsExponent;
    public long quicAckThreshold;
    public boolean quicAttemptSingleIPAddress;
    public boolean quicEnableEarlyData;
    public boolean quicEnableEarlyDataOnSecondAddress;
    public int quicHandshakeTimeoutMs;
    public int quicIdleTimeoutMs;
    public long quicInitialMaxStreamDataBidiLocal;
    public int quicInitialRttMs;
    public int quicKeepAliveTimeoutMs;
    public String quicKnobsJson;
    public int quicMaxReadsPerEvent;
    public int quicMaxReceiveTimestampsPerAck;
    public boolean quicUseMvfstMobile;
    public int quicVersionOverride;
    public boolean rejectAllMetaDomainPlaintextRequests;
    public boolean sanitizeRequestsSentToOsStack;
    public boolean secureTcpEnableEarlyData;
    public int secureTcpEstablishTimeoutMs;
    public int secureTcpWriteTimeoutMs;
    public int tcpDelayMs;
    public int transactionReceiveTimeoutMs;
    public boolean trustSandboxCertificates;

    static {
        C20050pB.loadLibrary("tigonmns-jni");
    }

    public TigonMNSConfig(int i, int i2, List list, int i3, String str, String str2, String[] strArr, String str3, String str4, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, String[] strArr2, int i4, int i5, int i6, boolean z10, boolean z11, boolean z12, int i7, int i8, boolean z13, boolean z14, boolean z15, int i9, boolean z16, int i10, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, String[] strArr3, boolean z23, int i11, String str5, int i12, long j2, boolean z24, boolean z25, boolean z26, int i13, int i14, long j3, int i15, int i16, String str6, int i17, boolean z27, int i18, boolean z28, int i19, boolean z29, boolean z30, int i20, int i21, int i22, int i23, boolean z31) {
        C18O.A1N(list, 3, str);
        C18O.A1P(str2, 6, strArr);
        C24750yX.A0G(str3, 8);
        C24750yX.A0G(str4, 9);
        C24750yX.A0G(strArr2, 20);
        C24750yX.A0G(strArr3, 41);
        C24750yX.A0G(str5, 44);
        C24750yX.A0G(str6, 55);
        this.eventLoopThreadPriority = i;
        this.eventLoopThreadStartPriority = i2;
        this.preconnectHosts = list;
        this.bugReportMaxLastTelemetryEvents = i3;
        this.cacheDirectory = str;
        this.certificateRevocationListJson = str2;
        this.combinableResponseHeaders = strArr;
        this.debugOptions = str3;
        this.dnsRefreshHosts = str4;
        this.dnsRefreshIntervalMs = j;
        this.enableBugReport = z;
        this.enableCertificateVerificationWithProofOfPossession = z2;
        this.enableConnectionUUIDHeader = z3;
        this.enablePerRequestTransactionReceiveTimeout = z4;
        this.enableQlog = z5;
        this.enableTokenBindingCallback = z6;
        this.followRedirectInsideMNS = z7;
        this.forceHttp2 = z8;
        this.fizzMobileEnabled = z9;
        this.fosProbeHostnames = strArr2;
        this.http2MaxConnectionsPerHost = i4;
        this.http2MaxInFlightRequestsPerConnection = i5;
        this.http2PingIntervalMs = i6;
        this.httpConnectionQplEnabled = z10;
        this.mvfstEnablePacing = z11;
        this.mvfstLeaveHeadroomForCwndLimited = z12;
        this.mvfstMaxCwndInMss = i7;
        this.mvfstMinAckDelay = i8;
        this.mvfstOnlyGrowCwndWhenLimited = z13;
        this.mvfstOrderedReadCallbacks = z14;
        this.mvfstProcessReadCallbacksPerPacket = z15;
        this.mvfstReadCoalescingSize = i9;
        this.mvfstShouldUseRecvmmsgForBatchRecv = z16;
        this.mvfstStreamFlowControlWindowSize = i10;
        this.mvfstUnidirectionalStreamsReadCallbacksFirst = z17;
        this.mvfstUseContinuousMemory = z18;
        this.mvfstUseExperimentalPacer = z19;
        this.mvfstUseHandshakeTimeout = z20;
        this.mvfstUseInflightReorderingThreshold = z21;
        this.mvfstWritesConnLimited = z22;
        this.plaintextExceptionHostnames = strArr3;
        this.preferIPv6ForBothTCPAndQUIC = z23;
        this.qlogSampleRate = i11;
        this.quicAckReceiveTimestampsAllowedHostSubstrings = str5;
        this.quicAckReceiveTimestampsExponent = i12;
        this.quicAckThreshold = j2;
        this.quicAttemptSingleIPAddress = z24;
        this.quicEnableEarlyData = z25;
        this.quicEnableEarlyDataOnSecondAddress = z26;
        this.quicHandshakeTimeoutMs = i13;
        this.quicIdleTimeoutMs = i14;
        this.quicInitialMaxStreamDataBidiLocal = j3;
        this.quicInitialRttMs = i15;
        this.quicKeepAliveTimeoutMs = i16;
        this.quicKnobsJson = str6;
        this.quicMaxReadsPerEvent = i17;
        this.sanitizeRequestsSentToOsStack = z27;
        this.quicMaxReceiveTimestampsPerAck = i18;
        this.quicUseMvfstMobile = z28;
        this.quicVersionOverride = i19;
        this.rejectAllMetaDomainPlaintextRequests = z29;
        this.secureTcpEnableEarlyData = z30;
        this.secureTcpEstablishTimeoutMs = i20;
        this.secureTcpWriteTimeoutMs = i21;
        this.tcpDelayMs = i22;
        this.transactionReceiveTimeoutMs = i23;
        this.trustSandboxCertificates = z31;
    }

    public final int getBugReportMaxLastTelemetryEvents() {
        return this.bugReportMaxLastTelemetryEvents;
    }

    public final String getCacheDirectory() {
        return this.cacheDirectory;
    }

    public final String getCertificateRevocationListJson() {
        return this.certificateRevocationListJson;
    }

    public final String[] getCombinableResponseHeaders() {
        return this.combinableResponseHeaders;
    }

    public final String getDebugOptions() {
        return this.debugOptions;
    }

    public final String getDnsRefreshHosts() {
        return this.dnsRefreshHosts;
    }

    public final long getDnsRefreshIntervalMs() {
        return this.dnsRefreshIntervalMs;
    }

    public final boolean getEnableBugReport() {
        return this.enableBugReport;
    }

    public final boolean getEnableCertificateVerificationWithProofOfPossession() {
        return this.enableCertificateVerificationWithProofOfPossession;
    }

    public final boolean getEnableConnectionUUIDHeader() {
        return this.enableConnectionUUIDHeader;
    }

    public final boolean getEnablePerRequestTransactionReceiveTimeout() {
        return this.enablePerRequestTransactionReceiveTimeout;
    }

    public final boolean getEnableQlog() {
        return this.enableQlog;
    }

    public final boolean getEnableTokenBindingCallback() {
        return this.enableTokenBindingCallback;
    }

    public final int getEventLoopThreadPriority() {
        return this.eventLoopThreadPriority;
    }

    public final int getEventLoopThreadStartPriority() {
        return this.eventLoopThreadStartPriority;
    }

    public final boolean getFizzMobileEnabled() {
        return this.fizzMobileEnabled;
    }

    public final boolean getFollowRedirectInsideMNS() {
        return this.followRedirectInsideMNS;
    }

    public final boolean getForceHttp2() {
        return this.forceHttp2;
    }

    public final String[] getFosProbeHostnames() {
        return this.fosProbeHostnames;
    }

    public final int getHttp2MaxConnectionsPerHost() {
        return this.http2MaxConnectionsPerHost;
    }

    public final int getHttp2MaxInFlightRequestsPerConnection() {
        return this.http2MaxInFlightRequestsPerConnection;
    }

    public final int getHttp2PingIntervalMs() {
        return this.http2PingIntervalMs;
    }

    public final boolean getHttpConnectionQplEnabled() {
        return this.httpConnectionQplEnabled;
    }

    public final boolean getMvfstEnablePacing() {
        return this.mvfstEnablePacing;
    }

    public final boolean getMvfstLeaveHeadroomForCwndLimited() {
        return this.mvfstLeaveHeadroomForCwndLimited;
    }

    public final int getMvfstMaxCwndInMss() {
        return this.mvfstMaxCwndInMss;
    }

    public final int getMvfstMinAckDelay() {
        return this.mvfstMinAckDelay;
    }

    public final boolean getMvfstOnlyGrowCwndWhenLimited() {
        return this.mvfstOnlyGrowCwndWhenLimited;
    }

    public final boolean getMvfstOrderedReadCallbacks() {
        return this.mvfstOrderedReadCallbacks;
    }

    public final boolean getMvfstProcessReadCallbacksPerPacket() {
        return this.mvfstProcessReadCallbacksPerPacket;
    }

    public final int getMvfstReadCoalescingSize() {
        return this.mvfstReadCoalescingSize;
    }

    public final boolean getMvfstShouldUseRecvmmsgForBatchRecv() {
        return this.mvfstShouldUseRecvmmsgForBatchRecv;
    }

    public final int getMvfstStreamFlowControlWindowSize() {
        return this.mvfstStreamFlowControlWindowSize;
    }

    public final boolean getMvfstUnidirectionalStreamsReadCallbacksFirst() {
        return this.mvfstUnidirectionalStreamsReadCallbacksFirst;
    }

    public final boolean getMvfstUseContinuousMemory() {
        return this.mvfstUseContinuousMemory;
    }

    public final boolean getMvfstUseExperimentalPacer() {
        return this.mvfstUseExperimentalPacer;
    }

    public final boolean getMvfstUseHandshakeTimeout() {
        return this.mvfstUseHandshakeTimeout;
    }

    public final boolean getMvfstUseInflightReorderingThreshold() {
        return this.mvfstUseInflightReorderingThreshold;
    }

    public final boolean getMvfstWritesConnLimited() {
        return this.mvfstWritesConnLimited;
    }

    public final String[] getPlaintextExceptionHostnames() {
        return this.plaintextExceptionHostnames;
    }

    public final List getPreconnectHosts() {
        return this.preconnectHosts;
    }

    public final boolean getPreferIPv6ForBothTCPAndQUIC() {
        return this.preferIPv6ForBothTCPAndQUIC;
    }

    public final int getQlogSampleRate() {
        return this.qlogSampleRate;
    }

    public final String getQuicAckReceiveTimestampsAllowedHostSubstrings() {
        return this.quicAckReceiveTimestampsAllowedHostSubstrings;
    }

    public final int getQuicAckReceiveTimestampsExponent() {
        return this.quicAckReceiveTimestampsExponent;
    }

    public final long getQuicAckThreshold() {
        return this.quicAckThreshold;
    }

    public final boolean getQuicAttemptSingleIPAddress() {
        return this.quicAttemptSingleIPAddress;
    }

    public final boolean getQuicEnableEarlyData() {
        return this.quicEnableEarlyData;
    }

    public final boolean getQuicEnableEarlyDataOnSecondAddress() {
        return this.quicEnableEarlyDataOnSecondAddress;
    }

    public final int getQuicHandshakeTimeoutMs() {
        return this.quicHandshakeTimeoutMs;
    }

    public final int getQuicIdleTimeoutMs() {
        return this.quicIdleTimeoutMs;
    }

    public final long getQuicInitialMaxStreamDataBidiLocal() {
        return this.quicInitialMaxStreamDataBidiLocal;
    }

    public final int getQuicInitialRttMs() {
        return this.quicInitialRttMs;
    }

    public final int getQuicKeepAliveTimeoutMs() {
        return this.quicKeepAliveTimeoutMs;
    }

    public final String getQuicKnobsJson() {
        return this.quicKnobsJson;
    }

    public final int getQuicMaxReadsPerEvent() {
        return this.quicMaxReadsPerEvent;
    }

    public final int getQuicMaxReceiveTimestampsPerAck() {
        return this.quicMaxReceiveTimestampsPerAck;
    }

    public final boolean getQuicUseMvfstMobile() {
        return this.quicUseMvfstMobile;
    }

    public final int getQuicVersionOverride() {
        return this.quicVersionOverride;
    }

    public final boolean getRejectAllMetaDomainPlaintextRequests() {
        return this.rejectAllMetaDomainPlaintextRequests;
    }

    public final boolean getSanitizeRequestsSentToOsStack() {
        return this.sanitizeRequestsSentToOsStack;
    }

    public final boolean getSecureTcpEnableEarlyData() {
        return this.secureTcpEnableEarlyData;
    }

    public final int getSecureTcpEstablishTimeoutMs() {
        return this.secureTcpEstablishTimeoutMs;
    }

    public final int getSecureTcpWriteTimeoutMs() {
        return this.secureTcpWriteTimeoutMs;
    }

    public final int getTcpDelayMs() {
        return this.tcpDelayMs;
    }

    public final int getTransactionReceiveTimeoutMs() {
        return this.transactionReceiveTimeoutMs;
    }

    public final boolean getTrustSandboxCertificates() {
        return this.trustSandboxCertificates;
    }

    public final void setBugReportMaxLastTelemetryEvents(int i) {
        this.bugReportMaxLastTelemetryEvents = i;
    }

    public final void setCacheDirectory(String str) {
        C24750yX.A0G(str, 0);
        this.cacheDirectory = str;
    }

    public final void setCertificateRevocationListJson(String str) {
        C24750yX.A0G(str, 0);
        this.certificateRevocationListJson = str;
    }

    public final void setCombinableResponseHeaders(String[] strArr) {
        C24750yX.A0G(strArr, 0);
        this.combinableResponseHeaders = strArr;
    }

    public final void setDebugOptions(String str) {
        C24750yX.A0G(str, 0);
        this.debugOptions = str;
    }

    public final void setDnsRefreshHosts(String str) {
        C24750yX.A0G(str, 0);
        this.dnsRefreshHosts = str;
    }

    public final void setDnsRefreshIntervalMs(long j) {
        this.dnsRefreshIntervalMs = j;
    }

    public final void setEnableBugReport(boolean z) {
        this.enableBugReport = z;
    }

    public final void setEnableCertificateVerificationWithProofOfPossession(boolean z) {
        this.enableCertificateVerificationWithProofOfPossession = z;
    }

    public final void setEnableConnectionUUIDHeader(boolean z) {
        this.enableConnectionUUIDHeader = z;
    }

    public final void setEnablePerRequestTransactionReceiveTimeout(boolean z) {
        this.enablePerRequestTransactionReceiveTimeout = z;
    }

    public final void setEnableQlog(boolean z) {
        this.enableQlog = z;
    }

    public final void setEnableTokenBindingCallback(boolean z) {
        this.enableTokenBindingCallback = z;
    }

    public final void setEventLoopThreadPriority(int i) {
        this.eventLoopThreadPriority = i;
    }

    public final void setEventLoopThreadStartPriority(int i) {
        this.eventLoopThreadStartPriority = i;
    }

    public final void setFizzMobileEnabled(boolean z) {
        this.fizzMobileEnabled = z;
    }

    public final void setFollowRedirectInsideMNS(boolean z) {
        this.followRedirectInsideMNS = z;
    }

    public final void setForceHttp2(boolean z) {
        this.forceHttp2 = z;
    }

    public final void setFosProbeHostnames(String[] strArr) {
        C24750yX.A0G(strArr, 0);
        this.fosProbeHostnames = strArr;
    }

    public final void setHttp2MaxConnectionsPerHost(int i) {
        this.http2MaxConnectionsPerHost = i;
    }

    public final void setHttp2MaxInFlightRequestsPerConnection(int i) {
        this.http2MaxInFlightRequestsPerConnection = i;
    }

    public final void setHttp2PingIntervalMs(int i) {
        this.http2PingIntervalMs = i;
    }

    public final void setHttpConnectionQplEnabled(boolean z) {
        this.httpConnectionQplEnabled = z;
    }

    public final void setMvfstEnablePacing(boolean z) {
        this.mvfstEnablePacing = z;
    }

    public final void setMvfstLeaveHeadroomForCwndLimited(boolean z) {
        this.mvfstLeaveHeadroomForCwndLimited = z;
    }

    public final void setMvfstMaxCwndInMss(int i) {
        this.mvfstMaxCwndInMss = i;
    }

    public final void setMvfstMinAckDelay(int i) {
        this.mvfstMinAckDelay = i;
    }

    public final void setMvfstOnlyGrowCwndWhenLimited(boolean z) {
        this.mvfstOnlyGrowCwndWhenLimited = z;
    }

    public final void setMvfstOrderedReadCallbacks(boolean z) {
        this.mvfstOrderedReadCallbacks = z;
    }

    public final void setMvfstProcessReadCallbacksPerPacket(boolean z) {
        this.mvfstProcessReadCallbacksPerPacket = z;
    }

    public final void setMvfstReadCoalescingSize(int i) {
        this.mvfstReadCoalescingSize = i;
    }

    public final void setMvfstShouldUseRecvmmsgForBatchRecv(boolean z) {
        this.mvfstShouldUseRecvmmsgForBatchRecv = z;
    }

    public final void setMvfstStreamFlowControlWindowSize(int i) {
        this.mvfstStreamFlowControlWindowSize = i;
    }

    public final void setMvfstUnidirectionalStreamsReadCallbacksFirst(boolean z) {
        this.mvfstUnidirectionalStreamsReadCallbacksFirst = z;
    }

    public final void setMvfstUseContinuousMemory(boolean z) {
        this.mvfstUseContinuousMemory = z;
    }

    public final void setMvfstUseExperimentalPacer(boolean z) {
        this.mvfstUseExperimentalPacer = z;
    }

    public final void setMvfstUseHandshakeTimeout(boolean z) {
        this.mvfstUseHandshakeTimeout = z;
    }

    public final void setMvfstUseInflightReorderingThreshold(boolean z) {
        this.mvfstUseInflightReorderingThreshold = z;
    }

    public final void setMvfstWritesConnLimited(boolean z) {
        this.mvfstWritesConnLimited = z;
    }

    public final void setPlaintextExceptionHostnames(String[] strArr) {
        C24750yX.A0G(strArr, 0);
        this.plaintextExceptionHostnames = strArr;
    }

    public final void setPreconnectHosts(List list) {
        C24750yX.A0G(list, 0);
        this.preconnectHosts = list;
    }

    public final void setPreferIPv6ForBothTCPAndQUIC(boolean z) {
        this.preferIPv6ForBothTCPAndQUIC = z;
    }

    public final void setQlogSampleRate(int i) {
        this.qlogSampleRate = i;
    }

    public final void setQuicAckReceiveTimestampsAllowedHostSubstrings(String str) {
        C24750yX.A0G(str, 0);
        this.quicAckReceiveTimestampsAllowedHostSubstrings = str;
    }

    public final void setQuicAckReceiveTimestampsExponent(int i) {
        this.quicAckReceiveTimestampsExponent = i;
    }

    public final void setQuicAckThreshold(long j) {
        this.quicAckThreshold = j;
    }

    public final void setQuicAttemptSingleIPAddress(boolean z) {
        this.quicAttemptSingleIPAddress = z;
    }

    public final void setQuicEnableEarlyData(boolean z) {
        this.quicEnableEarlyData = z;
    }

    public final void setQuicEnableEarlyDataOnSecondAddress(boolean z) {
        this.quicEnableEarlyDataOnSecondAddress = z;
    }

    public final void setQuicHandshakeTimeoutMs(int i) {
        this.quicHandshakeTimeoutMs = i;
    }

    public final void setQuicIdleTimeoutMs(int i) {
        this.quicIdleTimeoutMs = i;
    }

    public final void setQuicInitialMaxStreamDataBidiLocal(long j) {
        this.quicInitialMaxStreamDataBidiLocal = j;
    }

    public final void setQuicInitialRttMs(int i) {
        this.quicInitialRttMs = i;
    }

    public final void setQuicKeepAliveTimeoutMs(int i) {
        this.quicKeepAliveTimeoutMs = i;
    }

    public final void setQuicKnobsJson(String str) {
        C24750yX.A0G(str, 0);
        this.quicKnobsJson = str;
    }

    public final void setQuicMaxReadsPerEvent(int i) {
        this.quicMaxReadsPerEvent = i;
    }

    public final void setQuicMaxReceiveTimestampsPerAck(int i) {
        this.quicMaxReceiveTimestampsPerAck = i;
    }

    public final void setQuicUseMvfstMobile(boolean z) {
        this.quicUseMvfstMobile = z;
    }

    public final void setQuicVersionOverride(int i) {
        this.quicVersionOverride = i;
    }

    public final void setRejectAllMetaDomainPlaintextRequests(boolean z) {
        this.rejectAllMetaDomainPlaintextRequests = z;
    }

    public final void setSanitizeRequestsSentToOsStack(boolean z) {
        this.sanitizeRequestsSentToOsStack = z;
    }

    public final void setSecureTcpEnableEarlyData(boolean z) {
        this.secureTcpEnableEarlyData = z;
    }

    public final void setSecureTcpEstablishTimeoutMs(int i) {
        this.secureTcpEstablishTimeoutMs = i;
    }

    public final void setSecureTcpWriteTimeoutMs(int i) {
        this.secureTcpWriteTimeoutMs = i;
    }

    public final void setTcpDelayMs(int i) {
        this.tcpDelayMs = i;
    }

    public final void setTransactionReceiveTimeoutMs(int i) {
        this.transactionReceiveTimeoutMs = i;
    }

    public final void setTrustSandboxCertificates(boolean z) {
        this.trustSandboxCertificates = z;
    }

    public /* synthetic */ TigonMNSConfig(int i, int i2, List list, int i3, String str, String str2, String[] strArr, String str3, String str4, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, String[] strArr2, int i4, int i5, int i6, boolean z10, boolean z11, boolean z12, int i7, int i8, boolean z13, boolean z14, boolean z15, int i9, boolean z16, int i10, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, String[] strArr3, boolean z23, int i11, String str5, int i12, long j2, boolean z24, boolean z25, boolean z26, int i13, int i14, long j3, int i15, int i16, String str6, int i17, boolean z27, int i18, boolean z28, int i19, boolean z29, boolean z30, int i20, int i21, int i22, int i23, boolean z31, int i24, int i25, int i26, DefaultConstructorMarker defaultConstructorMarker) {
        this((i24 & 1) != 0 ? 0 : i, (i24 & 2) != 0 ? 5 : i2, (i24 & 4) != 0 ? C17700kr.A00 : list, (i24 & 8) != 0 ? 100 : i3, (i24 & 16) != 0 ? "" : str, (i24 & 32) != 0 ? "" : str2, (i24 & 64) != 0 ? new String[]{AnonymousClass000.A00(105)} : strArr, (i24 & 128) != 0 ? "" : str3, (i24 & 256) != 0 ? "" : str4, (i24 & 512) != 0 ? 0L : j, (i24 & 1024) != 0 ? false : z, (i24 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 ? false : z2, (i24 & 4096) != 0 ? false : z3, (i24 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 ? false : z4, (i24 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0 ? false : z5, AbstractC76803hP.A0a(i24, Constants.LOAD_RESULT_PGO, z6), AbstractC76803hP.A0a(i24, 65536, z7), AbstractC76803hP.A0a(i24, 131072, z8), AbstractC76803hP.A0a(i24, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED, z9), (i24 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0 ? new String[0] : strArr2, (1048576 & i24) != 0 ? 0 : i4, (i24 & 2097152) != 0 ? 1 : i5, (i24 & 4194304) != 0 ? 0 : i6, AbstractC76803hP.A0a(i24, DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE, z10), AbstractC76803hP.A0a(i24, EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING, z11), (i24 & 33554432) != 0 ? true : z12, (i24 & 67108864) != 0 ? HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS : i7, (i24 & 134217728) != 0 ? 0 : i8, (i24 & 268435456) != 0 ? true : z13, AbstractC76803hP.A0a(i24, Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION, z14), AbstractC76803hP.A0a(i24, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, z15), (i24 & Integer.MIN_VALUE) != 0 ? 0 : i9, (i25 & 1) != 0 ? false : z16, (i25 & 2) != 0 ? 0 : i10, (i25 & 4) != 0 ? false : z17, (i25 & 8) != 0 ? false : z18, (i25 & 16) != 0 ? false : z19, (i25 & 32) != 0 ? false : z20, (i25 & 64) != 0 ? false : z21, (i25 & 128) != 0 ? false : z22, (i25 & 256) != 0 ? new String[0] : strArr3, (i25 & 512) != 0 ? false : z23, (i25 & 1024) != 0 ? 0 : i11, (i25 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 ? "" : str5, (i25 & 4096) != 0 ? 0 : i12, (i25 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 ? 15L : j2, (i25 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0 ? false : z24, AbstractC76803hP.A0a(i25, Constants.LOAD_RESULT_PGO, z25), AbstractC76803hP.A0a(i25, 65536, z26), (i25 & 131072) != 0 ? 0 : i13, (i25 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0 ? 60000 : i14, (i25 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0 ? 163840L : j3, (i25 & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0 ? 0 : i15, (i25 & 2097152) != 0 ? 0 : i16, (i25 & 4194304) != 0 ? "" : str6, (i25 & DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) != 0 ? 128 : i17, AbstractC76803hP.A0a(i25, EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING, z27), (i25 & 33554432) != 0 ? 0 : i18, AbstractC76803hP.A0a(i25, 67108864, z28), (i25 & 134217728) != 0 ? 0 : i19, AbstractC76803hP.A0a(i25, 268435456, z29), AbstractC76803hP.A0a(i25, Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION, z30), (i25 & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) != 0 ? HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS : i20, (i25 & Integer.MIN_VALUE) != 0 ? 0 : i21, (i26 & 1) != 0 ? 200 : i22, (i26 & 2) != 0 ? 0 : i23, (i26 & 4) != 0 ? false : z31);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TigonMNSConfig() {
        int i = 0;
        long j = 0;
        int i2 = -1;
        byte b = 0 == true ? 1 : 0;
        byte b2 = 0 == true ? 1 : 0;
        byte b3 = 0 == true ? 1 : 0;
        byte b4 = 0 == true ? 1 : 0;
        byte b5 = 0 == true ? 1 : 0;
        byte b6 = 0 == true ? 1 : 0;
        byte b7 = 0 == true ? 1 : 0;
        byte b8 = 0 == true ? 1 : 0;
        byte b9 = 0 == true ? 1 : 0;
        byte b10 = 0 == true ? 1 : 0;
        byte b11 = 0 == true ? 1 : 0;
        this(i, b11, null, 0 == true ? 1 : 0, b, b2, b3, b4, b5, j, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, b6, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, b7, 0 == true ? 1 : 0, 0 == true ? 1 : 0, b8, 0 == true ? 1 : 0, j, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, j, 0 == true ? 1 : 0, 0 == true ? 1 : 0, b9, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, i2, i2, 7, b10);
    }
}
