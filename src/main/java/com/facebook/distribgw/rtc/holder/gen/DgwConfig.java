package com.facebook.distribgw.rtc.holder.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C44895LAt;
import p000X.InterfaceC881448s;

/* loaded from: classes9.dex */
public class DgwConfig {
    public static InterfaceC881448s CONVERTER = new C44895LAt(1);
    public static long sMcfTypeId;
    public final Integer closeConnectionThrottlingMs;
    public final Boolean enableEarlyData;
    public final Boolean enablePendingStreamTimeout;
    public final Boolean enableServiceLevelRetry;
    public final Boolean enableStreamCreationForLiveAi;
    public final Boolean enableStreamCreationForMetaAiRealtime;
    public final DgwLoggerConfig loggerConfig;
    public final Integer maxMessagesToBuffer;
    public final Integer maxReconnectDelayDuringDrainingMs;
    public final Integer maxStreamGroupConnectRetries;
    public final Integer maxStreamRetries;
    public final Integer messageTtlMs;
    public final Boolean paceStreamGroupRetrying;
    public final Integer sendTimeoutS;
    public final Boolean stopRetryingOnAuthFailure;
    public final Integer streamGroupCreationTimeoutS;
    public final Integer streamGroupPacingIntervalS;
    public final Integer streamGroupThrottlingIntervalMs;
    public final Boolean useExecutorForSgCallbacks;
    public final Boolean usePersistTransport;
    public final Boolean useReferenceInStreamCoordinator;
    public final Boolean useSingleStreamForAllUsecases;

    public DgwConfig(Integer num, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, DgwLoggerConfig dgwLoggerConfig, Integer num2, Integer num3, Boolean bool5, Integer num4, Integer num5, Integer num6, Boolean bool6, Boolean bool7, Integer num7, Boolean bool8, Boolean bool9, Integer num8, Boolean bool10, Integer num9, Integer num10, Boolean bool11) {
        this.streamGroupCreationTimeoutS = num;
        this.usePersistTransport = bool;
        this.enableEarlyData = bool2;
        this.stopRetryingOnAuthFailure = bool3;
        this.useReferenceInStreamCoordinator = bool4;
        this.loggerConfig = dgwLoggerConfig;
        this.closeConnectionThrottlingMs = num2;
        this.sendTimeoutS = num3;
        this.enableServiceLevelRetry = bool5;
        this.messageTtlMs = num4;
        this.maxMessagesToBuffer = num5;
        this.maxStreamGroupConnectRetries = num6;
        this.enableStreamCreationForMetaAiRealtime = bool6;
        this.enableStreamCreationForLiveAi = bool7;
        this.maxReconnectDelayDuringDrainingMs = num7;
        this.useExecutorForSgCallbacks = bool8;
        this.enablePendingStreamTimeout = bool9;
        this.maxStreamRetries = num8;
        this.paceStreamGroupRetrying = bool10;
        this.streamGroupPacingIntervalS = num9;
        this.streamGroupThrottlingIntervalMs = num10;
        this.useSingleStreamForAllUsecases = bool11;
    }

    public static native DgwConfig createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DgwConfig) {
                DgwConfig dgwConfig = (DgwConfig) obj;
                Integer num = this.streamGroupCreationTimeoutS;
                Integer num2 = dgwConfig.streamGroupCreationTimeoutS;
                if (num != null ? num.equals(num2) : num2 == null) {
                    Boolean bool = this.usePersistTransport;
                    Boolean bool2 = dgwConfig.usePersistTransport;
                    if (bool == null) {
                        if (bool2 != null) {
                            return false;
                        }
                    } else if (bool.equals(bool2)) {
                    }
                    Boolean bool3 = this.enableEarlyData;
                    Boolean bool4 = dgwConfig.enableEarlyData;
                    if (bool3 == null) {
                        if (bool4 != null) {
                            return false;
                        }
                    } else if (bool3.equals(bool4)) {
                    }
                    Boolean bool5 = this.stopRetryingOnAuthFailure;
                    Boolean bool6 = dgwConfig.stopRetryingOnAuthFailure;
                    if (bool5 == null) {
                        if (bool6 != null) {
                            return false;
                        }
                    } else if (bool5.equals(bool6)) {
                    }
                    Boolean bool7 = this.useReferenceInStreamCoordinator;
                    Boolean bool8 = dgwConfig.useReferenceInStreamCoordinator;
                    if (bool7 == null) {
                        if (bool8 != null) {
                            return false;
                        }
                    } else if (bool7.equals(bool8)) {
                    }
                    DgwLoggerConfig dgwLoggerConfig = this.loggerConfig;
                    DgwLoggerConfig dgwLoggerConfig2 = dgwConfig.loggerConfig;
                    if (dgwLoggerConfig == null) {
                        if (dgwLoggerConfig2 != null) {
                            return false;
                        }
                    } else if (dgwLoggerConfig.equals(dgwLoggerConfig2)) {
                    }
                    Integer num3 = this.closeConnectionThrottlingMs;
                    Integer num4 = dgwConfig.closeConnectionThrottlingMs;
                    if (num3 == null) {
                        if (num4 != null) {
                            return false;
                        }
                    } else if (num3.equals(num4)) {
                    }
                    Integer num5 = this.sendTimeoutS;
                    Integer num6 = dgwConfig.sendTimeoutS;
                    if (num5 == null) {
                        if (num6 != null) {
                            return false;
                        }
                    } else if (num5.equals(num6)) {
                    }
                    Boolean bool9 = this.enableServiceLevelRetry;
                    Boolean bool10 = dgwConfig.enableServiceLevelRetry;
                    if (bool9 == null) {
                        if (bool10 != null) {
                            return false;
                        }
                    } else if (bool9.equals(bool10)) {
                    }
                    Integer num7 = this.messageTtlMs;
                    Integer num8 = dgwConfig.messageTtlMs;
                    if (num7 == null) {
                        if (num8 != null) {
                            return false;
                        }
                    } else if (num7.equals(num8)) {
                    }
                    Integer num9 = this.maxMessagesToBuffer;
                    Integer num10 = dgwConfig.maxMessagesToBuffer;
                    if (num9 == null) {
                        if (num10 != null) {
                            return false;
                        }
                    } else if (num9.equals(num10)) {
                    }
                    Integer num11 = this.maxStreamGroupConnectRetries;
                    Integer num12 = dgwConfig.maxStreamGroupConnectRetries;
                    if (num11 == null) {
                        if (num12 != null) {
                            return false;
                        }
                    } else if (num11.equals(num12)) {
                    }
                    Boolean bool11 = this.enableStreamCreationForMetaAiRealtime;
                    Boolean bool12 = dgwConfig.enableStreamCreationForMetaAiRealtime;
                    if (bool11 == null) {
                        if (bool12 != null) {
                            return false;
                        }
                    } else if (bool11.equals(bool12)) {
                    }
                    Boolean bool13 = this.enableStreamCreationForLiveAi;
                    Boolean bool14 = dgwConfig.enableStreamCreationForLiveAi;
                    if (bool13 == null) {
                        if (bool14 != null) {
                            return false;
                        }
                    } else if (bool13.equals(bool14)) {
                    }
                    Integer num13 = this.maxReconnectDelayDuringDrainingMs;
                    Integer num14 = dgwConfig.maxReconnectDelayDuringDrainingMs;
                    if (num13 == null) {
                        if (num14 != null) {
                            return false;
                        }
                    } else if (num13.equals(num14)) {
                    }
                    Boolean bool15 = this.useExecutorForSgCallbacks;
                    Boolean bool16 = dgwConfig.useExecutorForSgCallbacks;
                    if (bool15 == null) {
                        if (bool16 != null) {
                            return false;
                        }
                    } else if (bool15.equals(bool16)) {
                    }
                    Boolean bool17 = this.enablePendingStreamTimeout;
                    Boolean bool18 = dgwConfig.enablePendingStreamTimeout;
                    if (bool17 == null) {
                        if (bool18 != null) {
                            return false;
                        }
                    } else if (bool17.equals(bool18)) {
                    }
                    Integer num15 = this.maxStreamRetries;
                    Integer num16 = dgwConfig.maxStreamRetries;
                    if (num15 == null) {
                        if (num16 != null) {
                            return false;
                        }
                    } else if (num15.equals(num16)) {
                    }
                    Boolean bool19 = this.paceStreamGroupRetrying;
                    Boolean bool20 = dgwConfig.paceStreamGroupRetrying;
                    if (bool19 == null) {
                        if (bool20 != null) {
                            return false;
                        }
                    } else if (bool19.equals(bool20)) {
                    }
                    Integer num17 = this.streamGroupPacingIntervalS;
                    Integer num18 = dgwConfig.streamGroupPacingIntervalS;
                    if (num17 == null) {
                        if (num18 != null) {
                            return false;
                        }
                    } else if (num17.equals(num18)) {
                    }
                    Integer num19 = this.streamGroupThrottlingIntervalMs;
                    Integer num20 = dgwConfig.streamGroupThrottlingIntervalMs;
                    if (num19 == null) {
                        if (num20 != null) {
                            return false;
                        }
                    } else if (num19.equals(num20)) {
                    }
                    Boolean bool21 = this.useSingleStreamForAllUsecases;
                    Boolean bool22 = dgwConfig.useSingleStreamForAllUsecases;
                    if (bool21 == null) {
                        if (bool22 != null) {
                            return false;
                        }
                    } else if (bool21.equals(bool22)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((527 + AnonymousClass001.A00(this.streamGroupCreationTimeoutS)) * 31) + AnonymousClass001.A00(this.usePersistTransport)) * 31) + AnonymousClass001.A00(this.enableEarlyData)) * 31) + AnonymousClass001.A00(this.stopRetryingOnAuthFailure)) * 31) + AnonymousClass001.A00(this.useReferenceInStreamCoordinator)) * 31) + AnonymousClass001.A00(this.loggerConfig)) * 31) + AnonymousClass001.A00(this.closeConnectionThrottlingMs)) * 31) + AnonymousClass001.A00(this.sendTimeoutS)) * 31) + AnonymousClass001.A00(this.enableServiceLevelRetry)) * 31) + AnonymousClass001.A00(this.messageTtlMs)) * 31) + AnonymousClass001.A00(this.maxMessagesToBuffer)) * 31) + AnonymousClass001.A00(this.maxStreamGroupConnectRetries)) * 31) + AnonymousClass001.A00(this.enableStreamCreationForMetaAiRealtime)) * 31) + AnonymousClass001.A00(this.enableStreamCreationForLiveAi)) * 31) + AnonymousClass001.A00(this.maxReconnectDelayDuringDrainingMs)) * 31) + AnonymousClass001.A00(this.useExecutorForSgCallbacks)) * 31) + AnonymousClass001.A00(this.enablePendingStreamTimeout)) * 31) + AnonymousClass001.A00(this.maxStreamRetries)) * 31) + AnonymousClass001.A00(this.paceStreamGroupRetrying)) * 31) + AnonymousClass001.A00(this.streamGroupPacingIntervalS)) * 31) + AnonymousClass001.A00(this.streamGroupThrottlingIntervalMs)) * 31) + AbstractC93734aB.A02(this.useSingleStreamForAllUsecases);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DgwConfig{streamGroupCreationTimeoutS=");
        sbA0k.append(this.streamGroupCreationTimeoutS);
        sbA0k.append(",usePersistTransport=");
        sbA0k.append(this.usePersistTransport);
        sbA0k.append(",enableEarlyData=");
        sbA0k.append(this.enableEarlyData);
        sbA0k.append(",stopRetryingOnAuthFailure=");
        sbA0k.append(this.stopRetryingOnAuthFailure);
        sbA0k.append(",useReferenceInStreamCoordinator=");
        sbA0k.append(this.useReferenceInStreamCoordinator);
        sbA0k.append(",loggerConfig=");
        sbA0k.append(this.loggerConfig);
        sbA0k.append(",closeConnectionThrottlingMs=");
        sbA0k.append(this.closeConnectionThrottlingMs);
        sbA0k.append(",sendTimeoutS=");
        sbA0k.append(this.sendTimeoutS);
        sbA0k.append(",enableServiceLevelRetry=");
        sbA0k.append(this.enableServiceLevelRetry);
        sbA0k.append(",messageTtlMs=");
        sbA0k.append(this.messageTtlMs);
        sbA0k.append(",maxMessagesToBuffer=");
        sbA0k.append(this.maxMessagesToBuffer);
        sbA0k.append(",maxStreamGroupConnectRetries=");
        sbA0k.append(this.maxStreamGroupConnectRetries);
        sbA0k.append(",enableStreamCreationForMetaAiRealtime=");
        sbA0k.append(this.enableStreamCreationForMetaAiRealtime);
        sbA0k.append(",enableStreamCreationForLiveAi=");
        sbA0k.append(this.enableStreamCreationForLiveAi);
        sbA0k.append(",maxReconnectDelayDuringDrainingMs=");
        sbA0k.append(this.maxReconnectDelayDuringDrainingMs);
        sbA0k.append(",useExecutorForSgCallbacks=");
        sbA0k.append(this.useExecutorForSgCallbacks);
        sbA0k.append(",enablePendingStreamTimeout=");
        sbA0k.append(this.enablePendingStreamTimeout);
        sbA0k.append(",maxStreamRetries=");
        sbA0k.append(this.maxStreamRetries);
        sbA0k.append(",paceStreamGroupRetrying=");
        sbA0k.append(this.paceStreamGroupRetrying);
        sbA0k.append(",streamGroupPacingIntervalS=");
        sbA0k.append(this.streamGroupPacingIntervalS);
        sbA0k.append(",streamGroupThrottlingIntervalMs=");
        sbA0k.append(this.streamGroupThrottlingIntervalMs);
        sbA0k.append(",useSingleStreamForAllUsecases=");
        return AbstractC165637oT.A0v(this.useSingleStreamForAllUsecases, sbA0k);
    }
}
