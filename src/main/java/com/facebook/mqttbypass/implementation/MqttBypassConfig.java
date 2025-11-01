package com.facebook.mqttbypass.implementation;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.distribgw.client.DGWClient;
import com.facebook.xanalytics.XAnalyticsHolder;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class MqttBypassConfig extends C0JW {
    public final String accessToken;
    public final boolean appJobsEnabled;
    public final String appSpecificInfo;
    public final ScheduledExecutorService asyncExecutor;
    public final int authType;
    public final boolean blockConnectsInBackground;
    public final boolean blockConnectsUntilFirstPublish;
    public final long capabilities;
    public final boolean createDummySgT238231271;
    public final String deviceId;
    public final DGWClient dgwClient;
    public final boolean disableReconnectsInBackground;
    public final Set enabledPublishTopics;
    public final Set enabledSubscribeTopics;
    public final String familyDeviceId;
    public final int immediateRetryCount;
    public final int initialNetworkState;
    public final boolean isAppInBackground;
    public final int maxPendingPublishDurationInSeconds;
    public final int maxPendingPublishQueueSize;
    public final int reconnectTimeoutInSeconds;
    public String regionHint;
    public final boolean restartOnDrain;
    public final String sandboxOverride;
    public final String userAgent;
    public final String userId;
    public final XAnalyticsHolder xAnalyticsHolder;

    public MqttBypassConfig(String str, String str2, int i, String str3, String str4, String str5, long j, String str6, Set set, Set set2, DGWClient dGWClient, ScheduledExecutorService scheduledExecutorService, XAnalyticsHolder xAnalyticsHolder, String str7, boolean z, int i2, int i3, int i4, int i5, int i6, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str8, boolean z7) {
        C18P.A1I(str, str2);
        C18P.A1K(str3, str4);
        C18O.A1Q(str5, 6, set);
        C24750yX.A0G(set2, 10);
        C24750yX.A0G(dGWClient, 11);
        C24750yX.A0G(scheduledExecutorService, 12);
        C24750yX.A0G(xAnalyticsHolder, 13);
        C24750yX.A0G(str8, 26);
        this.userId = str;
        this.accessToken = str2;
        this.authType = i;
        this.userAgent = str3;
        this.deviceId = str4;
        this.familyDeviceId = str5;
        this.capabilities = j;
        this.regionHint = str6;
        this.enabledPublishTopics = set;
        this.enabledSubscribeTopics = set2;
        this.dgwClient = dGWClient;
        this.asyncExecutor = scheduledExecutorService;
        this.xAnalyticsHolder = xAnalyticsHolder;
        this.sandboxOverride = str7;
        this.restartOnDrain = z;
        this.immediateRetryCount = i2;
        this.reconnectTimeoutInSeconds = i3;
        this.maxPendingPublishQueueSize = i4;
        this.maxPendingPublishDurationInSeconds = i5;
        this.initialNetworkState = i6;
        this.isAppInBackground = z2;
        this.disableReconnectsInBackground = z3;
        this.appJobsEnabled = z4;
        this.blockConnectsInBackground = z5;
        this.blockConnectsUntilFirstPublish = z6;
        this.appSpecificInfo = str8;
        this.createDummySgT238231271 = z7;
    }

    public static /* synthetic */ MqttBypassConfig copy$default(MqttBypassConfig mqttBypassConfig, String str, String str2, int i, String str3, String str4, String str5, long j, String str6, Set set, Set set2, DGWClient dGWClient, ScheduledExecutorService scheduledExecutorService, XAnalyticsHolder xAnalyticsHolder, String str7, boolean z, int i2, int i3, int i4, int i5, int i6, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str8, boolean z7, int i7, Object obj) {
        String str9 = str;
        XAnalyticsHolder xAnalyticsHolder2 = xAnalyticsHolder;
        String str10 = str2;
        int i8 = i;
        String str11 = str3;
        String str12 = str4;
        String str13 = str5;
        long j2 = j;
        String str14 = str6;
        Set set3 = set;
        Set set4 = set2;
        DGWClient dGWClient2 = dGWClient;
        ScheduledExecutorService scheduledExecutorService2 = scheduledExecutorService;
        boolean z8 = z7;
        boolean z9 = z;
        int i9 = i2;
        boolean z10 = z6;
        int i10 = i3;
        String str15 = str7;
        int i11 = i4;
        int i12 = i5;
        boolean z11 = z5;
        int i13 = i6;
        boolean z12 = z3;
        boolean z13 = z4;
        boolean z14 = z2;
        String str16 = str8;
        if ((i7 & 1) != 0) {
            str9 = mqttBypassConfig.userId;
        }
        if ((i7 & 2) != 0) {
            str10 = mqttBypassConfig.accessToken;
        }
        if ((i7 & 4) != 0) {
            i8 = mqttBypassConfig.authType;
        }
        if ((i7 & 8) != 0) {
            str11 = mqttBypassConfig.userAgent;
        }
        if ((i7 & 16) != 0) {
            str12 = mqttBypassConfig.deviceId;
        }
        if ((i7 & 32) != 0) {
            str13 = mqttBypassConfig.familyDeviceId;
        }
        if ((i7 & 64) != 0) {
            j2 = mqttBypassConfig.capabilities;
        }
        if ((i7 & 128) != 0) {
            str14 = mqttBypassConfig.regionHint;
        }
        if ((i7 & 256) != 0) {
            set3 = mqttBypassConfig.enabledPublishTopics;
        }
        if ((i7 & 512) != 0) {
            set4 = mqttBypassConfig.enabledSubscribeTopics;
        }
        if ((i7 & 1024) != 0) {
            dGWClient2 = mqttBypassConfig.dgwClient;
        }
        if ((i7 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            scheduledExecutorService2 = mqttBypassConfig.asyncExecutor;
        }
        if ((i7 & 4096) != 0) {
            xAnalyticsHolder2 = mqttBypassConfig.xAnalyticsHolder;
        }
        if ((i7 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            str15 = mqttBypassConfig.sandboxOverride;
        }
        if ((i7 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
            z9 = mqttBypassConfig.restartOnDrain;
        }
        if ((i7 & Constants.LOAD_RESULT_PGO) != 0) {
            i9 = mqttBypassConfig.immediateRetryCount;
        }
        if ((i7 & 65536) != 0) {
            i10 = mqttBypassConfig.reconnectTimeoutInSeconds;
        }
        if ((i7 & 131072) != 0) {
            i11 = mqttBypassConfig.maxPendingPublishQueueSize;
        }
        if ((i7 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
            i12 = mqttBypassConfig.maxPendingPublishDurationInSeconds;
        }
        if ((i7 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0) {
            i13 = mqttBypassConfig.initialNetworkState;
        }
        if ((i7 & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0) {
            z14 = mqttBypassConfig.isAppInBackground;
        }
        if ((i7 & 2097152) != 0) {
            z12 = mqttBypassConfig.disableReconnectsInBackground;
        }
        if ((i7 & 4194304) != 0) {
            z13 = mqttBypassConfig.appJobsEnabled;
        }
        if ((i7 & DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) != 0) {
            z11 = mqttBypassConfig.blockConnectsInBackground;
        }
        if ((i7 & EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING) != 0) {
            z10 = mqttBypassConfig.blockConnectsUntilFirstPublish;
        }
        if ((i7 & 33554432) != 0) {
            str16 = mqttBypassConfig.appSpecificInfo;
        }
        if ((i7 & 67108864) != 0) {
            z8 = mqttBypassConfig.createDummySgT238231271;
        }
        boolean z15 = z13;
        boolean z16 = z11;
        boolean z17 = z10;
        String str17 = str16;
        boolean z18 = z8;
        return mqttBypassConfig.copy(str9, str10, i8, str11, str12, str13, j2, str14, set3, set4, dGWClient2, scheduledExecutorService2, xAnalyticsHolder2, str15, z9, i9, i10, i11, i12, i13, z14, z12, z15, z16, z17, str17, z18);
    }

    public final String component1() {
        return this.userId;
    }

    public final Set component10() {
        return this.enabledSubscribeTopics;
    }

    public final DGWClient component11() {
        return this.dgwClient;
    }

    public final ScheduledExecutorService component12() {
        return this.asyncExecutor;
    }

    public final XAnalyticsHolder component13() {
        return this.xAnalyticsHolder;
    }

    public final String component14() {
        return this.sandboxOverride;
    }

    public final boolean component15() {
        return this.restartOnDrain;
    }

    public final int component16() {
        return this.immediateRetryCount;
    }

    public final int component17() {
        return this.reconnectTimeoutInSeconds;
    }

    public final int component18() {
        return this.maxPendingPublishQueueSize;
    }

    public final int component19() {
        return this.maxPendingPublishDurationInSeconds;
    }

    public final String component2() {
        return this.accessToken;
    }

    public final int component20() {
        return this.initialNetworkState;
    }

    public final boolean component21() {
        return this.isAppInBackground;
    }

    public final boolean component22() {
        return this.disableReconnectsInBackground;
    }

    public final boolean component23() {
        return this.appJobsEnabled;
    }

    public final boolean component24() {
        return this.blockConnectsInBackground;
    }

    public final boolean component25() {
        return this.blockConnectsUntilFirstPublish;
    }

    public final String component26() {
        return this.appSpecificInfo;
    }

    public final boolean component27() {
        return this.createDummySgT238231271;
    }

    public final int component3() {
        return this.authType;
    }

    public final String component4() {
        return this.userAgent;
    }

    public final String component5() {
        return this.deviceId;
    }

    public final String component6() {
        return this.familyDeviceId;
    }

    public final long component7() {
        return this.capabilities;
    }

    public final String component8() {
        return this.regionHint;
    }

    public final Set component9() {
        return this.enabledPublishTopics;
    }

    public final MqttBypassConfig copy(String str, String str2, int i, String str3, String str4, String str5, long j, String str6, Set set, Set set2, DGWClient dGWClient, ScheduledExecutorService scheduledExecutorService, XAnalyticsHolder xAnalyticsHolder, String str7, boolean z, int i2, int i3, int i4, int i5, int i6, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str8, boolean z7) {
        C24750yX.A0I(str, str2);
        C24750yX.A0G(str3, 3);
        C18P.A1K(str4, str5);
        C18O.A1Q(set, 8, set2);
        C24750yX.A0G(dGWClient, 10);
        C24750yX.A0G(scheduledExecutorService, 11);
        C24750yX.A0G(xAnalyticsHolder, 12);
        C24750yX.A0G(str8, 25);
        return new MqttBypassConfig(str, str2, i, str3, str4, str5, j, str6, set, set2, dGWClient, scheduledExecutorService, xAnalyticsHolder, str7, z, i2, i3, i4, i5, i6, z2, z3, z4, z5, z6, str8, z7);
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final boolean getAppJobsEnabled() {
        return this.appJobsEnabled;
    }

    public final String getAppSpecificInfo() {
        return this.appSpecificInfo;
    }

    public final ScheduledExecutorService getAsyncExecutor() {
        return this.asyncExecutor;
    }

    public final int getAuthType() {
        return this.authType;
    }

    public final boolean getBlockConnectsInBackground() {
        return this.blockConnectsInBackground;
    }

    public final boolean getBlockConnectsUntilFirstPublish() {
        return this.blockConnectsUntilFirstPublish;
    }

    public final long getCapabilities() {
        return this.capabilities;
    }

    public final boolean getCreateDummySgT238231271() {
        return this.createDummySgT238231271;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final DGWClient getDgwClient() {
        return this.dgwClient;
    }

    public final boolean getDisableReconnectsInBackground() {
        return this.disableReconnectsInBackground;
    }

    public final Set getEnabledPublishTopics() {
        return this.enabledPublishTopics;
    }

    public final Set getEnabledSubscribeTopics() {
        return this.enabledSubscribeTopics;
    }

    public final String getFamilyDeviceId() {
        return this.familyDeviceId;
    }

    public final int getImmediateRetryCount() {
        return this.immediateRetryCount;
    }

    public final int getInitialNetworkState() {
        return this.initialNetworkState;
    }

    public final int getMaxPendingPublishDurationInSeconds() {
        return this.maxPendingPublishDurationInSeconds;
    }

    public final int getMaxPendingPublishQueueSize() {
        return this.maxPendingPublishQueueSize;
    }

    public final int getReconnectTimeoutInSeconds() {
        return this.reconnectTimeoutInSeconds;
    }

    public final String getRegionHint() {
        return this.regionHint;
    }

    public final boolean getRestartOnDrain() {
        return this.restartOnDrain;
    }

    public final String getSandboxOverride() {
        return this.sandboxOverride;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final XAnalyticsHolder getXAnalyticsHolder() {
        return this.xAnalyticsHolder;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public final boolean isAppInBackground() {
        return this.isAppInBackground;
    }

    public final void setRegionHint(String str) {
        this.regionHint = str;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MqttBypassConfig user:");
        sbA0k.append(this.userId);
        sbA0k.append(", agent:");
        sbA0k.append(this.userAgent);
        sbA0k.append(", deviceId:");
        sbA0k.append(this.deviceId);
        sbA0k.append(", familyDeviceId:");
        sbA0k.append(this.familyDeviceId);
        sbA0k.append("capabilities:");
        sbA0k.append(this.capabilities);
        sbA0k.append(", regionHint:");
        sbA0k.append(this.regionHint);
        sbA0k.append(", enabledPublishTopics:");
        sbA0k.append(this.enabledPublishTopics);
        sbA0k.append(", enabledSubscribeTopics:");
        sbA0k.append(this.enabledSubscribeTopics);
        sbA0k.append(", restartOnDrain:");
        sbA0k.append(this.restartOnDrain);
        sbA0k.append(", immediateRetryCount:");
        sbA0k.append(this.immediateRetryCount);
        sbA0k.append(", reconnectTimeoutInSeconds:");
        sbA0k.append(this.reconnectTimeoutInSeconds);
        sbA0k.append("maxPendingPublishQueueSize:");
        sbA0k.append(this.maxPendingPublishQueueSize);
        sbA0k.append(", maxPendingPublishDurationInSeconds:");
        sbA0k.append(this.maxPendingPublishDurationInSeconds);
        sbA0k.append(", initialNetworkState:");
        sbA0k.append(this.initialNetworkState);
        sbA0k.append(", isAppInBackground:");
        sbA0k.append(this.isAppInBackground);
        sbA0k.append(", disableReconnectsInBackground:");
        sbA0k.append(this.disableReconnectsInBackground);
        sbA0k.append(", appJobsEnabled:");
        sbA0k.append(this.appJobsEnabled);
        sbA0k.append(", blockConnectsInBackground:");
        sbA0k.append(this.blockConnectsInBackground);
        sbA0k.append(", blockConnectsUntilFirstPublish:");
        sbA0k.append(this.blockConnectsUntilFirstPublish);
        sbA0k.append(", appSpecificInfo: ");
        sbA0k.append(this.appSpecificInfo);
        sbA0k.append(", createDummySgT238231271: ");
        sbA0k.append(this.createDummySgT238231271);
        return sbA0k.toString();
    }
}
