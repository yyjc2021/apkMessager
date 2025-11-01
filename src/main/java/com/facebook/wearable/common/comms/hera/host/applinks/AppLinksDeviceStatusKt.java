package com.facebook.wearable.common.comms.hera.host.applinks;

import p000X.AbstractC57230SjH;
import p000X.C18M;
import p000X.C24750yX;
import p000X.ST3;
import p000X.ST4;
import p000X.ST5;
import p000X.ST6;
import p000X.ST7;
import p000X.ST8;
import p000X.ST9;
import p000X.STA;
import p000X.STB;
import p000X.STC;
import p000X.STD;
import p000X.STE;
import p000X.STF;
import p000X.STG;
import p000X.STH;
import p000X.STI;
import p000X.STJ;
import p000X.STK;
import p000X.STL;
import p000X.STM;
import p000X.STN;
import p000X.STO;

/* loaded from: classes11.dex */
public abstract class AppLinksDeviceStatusKt {
    public static final String getDisplayName(AbstractC57230SjH abstractC57230SjH) {
        C24750yX.A0G(abstractC57230SjH, 0);
        return abstractC57230SjH.equals(ST3.A00) ? "Connected" : abstractC57230SjH.equals(ST4.A00) ? "Connecting" : abstractC57230SjH.equals(ST5.A00) ? C18M.A00(62) : abstractC57230SjH.equals(STK.A00) ? "Unpaired" : abstractC57230SjH.equals(ST7.A00) ? "GlassesHingeOpen" : abstractC57230SjH.equals(ST6.A00) ? "GlassesHingeClosed" : abstractC57230SjH.equals(STE.A00) ? "InDeepSleep" : abstractC57230SjH.equals(STG.A00) ? "OutOfDeepSleep" : abstractC57230SjH.equals(STH.A00) ? "StreamingActive" : abstractC57230SjH.equals(STI.A00) ? "StreamingInactive" : abstractC57230SjH.equals(ST8.A00) ? "GlassesPeakPowerNormal" : abstractC57230SjH.equals(STA.A00) ? "GlassesPeakPowerThrottleLevel1" : abstractC57230SjH.equals(STB.A00) ? "GlassesPeakPowerThrottleLevel2" : abstractC57230SjH.equals(STC.A00) ? "GlassesPeakPowerThrottleLevel3" : abstractC57230SjH.equals(ST9.A00) ? "GlassesPeakPowerShutdown" : abstractC57230SjH.equals(STD.A00) ? "GlassesPeakPowerUnknown" : abstractC57230SjH.equals(STF.A00) ? "Mounted" : abstractC57230SjH.equals(STJ.A00) ? "Unmounted" : abstractC57230SjH.equals(STO.A00) ? "VideoCallingWifiDirectPeakPowerThrottlingLevelUnknown" : abstractC57230SjH.equals(STM.A00) ? "VideoCallingWifiDirectPeakPowerThrottlingLevelNone" : abstractC57230SjH.equals(STL.A00) ? "VideoCallingWifiDirectPeakPowerThrottlingLevelCritical" : abstractC57230SjH.equals(STN.A00) ? "VideoCallingWifiDirectPeakPowerThrottlingLevelTermination" : "Unknown";
    }
}
