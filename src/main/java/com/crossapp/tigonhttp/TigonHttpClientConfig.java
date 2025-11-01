package com.crossapp.tigonhttp;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class TigonHttpClientConfig {
    public String cacheDirectory;
    public String[] combinableResponseHeaders;
    public boolean disableCancellerForVideo;
    public boolean enableCertificateVerificationWithProofOfPossession;
    public boolean enableMNSQPL;
    public boolean fizzMobileEnabled;
    public boolean forceHttp2;
    public boolean isRunningEndToEndTest;
    public int mhrSampleWeight;
    public boolean mvfstUseHandshakeTimeout;
    public int nonTransientErrorRetryLimit;
    public boolean preferIPv6ForBothTCPAndQUIC;
    public String proxyHostAndPortForE2ETest;
    public int quicIdleTimeoutMs;
    public int quicKeepAliveTimeoutMs;
    public String quicKnobsJson;
    public boolean quicUseMvfstMobile;
    public String[] requestInterceptorsOrder;
    public String[] responseInterceptorsOrder;
    public int retryDelayMaxMs;
    public int retryDelayMinMs;
    public boolean retryOnTimeout;
    public int transientErrorRetryLimit;
    public boolean trustSandboxCertificates;
    public boolean useOSHttpStack;

    public /* synthetic */ TigonHttpClientConfig(String str, String[] strArr, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, boolean z7, int i2, boolean z8, String str2, int i3, int i4, String str3, boolean z9, String[] strArr2, String[] strArr3, int i5, int i6, boolean z10, int i7, boolean z11, boolean z12, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? "" : str, (i8 & 2) != 0 ? new String[]{"Set-Cookie"} : strArr, (i8 & 4) != 0 ? false : z, (i8 & 8) != 0 ? false : z2, (i8 & 16) != 0 ? true : z3, (i8 & 32) != 0 ? false : z4, (i8 & 64) != 0 ? false : z5, (i8 & 128) != 0 ? false : z6, (i8 & 256) != 0 ? HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS : i, (i8 & 512) != 0 ? false : z7, (i8 & 1024) != 0 ? 2 : i2, (i8 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 ? false : z8, (i8 & 4096) != 0 ? "" : str2, (i8 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 ? 0 : i3, (i8 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0 ? 0 : i4, (i8 & Constants.LOAD_RESULT_PGO) == 0 ? str3 : "", (i8 & 65536) != 0 ? true : z9, (i8 & 131072) != 0 ? new String[0] : strArr2, (i8 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0 ? new String[0] : strArr3, (i8 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0 ? 600 : i5, (i8 & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0 ? 2 : i6, (i8 & 2097152) != 0 ? true : z10, (i8 & 4194304) != 0 ? 15 : i7, (i8 & DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) != 0 ? false : z11, (i8 & EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING) == 0 ? z12 : false);
    }

    public static /* synthetic */ TigonHttpClientConfig copy$default(TigonHttpClientConfig tigonHttpClientConfig, String str, String[] strArr, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, boolean z7, int i2, boolean z8, String str2, int i3, int i4, String str3, boolean z9, String[] strArr2, String[] strArr3, int i5, int i6, boolean z10, int i7, boolean z11, boolean z12, int i8, Object obj) {
        String[] strArr4 = strArr;
        String str4 = str;
        String str5 = str2;
        boolean z13 = z8;
        int i9 = i2;
        boolean z14 = z7;
        int i10 = i;
        boolean z15 = z6;
        boolean z16 = z5;
        boolean z17 = z4;
        boolean z18 = z3;
        boolean z19 = z2;
        int i11 = i3;
        boolean z20 = z;
        boolean z21 = z12;
        boolean z22 = z11;
        int i12 = i7;
        boolean z23 = z10;
        int i13 = i6;
        int i14 = i5;
        String[] strArr5 = strArr2;
        boolean z24 = z9;
        String str6 = str3;
        String[] strArr6 = strArr3;
        int i15 = i4;
        if ((i8 & 1) != 0) {
            str4 = tigonHttpClientConfig.cacheDirectory;
        }
        if ((i8 & 2) != 0) {
            strArr4 = tigonHttpClientConfig.combinableResponseHeaders;
        }
        if ((i8 & 4) != 0) {
            z20 = tigonHttpClientConfig.disableCancellerForVideo;
        }
        if ((i8 & 8) != 0) {
            z19 = tigonHttpClientConfig.enableCertificateVerificationWithProofOfPossession;
        }
        if ((i8 & 16) != 0) {
            z18 = tigonHttpClientConfig.enableMNSQPL;
        }
        if ((i8 & 32) != 0) {
            z17 = tigonHttpClientConfig.fizzMobileEnabled;
        }
        if ((i8 & 64) != 0) {
            z16 = tigonHttpClientConfig.forceHttp2;
        }
        if ((i8 & 128) != 0) {
            z15 = tigonHttpClientConfig.isRunningEndToEndTest;
        }
        if ((i8 & 256) != 0) {
            i10 = tigonHttpClientConfig.mhrSampleWeight;
        }
        if ((i8 & 512) != 0) {
            z14 = tigonHttpClientConfig.mvfstUseHandshakeTimeout;
        }
        if ((i8 & 1024) != 0) {
            i9 = tigonHttpClientConfig.nonTransientErrorRetryLimit;
        }
        if ((i8 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            z13 = tigonHttpClientConfig.preferIPv6ForBothTCPAndQUIC;
        }
        if ((i8 & 4096) != 0) {
            str5 = tigonHttpClientConfig.proxyHostAndPortForE2ETest;
        }
        if ((i8 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            i11 = tigonHttpClientConfig.quicIdleTimeoutMs;
        }
        if ((i8 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
            i15 = tigonHttpClientConfig.quicKeepAliveTimeoutMs;
        }
        if ((i8 & Constants.LOAD_RESULT_PGO) != 0) {
            str6 = tigonHttpClientConfig.quicKnobsJson;
        }
        if ((i8 & 65536) != 0) {
            z24 = tigonHttpClientConfig.quicUseMvfstMobile;
        }
        if ((i8 & 131072) != 0) {
            strArr5 = tigonHttpClientConfig.requestInterceptorsOrder;
        }
        if ((i8 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
            strArr6 = tigonHttpClientConfig.responseInterceptorsOrder;
        }
        if ((i8 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0) {
            i14 = tigonHttpClientConfig.retryDelayMaxMs;
        }
        if ((i8 & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0) {
            i13 = tigonHttpClientConfig.retryDelayMinMs;
        }
        if ((i8 & 2097152) != 0) {
            z23 = tigonHttpClientConfig.retryOnTimeout;
        }
        if ((i8 & 4194304) != 0) {
            i12 = tigonHttpClientConfig.transientErrorRetryLimit;
        }
        if ((i8 & DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) != 0) {
            z22 = tigonHttpClientConfig.trustSandboxCertificates;
        }
        if ((i8 & EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING) != 0) {
            z21 = tigonHttpClientConfig.useOSHttpStack;
        }
        String str7 = str5;
        return tigonHttpClientConfig.copy(str4, strArr4, z20, z19, z18, z17, z16, z15, i10, z14, i9, z13, str7, i11, i15, str6, z24, strArr5, strArr6, i14, i13, z23, i12, z22, z21);
    }

    public final String component1() {
        return this.cacheDirectory;
    }

    public final boolean component10() {
        return this.mvfstUseHandshakeTimeout;
    }

    public final int component11() {
        return this.nonTransientErrorRetryLimit;
    }

    public final boolean component12() {
        return this.preferIPv6ForBothTCPAndQUIC;
    }

    public final String component13() {
        return this.proxyHostAndPortForE2ETest;
    }

    public final int component14() {
        return this.quicIdleTimeoutMs;
    }

    public final int component15() {
        return this.quicKeepAliveTimeoutMs;
    }

    public final String component16() {
        return this.quicKnobsJson;
    }

    public final boolean component17() {
        return this.quicUseMvfstMobile;
    }

    public final String[] component18() {
        return this.requestInterceptorsOrder;
    }

    public final String[] component19() {
        return this.responseInterceptorsOrder;
    }

    public final String[] component2() {
        return this.combinableResponseHeaders;
    }

    public final int component20() {
        return this.retryDelayMaxMs;
    }

    public final int component21() {
        return this.retryDelayMinMs;
    }

    public final boolean component22() {
        return this.retryOnTimeout;
    }

    public final int component23() {
        return this.transientErrorRetryLimit;
    }

    public final boolean component24() {
        return this.trustSandboxCertificates;
    }

    public final boolean component25() {
        return this.useOSHttpStack;
    }

    public final boolean component3() {
        return this.disableCancellerForVideo;
    }

    public final boolean component4() {
        return this.enableCertificateVerificationWithProofOfPossession;
    }

    public final boolean component5() {
        return this.enableMNSQPL;
    }

    public final boolean component6() {
        return this.fizzMobileEnabled;
    }

    public final boolean component7() {
        return this.forceHttp2;
    }

    public final boolean component8() {
        return this.isRunningEndToEndTest;
    }

    public final int component9() {
        return this.mhrSampleWeight;
    }

    public final TigonHttpClientConfig copy(String str, String[] strArr, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, boolean z7, int i2, boolean z8, String str2, int i3, int i4, String str3, boolean z9, String[] strArr2, String[] strArr3, int i5, int i6, boolean z10, int i7, boolean z11, boolean z12) {
        C24750yX.A0I(str, strArr);
        C24750yX.A0G(str2, 12);
        C24750yX.A0G(str3, 15);
        C24750yX.A0G(strArr2, 17);
        C24750yX.A0G(strArr3, 18);
        return new TigonHttpClientConfig(str, strArr, z, z2, z3, z4, z5, z6, i, z7, i2, z8, str2, i3, i4, str3, z9, strArr2, strArr3, i5, i6, z10, i7, z11, z12);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TigonHttpClientConfig) {
                TigonHttpClientConfig tigonHttpClientConfig = (TigonHttpClientConfig) obj;
                if (!C24750yX.areEqual(this.cacheDirectory, tigonHttpClientConfig.cacheDirectory) || !C24750yX.areEqual(this.combinableResponseHeaders, tigonHttpClientConfig.combinableResponseHeaders) || this.disableCancellerForVideo != tigonHttpClientConfig.disableCancellerForVideo || this.enableCertificateVerificationWithProofOfPossession != tigonHttpClientConfig.enableCertificateVerificationWithProofOfPossession || this.enableMNSQPL != tigonHttpClientConfig.enableMNSQPL || this.fizzMobileEnabled != tigonHttpClientConfig.fizzMobileEnabled || this.forceHttp2 != tigonHttpClientConfig.forceHttp2 || this.isRunningEndToEndTest != tigonHttpClientConfig.isRunningEndToEndTest || this.mhrSampleWeight != tigonHttpClientConfig.mhrSampleWeight || this.mvfstUseHandshakeTimeout != tigonHttpClientConfig.mvfstUseHandshakeTimeout || this.nonTransientErrorRetryLimit != tigonHttpClientConfig.nonTransientErrorRetryLimit || this.preferIPv6ForBothTCPAndQUIC != tigonHttpClientConfig.preferIPv6ForBothTCPAndQUIC || !C24750yX.areEqual(this.proxyHostAndPortForE2ETest, tigonHttpClientConfig.proxyHostAndPortForE2ETest) || this.quicIdleTimeoutMs != tigonHttpClientConfig.quicIdleTimeoutMs || this.quicKeepAliveTimeoutMs != tigonHttpClientConfig.quicKeepAliveTimeoutMs || !C24750yX.areEqual(this.quicKnobsJson, tigonHttpClientConfig.quicKnobsJson) || this.quicUseMvfstMobile != tigonHttpClientConfig.quicUseMvfstMobile || !C24750yX.areEqual(this.requestInterceptorsOrder, tigonHttpClientConfig.requestInterceptorsOrder) || !C24750yX.areEqual(this.responseInterceptorsOrder, tigonHttpClientConfig.responseInterceptorsOrder) || this.retryDelayMaxMs != tigonHttpClientConfig.retryDelayMaxMs || this.retryDelayMinMs != tigonHttpClientConfig.retryDelayMinMs || this.retryOnTimeout != tigonHttpClientConfig.retryOnTimeout || this.transientErrorRetryLimit != tigonHttpClientConfig.transientErrorRetryLimit || this.trustSandboxCertificates != tigonHttpClientConfig.trustSandboxCertificates || this.useOSHttpStack != tigonHttpClientConfig.useOSHttpStack) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getCacheDirectory() {
        return this.cacheDirectory;
    }

    public final String[] getCombinableResponseHeaders() {
        return this.combinableResponseHeaders;
    }

    public final boolean getDisableCancellerForVideo() {
        return this.disableCancellerForVideo;
    }

    public final boolean getEnableCertificateVerificationWithProofOfPossession() {
        return this.enableCertificateVerificationWithProofOfPossession;
    }

    public final boolean getEnableMNSQPL() {
        return this.enableMNSQPL;
    }

    public final boolean getFizzMobileEnabled() {
        return this.fizzMobileEnabled;
    }

    public final boolean getForceHttp2() {
        return this.forceHttp2;
    }

    public final int getMhrSampleWeight() {
        return this.mhrSampleWeight;
    }

    public final boolean getMvfstUseHandshakeTimeout() {
        return this.mvfstUseHandshakeTimeout;
    }

    public final int getNonTransientErrorRetryLimit() {
        return this.nonTransientErrorRetryLimit;
    }

    public final boolean getPreferIPv6ForBothTCPAndQUIC() {
        return this.preferIPv6ForBothTCPAndQUIC;
    }

    public final String getProxyHostAndPortForE2ETest() {
        return this.proxyHostAndPortForE2ETest;
    }

    public final int getQuicIdleTimeoutMs() {
        return this.quicIdleTimeoutMs;
    }

    public final int getQuicKeepAliveTimeoutMs() {
        return this.quicKeepAliveTimeoutMs;
    }

    public final String getQuicKnobsJson() {
        return this.quicKnobsJson;
    }

    public final boolean getQuicUseMvfstMobile() {
        return this.quicUseMvfstMobile;
    }

    public final String[] getRequestInterceptorsOrder() {
        return this.requestInterceptorsOrder;
    }

    public final String[] getResponseInterceptorsOrder() {
        return this.responseInterceptorsOrder;
    }

    public final int getRetryDelayMaxMs() {
        return this.retryDelayMaxMs;
    }

    public final int getRetryDelayMinMs() {
        return this.retryDelayMinMs;
    }

    public final boolean getRetryOnTimeout() {
        return this.retryOnTimeout;
    }

    public final int getTransientErrorRetryLimit() {
        return this.transientErrorRetryLimit;
    }

    public final boolean getTrustSandboxCertificates() {
        return this.trustSandboxCertificates;
    }

    public final boolean getUseOSHttpStack() {
        return this.useOSHttpStack;
    }

    public int hashCode() {
        return AbstractC56782gY.A01((AbstractC56782gY.A01((((((((AbstractC56782gY.A01(AnonymousClass001.A04(this.quicKnobsJson, (((AnonymousClass001.A04(this.proxyHostAndPortForE2ETest, AbstractC56782gY.A01((AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(((this.cacheDirectory.hashCode() * 31) + Arrays.hashCode(this.combinableResponseHeaders)) * 31, this.disableCancellerForVideo), this.enableCertificateVerificationWithProofOfPossession), this.enableMNSQPL), this.fizzMobileEnabled), this.forceHttp2), this.isRunningEndToEndTest) + this.mhrSampleWeight) * 31, this.mvfstUseHandshakeTimeout) + this.nonTransientErrorRetryLimit) * 31, this.preferIPv6ForBothTCPAndQUIC)) + this.quicIdleTimeoutMs) * 31) + this.quicKeepAliveTimeoutMs) * 31), this.quicUseMvfstMobile) + Arrays.hashCode(this.requestInterceptorsOrder)) * 31) + Arrays.hashCode(this.responseInterceptorsOrder)) * 31) + this.retryDelayMaxMs) * 31) + this.retryDelayMinMs) * 31, this.retryOnTimeout) + this.transientErrorRetryLimit) * 31, this.trustSandboxCertificates) + AbstractC56782gY.A02(this.useOSHttpStack);
    }

    public final boolean isRunningEndToEndTest() {
        return this.isRunningEndToEndTest;
    }

    public final void setCacheDirectory(String str) {
        C24750yX.A0G(str, 0);
        this.cacheDirectory = str;
    }

    public final void setCombinableResponseHeaders(String[] strArr) {
        C24750yX.A0G(strArr, 0);
        this.combinableResponseHeaders = strArr;
    }

    public final void setDisableCancellerForVideo(boolean z) {
        this.disableCancellerForVideo = z;
    }

    public final void setEnableCertificateVerificationWithProofOfPossession(boolean z) {
        this.enableCertificateVerificationWithProofOfPossession = z;
    }

    public final void setEnableMNSQPL(boolean z) {
        this.enableMNSQPL = z;
    }

    public final void setFizzMobileEnabled(boolean z) {
        this.fizzMobileEnabled = z;
    }

    public final void setForceHttp2(boolean z) {
        this.forceHttp2 = z;
    }

    public final void setMhrSampleWeight(int i) {
        this.mhrSampleWeight = i;
    }

    public final void setMvfstUseHandshakeTimeout(boolean z) {
        this.mvfstUseHandshakeTimeout = z;
    }

    public final void setNonTransientErrorRetryLimit(int i) {
        this.nonTransientErrorRetryLimit = i;
    }

    public final void setPreferIPv6ForBothTCPAndQUIC(boolean z) {
        this.preferIPv6ForBothTCPAndQUIC = z;
    }

    public final void setProxyHostAndPortForE2ETest(String str) {
        C24750yX.A0G(str, 0);
        this.proxyHostAndPortForE2ETest = str;
    }

    public final void setQuicIdleTimeoutMs(int i) {
        this.quicIdleTimeoutMs = i;
    }

    public final void setQuicKeepAliveTimeoutMs(int i) {
        this.quicKeepAliveTimeoutMs = i;
    }

    public final void setQuicKnobsJson(String str) {
        C24750yX.A0G(str, 0);
        this.quicKnobsJson = str;
    }

    public final void setQuicUseMvfstMobile(boolean z) {
        this.quicUseMvfstMobile = z;
    }

    public final void setRequestInterceptorsOrder(String[] strArr) {
        C24750yX.A0G(strArr, 0);
        this.requestInterceptorsOrder = strArr;
    }

    public final void setResponseInterceptorsOrder(String[] strArr) {
        C24750yX.A0G(strArr, 0);
        this.responseInterceptorsOrder = strArr;
    }

    public final void setRetryDelayMaxMs(int i) {
        this.retryDelayMaxMs = i;
    }

    public final void setRetryDelayMinMs(int i) {
        this.retryDelayMinMs = i;
    }

    public final void setRetryOnTimeout(boolean z) {
        this.retryOnTimeout = z;
    }

    public final void setRunningEndToEndTest(boolean z) {
        this.isRunningEndToEndTest = z;
    }

    public final void setTransientErrorRetryLimit(int i) {
        this.transientErrorRetryLimit = i;
    }

    public final void setTrustSandboxCertificates(boolean z) {
        this.trustSandboxCertificates = z;
    }

    public final void setUseOSHttpStack(boolean z) {
        this.useOSHttpStack = z;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TigonHttpClientConfig(cacheDirectory=");
        sbA0k.append(this.cacheDirectory);
        sbA0k.append(", combinableResponseHeaders=");
        sbA0k.append(Arrays.toString(this.combinableResponseHeaders));
        sbA0k.append(", disableCancellerForVideo=");
        sbA0k.append(this.disableCancellerForVideo);
        sbA0k.append(", enableCertificateVerificationWithProofOfPossession=");
        sbA0k.append(this.enableCertificateVerificationWithProofOfPossession);
        sbA0k.append(", enableMNSQPL=");
        sbA0k.append(this.enableMNSQPL);
        sbA0k.append(", fizzMobileEnabled=");
        sbA0k.append(this.fizzMobileEnabled);
        sbA0k.append(", forceHttp2=");
        sbA0k.append(this.forceHttp2);
        sbA0k.append(", isRunningEndToEndTest=");
        sbA0k.append(this.isRunningEndToEndTest);
        sbA0k.append(", mhrSampleWeight=");
        sbA0k.append(this.mhrSampleWeight);
        sbA0k.append(", mvfstUseHandshakeTimeout=");
        sbA0k.append(this.mvfstUseHandshakeTimeout);
        sbA0k.append(", nonTransientErrorRetryLimit=");
        sbA0k.append(this.nonTransientErrorRetryLimit);
        sbA0k.append(", preferIPv6ForBothTCPAndQUIC=");
        sbA0k.append(this.preferIPv6ForBothTCPAndQUIC);
        sbA0k.append(", proxyHostAndPortForE2ETest=");
        sbA0k.append(this.proxyHostAndPortForE2ETest);
        sbA0k.append(", quicIdleTimeoutMs=");
        sbA0k.append(this.quicIdleTimeoutMs);
        sbA0k.append(", quicKeepAliveTimeoutMs=");
        sbA0k.append(this.quicKeepAliveTimeoutMs);
        sbA0k.append(", quicKnobsJson=");
        sbA0k.append(this.quicKnobsJson);
        sbA0k.append(", quicUseMvfstMobile=");
        sbA0k.append(this.quicUseMvfstMobile);
        sbA0k.append(", requestInterceptorsOrder=");
        sbA0k.append(Arrays.toString(this.requestInterceptorsOrder));
        sbA0k.append(", responseInterceptorsOrder=");
        sbA0k.append(Arrays.toString(this.responseInterceptorsOrder));
        sbA0k.append(", retryDelayMaxMs=");
        sbA0k.append(this.retryDelayMaxMs);
        sbA0k.append(", retryDelayMinMs=");
        sbA0k.append(this.retryDelayMinMs);
        sbA0k.append(", retryOnTimeout=");
        sbA0k.append(this.retryOnTimeout);
        sbA0k.append(", transientErrorRetryLimit=");
        sbA0k.append(this.transientErrorRetryLimit);
        sbA0k.append(", trustSandboxCertificates=");
        sbA0k.append(this.trustSandboxCertificates);
        sbA0k.append(", useOSHttpStack=");
        sbA0k.append(this.useOSHttpStack);
        return C18P.A0o(sbA0k);
    }

    public TigonHttpClientConfig(String str, String[] strArr, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, boolean z7, int i2, boolean z8, String str2, int i3, int i4, String str3, boolean z9, String[] strArr2, String[] strArr3, int i5, int i6, boolean z10, int i7, boolean z11, boolean z12) {
        C18P.A1I(str, strArr);
        C24750yX.A0G(str2, 13);
        C24750yX.A0G(str3, 16);
        C24750yX.A0G(strArr2, 18);
        C24750yX.A0G(strArr3, 19);
        this.cacheDirectory = str;
        this.combinableResponseHeaders = strArr;
        this.disableCancellerForVideo = z;
        this.enableCertificateVerificationWithProofOfPossession = z2;
        this.enableMNSQPL = z3;
        this.fizzMobileEnabled = z4;
        this.forceHttp2 = z5;
        this.isRunningEndToEndTest = z6;
        this.mhrSampleWeight = i;
        this.mvfstUseHandshakeTimeout = z7;
        this.nonTransientErrorRetryLimit = i2;
        this.preferIPv6ForBothTCPAndQUIC = z8;
        this.proxyHostAndPortForE2ETest = str2;
        this.quicIdleTimeoutMs = i3;
        this.quicKeepAliveTimeoutMs = i4;
        this.quicKnobsJson = str3;
        this.quicUseMvfstMobile = z9;
        this.requestInterceptorsOrder = strArr2;
        this.responseInterceptorsOrder = strArr3;
        this.retryDelayMaxMs = i5;
        this.retryDelayMinMs = i6;
        this.retryOnTimeout = z10;
        this.transientErrorRetryLimit = i7;
        this.trustSandboxCertificates = z11;
        this.useOSHttpStack = z12;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TigonHttpClientConfig() {
        byte b = 0 == true ? 1 : 0;
        byte b2 = 0 == true ? 1 : 0;
        byte b3 = 0 == true ? 1 : 0;
        byte b4 = 0 == true ? 1 : 0;
        byte b5 = 0 == true ? 1 : 0;
        byte b6 = 0 == true ? 1 : 0;
        this(null, b, false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, b2, 0 == true ? 1 : 0, 0 == true ? 1 : 0, b3, 0 == true ? 1 : 0, b4, b5, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 33554431, b6);
    }
}
