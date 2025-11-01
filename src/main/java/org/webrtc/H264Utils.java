package org.webrtc;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.HashMap;
import java.util.Map;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class H264Utils {
    public static VideoCodecInfo A00;
    public static VideoCodecInfo A01;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(VideoCodecInfo.H264_FMTP_LEVEL_ASYMMETRY_ALLOWED, ConstantsKt.CAMERA_ID_BACK);
        mapA0w.put(VideoCodecInfo.H264_FMTP_PACKETIZATION_MODE, ConstantsKt.CAMERA_ID_BACK);
        mapA0w.put(VideoCodecInfo.H264_FMTP_PROFILE_LEVEL_ID, VideoCodecInfo.H264_CONSTRAINED_BASELINE_3_1);
        A00 = new VideoCodecInfo("H264", mapA0w);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        mapA0w2.put(VideoCodecInfo.H264_FMTP_LEVEL_ASYMMETRY_ALLOWED, ConstantsKt.CAMERA_ID_BACK);
        mapA0w2.put(VideoCodecInfo.H264_FMTP_PACKETIZATION_MODE, ConstantsKt.CAMERA_ID_BACK);
        mapA0w2.put(VideoCodecInfo.H264_FMTP_PROFILE_LEVEL_ID, VideoCodecInfo.H264_CONSTRAINED_HIGH_3_1);
        A01 = new VideoCodecInfo("H264", mapA0w2);
    }

    public static native boolean nativeIsSameH264Profile(Map map, Map map2);
}
