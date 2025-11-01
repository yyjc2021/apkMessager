package p000X;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class QWV {
    public static final int A02;
    public final LinkedList A01 = C18N.A11();
    public final LinkedList A00 = C18N.A11();

    static {
        int maxSupportedInstances;
        try {
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType("audio/mp4a-latm");
            MediaCodecInfo codecInfo = mediaCodecCreateDecoderByType.getCodecInfo();
            mediaCodecCreateDecoderByType.release();
            maxSupportedInstances = codecInfo.getCapabilitiesForType("audio/mp4a-latm").getMaxSupportedInstances();
        } catch (Exception unused) {
            maxSupportedInstances = 1;
        }
        A02 = maxSupportedInstances;
    }
}
