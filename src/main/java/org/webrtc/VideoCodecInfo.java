package org.webrtc;

import java.util.Locale;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class VideoCodecInfo {
    public static final String H264_CONSTRAINED_BASELINE_3_1 = "42e01f";
    public static final String H264_CONSTRAINED_HIGH_3_1 = "640c1f";
    public static final String H264_CONSTRAINED_HIGH_4_1 = "640c29";
    public static final String H264_FMTP_LEVEL_ASYMMETRY_ALLOWED = "level-asymmetry-allowed";
    public static final String H264_FMTP_PACKETIZATION_MODE = "packetization-mode";
    public static final String H264_FMTP_PROFILE_LEVEL_ID = "profile-level-id";
    public static final String H264_LEVEL_3_1 = "1f";
    public static final String H264_LEVEL_4_1 = "29";
    public static final String H264_PROFILE_CONSTRAINED_BASELINE = "42e0";
    public static final String H264_PROFILE_CONSTRAINED_HIGH = "640c";
    public final String name;
    public final Map params;

    @Deprecated
    public final int payload;

    public VideoCodecInfo(String str, Map map) {
        this.payload = 0;
        this.name = str;
        this.params = map;
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof VideoCodecInfo) {
                    VideoCodecInfo videoCodecInfo = (VideoCodecInfo) obj;
                    if (!this.name.equalsIgnoreCase(videoCodecInfo.name) || !this.params.equals(videoCodecInfo.params)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public String getName() {
        return this.name;
    }

    public Map getParams() {
        return this.params;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.name.toUpperCase(Locale.ROOT), this.params);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoCodec{");
        sbA0k.append(this.name);
        sbA0k.append(" ");
        return AbstractC165637oT.A0v(this.params, sbA0k);
    }

    @Deprecated
    public VideoCodecInfo(int i, String str, Map map) {
        this.payload = i;
        this.name = str;
        this.params = map;
    }
}
