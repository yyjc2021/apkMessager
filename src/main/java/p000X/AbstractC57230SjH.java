package p000X;

/* renamed from: X.SjH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57230SjH {
    public String toString() {
        if (this instanceof ST3) {
            return "Connected";
        }
        if (this instanceof ST4) {
            return "Connecting";
        }
        if (this instanceof ST5) {
            return C18M.A00(62);
        }
        if (this instanceof STK) {
            return "Unpaired";
        }
        if (this instanceof ST7) {
            return "GlassesHingeOpen";
        }
        if (this instanceof ST6) {
            return "GlassesHingeClosed";
        }
        if (this instanceof STE) {
            return "InDeepSleep";
        }
        if (this instanceof STG) {
            return "OutOfDeepSleep";
        }
        if (this instanceof STH) {
            return "StreamingActive";
        }
        if (this instanceof STI) {
            return "StreamingInactive";
        }
        if (this instanceof ST8) {
            return "GlassesPeakPowerNormal";
        }
        if (this instanceof STA) {
            return "GlassesPeakPowerThrottleLevel1";
        }
        if (this instanceof STB) {
            return "GlassesPeakPowerThrottleLevel2";
        }
        if (this instanceof STC) {
            return "GlassesPeakPowerThrottleLevel3";
        }
        if (this instanceof ST9) {
            return "GlassesPeakPowerShutdown";
        }
        if (this instanceof STD) {
            return "GlassesPeakPowerUnknown";
        }
        if (this instanceof STF) {
            return "Mounted";
        }
        if (this instanceof STJ) {
            return "Unmounted";
        }
        if (this instanceof STO) {
            return "VideoCallingWifiDirectPeakPowerThrottlingLevelUnknown";
        }
        if (this instanceof STM) {
            return "VideoCallingWifiDirectPeakPowerThrottlingLevelNone";
        }
        if (this instanceof STL) {
            return "VideoCallingWifiDirectPeakPowerThrottlingLevelCritical";
        }
        if (this instanceof STN) {
            return "VideoCallingWifiDirectPeakPowerThrottlingLevelTermination";
        }
        throw C18N.A16();
    }
}
