package com.facebook.rtcactivity.interfaces;

/* loaded from: classes5.dex */
public enum RtcActivityCancelReason {
    UNKNOWN,
    VIDEO_OFF,
    INTERACTIVE_EFFECT_OFF;

    public static RtcActivityCancelReason convertFromString(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 0) {
            if (iHashCode != 15018814) {
                if (iHashCode == 1333279659 && str.equals("video_off")) {
                    return VIDEO_OFF;
                }
            } else if (str.equals("interactive_effect_off")) {
                return INTERACTIVE_EFFECT_OFF;
            }
        }
        return UNKNOWN;
    }
}
