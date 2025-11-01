package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.Or9 */
/* loaded from: classes10.dex */
public final class C51345Or9 extends MediaCodec.Callback {
    public volatile boolean A00;
    public final /* synthetic */ C54588RBx A01;

    public C51345Or9(C54588RBx c54588RBx) {
        this.A01 = c54588RBx;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        C24750yX.A0G(codecException, 1);
        C54588RBx c54588RBx = this.A01;
        ByteBuffer byteBuffer = C54588RBx.A0L;
        ReentrantLock reentrantLock = c54588RBx.A0D;
        reentrantLock.lock();
        try {
            c54588RBx.A0E = true;
            c54588RBx.A09 = new C52288Pjv("Async Codec Failed", codecException);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        C24750yX.A0G(mediaCodec, 0);
        C54588RBx c54588RBx = this.A01;
        ByteBuffer byteBuffer = C54588RBx.A0L;
        ReentrantLock reentrantLock = c54588RBx.A0D;
        reentrantLock.lock();
        try {
            if (!c54588RBx.A0E && !c54588RBx.A0F) {
                try {
                    ByteBuffer inputBuffer = mediaCodec.getInputBuffer(i);
                    if (inputBuffer != null) {
                        InterfaceC56022RuS interfaceC56022RuS = c54588RBx.A03;
                        if (interfaceC56022RuS != null) {
                            int iCl2 = interfaceC56022RuS.Cl2(inputBuffer);
                            InterfaceC56022RuS interfaceC56022RuS2 = c54588RBx.A03;
                            if (interfaceC56022RuS2 != null) {
                                int iBBZ = interfaceC56022RuS2.BBZ();
                                InterfaceC56022RuS interfaceC56022RuS3 = c54588RBx.A03;
                                if (interfaceC56022RuS3 != null) {
                                    long jBBb = interfaceC56022RuS3.BBb();
                                    if (iCl2 <= 0) {
                                        mediaCodec.queueInputBuffer(i, 0, 0, 0L, 4);
                                    } else {
                                        mediaCodec.queueInputBuffer(i, 0, iCl2, jBBb, iBBZ);
                                        InterfaceC56022RuS interfaceC56022RuS4 = c54588RBx.A03;
                                        if (interfaceC56022RuS4 != null) {
                                            interfaceC56022RuS4.A80();
                                        }
                                    }
                                }
                            }
                        }
                        C24750yX.A0O("mediaDemuxer");
                        throw C0RU.createAndThrow();
                    }
                } catch (Throwable th) {
                    c54588RBx.A09 = new C52288Pjv("Failed to queue input buffer", th);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        C24750yX.A0H(mediaCodec, 0, bufferInfo);
        C54588RBx c54588RBx = this.A01;
        ByteBuffer byteBuffer = C54588RBx.A0L;
        ReentrantLock reentrantLock = c54588RBx.A0D;
        reentrantLock.lock();
        try {
            if (!c54588RBx.A0E && !c54588RBx.A0F) {
                try {
                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i);
                    if (outputBuffer != null) {
                        C53744QaA c53744QaA = c54588RBx.A07;
                        if (c53744QaA != null) {
                            c53744QaA.A02(outputBuffer);
                        }
                        if ((bufferInfo.flags & 4) != 0) {
                            this.A00 = true;
                        }
                    }
                    mediaCodec.releaseOutputBuffer(i, false);
                } catch (Throwable th) {
                    c54588RBx.A09 = new C52288Pjv("Failed to release output buffer", th);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x006d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0071, code lost:
    
        throw r0;
     */
    @Override // android.media.MediaCodec.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        C24750yX.A0G(mediaCodec, 0);
        C54588RBx c54588RBx = this.A01;
        ByteBuffer byteBuffer = C54588RBx.A0L;
        c54588RBx.A0D.lock();
        try {
            if (!c54588RBx.A0F) {
                MediaFormat outputFormat = mediaCodec.getOutputFormat();
                C24750yX.A0C(outputFormat);
                int integer = outputFormat.getInteger("channel-count");
                int i = c54588RBx.A08.A0F.A01;
                c54588RBx.A06 = integer != i ? new C53705QYj(integer, i) : null;
                int integer2 = outputFormat.getInteger("sample-rate");
                int integer3 = outputFormat.getInteger("channel-count");
                int i2 = c54588RBx.A08.A0F.A03;
                ReentrantLock reentrantLock = c54588RBx.A0D;
                reentrantLock.lock();
                ByteBuffer byteBuffer2 = C53744QaA.A02;
                float fA01 = C54588RBx.A01(c54588RBx, 0L);
                float fA00 = C54588RBx.A00(c54588RBx, 0L);
                C53230Q8d c53230Q8d = new C53230Q8d();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c54588RBx.A07 = new C53744QaA(c53230Q8d, fA01, fA00, integer2, i2, integer3);
                reentrantLock.unlock();
            }
        } finally {
        }
    }
}
