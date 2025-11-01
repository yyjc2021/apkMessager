package p000X;

import android.media.MediaCodec;

/* loaded from: classes10.dex */
public abstract class QTC {
    public static final Exception A00(MediaCodec mediaCodec) throws InterruptedException {
        if (mediaCodec == null) {
            return null;
        }
        try {
            mediaCodec.release();
            return null;
        } catch (Exception e) {
            try {
                Thread.sleep(10L);
                mediaCodec.release();
                return null;
            } catch (Exception e2) {
                return new Exception(e2.getMessage(), e);
            }
        }
    }

    public static final Exception A01(MediaCodec mediaCodec) throws InterruptedException {
        if (mediaCodec == null) {
            return null;
        }
        try {
            mediaCodec.stop();
            return null;
        } catch (Exception e) {
            try {
                Thread.sleep(10L);
                mediaCodec.stop();
                return null;
            } catch (Exception e2) {
                return new Exception(e2.getMessage(), e);
            }
        }
    }
}
