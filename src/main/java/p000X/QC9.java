package p000X;

import com.facebook.ffmpeg.FFMpegAVStream;
import com.facebook.ffmpeg.FFMpegBufferInfo;
import com.facebook.proxygen.LigerSamplePolicy;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public abstract class QC9 {
    public static C117345fP A00;

    public static final void A00(FFMpegAVStream fFMpegAVStream, FFMpegBufferInfo fFMpegBufferInfo, ByteBuffer byteBuffer) {
        int i = 5;
        do {
            try {
                C24750yX.A0F(fFMpegAVStream);
                fFMpegAVStream.writeFrame(fFMpegBufferInfo, byteBuffer);
                return;
            } catch (IllegalArgumentException e) {
                long j = fFMpegBufferInfo.presentationTimeUs + LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                fFMpegBufferInfo.presentationTimeUs = j;
                C18960nH.A0K("FFMpegUtil", "ffmpeg write error, retry with incremented pts %s", e, C18N.A1a(j));
                i--;
            }
        } while (i > 0);
        throw e;
    }
}
