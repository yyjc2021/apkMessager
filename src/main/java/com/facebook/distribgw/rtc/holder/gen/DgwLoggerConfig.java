package com.facebook.distribgw.rtc.holder.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C44895LAt;
import p000X.InterfaceC881448s;

/* loaded from: classes9.dex */
public class DgwLoggerConfig {
    public static InterfaceC881448s CONVERTER = new C44895LAt(2);
    public static long sMcfTypeId;
    public final Boolean enabled;
    public final Integer eventStreamLifecycleSampleRate;
    public final Integer maxProbeCount;
    public final Integer maxTracedStreamPerTrace;
    public final Boolean networkProbingUseDgwPing;
    public final Integer probeOnNthSgFailures;
    public final Integer streamGroupTransportSampleRate;
    public final Integer traceIntervalS;
    public final Boolean useHybridQpl;

    public DgwLoggerConfig(Boolean bool, Integer num, Integer num2, Boolean bool2, Integer num3, Boolean bool3, Integer num4, Integer num5, Integer num6) {
        this.enabled = bool;
        this.traceIntervalS = num;
        this.probeOnNthSgFailures = num2;
        this.networkProbingUseDgwPing = bool2;
        this.maxProbeCount = num3;
        this.useHybridQpl = bool3;
        this.eventStreamLifecycleSampleRate = num4;
        this.streamGroupTransportSampleRate = num5;
        this.maxTracedStreamPerTrace = num6;
    }

    public static native DgwLoggerConfig createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DgwLoggerConfig) {
                DgwLoggerConfig dgwLoggerConfig = (DgwLoggerConfig) obj;
                Boolean bool = this.enabled;
                Boolean bool2 = dgwLoggerConfig.enabled;
                if (bool != null ? bool.equals(bool2) : bool2 == null) {
                    Integer num = this.traceIntervalS;
                    Integer num2 = dgwLoggerConfig.traceIntervalS;
                    if (num == null) {
                        if (num2 != null) {
                            return false;
                        }
                    } else if (num.equals(num2)) {
                    }
                    Integer num3 = this.probeOnNthSgFailures;
                    Integer num4 = dgwLoggerConfig.probeOnNthSgFailures;
                    if (num3 == null) {
                        if (num4 != null) {
                            return false;
                        }
                    } else if (num3.equals(num4)) {
                    }
                    Boolean bool3 = this.networkProbingUseDgwPing;
                    Boolean bool4 = dgwLoggerConfig.networkProbingUseDgwPing;
                    if (bool3 == null) {
                        if (bool4 != null) {
                            return false;
                        }
                    } else if (bool3.equals(bool4)) {
                    }
                    Integer num5 = this.maxProbeCount;
                    Integer num6 = dgwLoggerConfig.maxProbeCount;
                    if (num5 == null) {
                        if (num6 != null) {
                            return false;
                        }
                    } else if (num5.equals(num6)) {
                    }
                    Boolean bool5 = this.useHybridQpl;
                    Boolean bool6 = dgwLoggerConfig.useHybridQpl;
                    if (bool5 == null) {
                        if (bool6 != null) {
                            return false;
                        }
                    } else if (bool5.equals(bool6)) {
                    }
                    Integer num7 = this.eventStreamLifecycleSampleRate;
                    Integer num8 = dgwLoggerConfig.eventStreamLifecycleSampleRate;
                    if (num7 == null) {
                        if (num8 != null) {
                            return false;
                        }
                    } else if (num7.equals(num8)) {
                    }
                    Integer num9 = this.streamGroupTransportSampleRate;
                    Integer num10 = dgwLoggerConfig.streamGroupTransportSampleRate;
                    if (num9 == null) {
                        if (num10 != null) {
                            return false;
                        }
                    } else if (num9.equals(num10)) {
                    }
                    Integer num11 = this.maxTracedStreamPerTrace;
                    Integer num12 = dgwLoggerConfig.maxTracedStreamPerTrace;
                    if (num11 == null) {
                        if (num12 != null) {
                            return false;
                        }
                    } else if (num11.equals(num12)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((527 + AnonymousClass001.A00(this.enabled)) * 31) + AnonymousClass001.A00(this.traceIntervalS)) * 31) + AnonymousClass001.A00(this.probeOnNthSgFailures)) * 31) + AnonymousClass001.A00(this.networkProbingUseDgwPing)) * 31) + AnonymousClass001.A00(this.maxProbeCount)) * 31) + AnonymousClass001.A00(this.useHybridQpl)) * 31) + AnonymousClass001.A00(this.eventStreamLifecycleSampleRate)) * 31) + AnonymousClass001.A00(this.streamGroupTransportSampleRate)) * 31) + AbstractC93734aB.A02(this.maxTracedStreamPerTrace);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DgwLoggerConfig{enabled=");
        sbA0k.append(this.enabled);
        sbA0k.append(",traceIntervalS=");
        sbA0k.append(this.traceIntervalS);
        sbA0k.append(",probeOnNthSgFailures=");
        sbA0k.append(this.probeOnNthSgFailures);
        sbA0k.append(",networkProbingUseDgwPing=");
        sbA0k.append(this.networkProbingUseDgwPing);
        sbA0k.append(",maxProbeCount=");
        sbA0k.append(this.maxProbeCount);
        sbA0k.append(",useHybridQpl=");
        sbA0k.append(this.useHybridQpl);
        sbA0k.append(",eventStreamLifecycleSampleRate=");
        sbA0k.append(this.eventStreamLifecycleSampleRate);
        sbA0k.append(",streamGroupTransportSampleRate=");
        sbA0k.append(this.streamGroupTransportSampleRate);
        sbA0k.append(",maxTracedStreamPerTrace=");
        return AbstractC165637oT.A0v(this.maxTracedStreamPerTrace, sbA0k);
    }
}
