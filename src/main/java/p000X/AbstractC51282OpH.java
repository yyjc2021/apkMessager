package p000X;

import android.media.MediaCodecInfo;
import android.os.Build;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.HashMap;
import org.webrtc.VideoCodecInfo;
import org.webrtc.legacy.MediaCodecVideoDecoder;

/* renamed from: X.OpH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51282OpH {
    public static final String[] A01 = {"OMX.google.", "OMX.SEC.", "c2.android"};
    public static final int[] A00 = {19, 21, 2141391872, MediaCodecVideoDecoder.COLOR_QCOM_FORMATYVU420PackedSemiPlanar32m4ka, MediaCodecVideoDecoder.COLOR_QCOM_FORMATYVU420PackedSemiPlanar16m4ka, MediaCodecVideoDecoder.COLOR_QCOM_FORMATYVU420PackedSemiPlanar64x32Tile2m8ka, 2141391876};

    public static HashMap A00(EnumC51308Oq7 enumC51308Oq7, boolean z) {
        int iOrdinal = enumC51308Oq7.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 3 || iOrdinal == 4) {
            return AnonymousClass001.A0w();
        }
        if (iOrdinal != 2) {
            throw AnonymousClass002.A05(enumC51308Oq7, "Unsupported codec: ", AnonymousClass001.A0k());
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(VideoCodecInfo.H264_FMTP_LEVEL_ASYMMETRY_ALLOWED, ConstantsKt.CAMERA_ID_BACK);
        mapA0w.put(VideoCodecInfo.H264_FMTP_PACKETIZATION_MODE, ConstantsKt.CAMERA_ID_BACK);
        mapA0w.put(VideoCodecInfo.H264_FMTP_PROFILE_LEVEL_ID, z ? VideoCodecInfo.H264_CONSTRAINED_HIGH_3_1 : VideoCodecInfo.H264_CONSTRAINED_BASELINE_3_1);
        return mapA0w;
    }

    public static boolean A01(MediaCodecInfo mediaCodecInfo) {
        return Build.VERSION.SDK_INT >= 29 ? A03(mediaCodecInfo) : !A02(mediaCodecInfo);
    }

    public static boolean A02(MediaCodecInfo mediaCodecInfo) {
        if (Build.VERSION.SDK_INT >= 29) {
            return A04(mediaCodecInfo);
        }
        String name = mediaCodecInfo.getName();
        String[] strArr = A01;
        int i = 0;
        while (!name.startsWith(strArr[i])) {
            i++;
            if (i >= 3) {
                return false;
            }
        }
        return true;
    }

    public static boolean A03(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    public static boolean A04(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }
}
