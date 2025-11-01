package p000X;

import android.media.MediaCodec;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class RLX implements Runnable {
    public static final String __redex_internal_original_name = "AudioEncoderImpl$4";
    public final /* synthetic */ C54343R1q A00;

    public RLX(C54343R1q c54343R1q) {
        this.A00 = c54343R1q;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        InterfaceC55621Rlj interfaceC55621Rlj;
        C54343R1q c54343R1q = this.A00;
        Integer num = c54343R1q.A0B;
        Integer num2 = C0RG.A0C;
        if (num == num2) {
            try {
                MediaCodec mediaCodec = c54343R1q.A01;
                int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(-1L);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer byteBuffer = mediaCodec.getInputBuffers()[iDequeueInputBuffer];
                    byteBuffer.clear();
                    RJS rjs = new RJS(mediaCodec, byteBuffer, iDequeueInputBuffer);
                    try {
                        if (c54343R1q.A0B == num2 && (interfaceC55621Rlj = c54343R1q.A08.A00.A00) != null) {
                            interfaceC55621Rlj.C9Y(rjs);
                        }
                        rjs.close();
                    } finally {
                    }
                }
            } catch (Exception e) {
                c54343R1q.A04.A01("rARe");
                c54343R1q.A05.C3K(e);
            }
            c54343R1q.A03.post(c54343R1q.A09);
        }
    }
}
