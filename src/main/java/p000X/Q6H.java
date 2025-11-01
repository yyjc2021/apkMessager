package p000X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;

/* loaded from: classes10.dex */
public abstract class Q6H {
    public static MediaCodec A00(MediaCodec.Callback callback, MediaFormat mediaFormat, String str) throws Exception {
        MediaCodec mediaCodecCreateEncoderByType;
        MediaCodec mediaCodec = null;
        int i = 0;
        Exception e = null;
        while (true) {
            if (i >= 3) {
                break;
            }
            try {
                mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(str);
                if (callback != null) {
                    try {
                        mediaCodecCreateEncoderByType.setCallback(callback);
                    } catch (Exception e2) {
                        e = e2;
                        if (mediaCodecCreateEncoderByType != null) {
                            mediaCodecCreateEncoderByType.release();
                        }
                        i++;
                    }
                }
                mediaCodecCreateEncoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
                mediaCodec = mediaCodecCreateEncoderByType;
                break;
            } catch (Exception e3) {
                e = e3;
                mediaCodecCreateEncoderByType = null;
            }
            i++;
        }
        if (mediaCodec != null) {
            return mediaCodec;
        }
        if (e == null) {
            throw AnonymousClass001.A0H("Failed to create media codec encode");
        }
        throw e;
    }
}
