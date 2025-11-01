package p000X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.RBy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54589RBy implements InterfaceC56028RuZ {
    public static final ByteBuffer A0L;
    public int A00;
    public MediaCodec.BufferInfo A01;
    public MediaCodec A02;
    public MediaFormat A03;
    public QOL A04;
    public InterfaceC56077RvR A05;
    public InterfaceC56022RuS A06;
    public InterfaceC55726RnR A07;
    public InterfaceC55877RrW A08;
    public C53705QYj A09;
    public C53744QaA A0A;
    public QZ6 A0B;
    public ByteBuffer A0C;
    public ByteBuffer A0D;
    public boolean A0E;
    public ByteBuffer[] A0F;
    public ByteBuffer[] A0G;
    public C52787PtN A0H;
    public volatile boolean A0I;
    public volatile boolean A0J;
    public volatile long A0K;

    static {
        ByteBuffer byteBufferA0l = AbstractC44813L6s.A0l(0);
        C24750yX.A0C(byteBufferA0l);
        A0L = byteBufferA0l;
    }

    private final float A00(long j) {
        C53778Qax c53778QaxA07;
        float fA01 = A01(j);
        QZ6 qz6 = this.A0B;
        QSX qsx = qz6.A0E;
        if (!qsx.A0w() || fA01 < 3.0f) {
            fA01 = 1.0f;
        }
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv == null || (c53778QaxA07 = c54044Qmv.A07(PfR.A02, this.A00)) == null) {
            return fA01;
        }
        for (C53906QiN c53906QiN : c53778QaxA07.A07) {
            MediaEffect mediaEffect = c53906QiN.A01;
            if ((mediaEffect instanceof P6M) && c53906QiN.A00.A05(TimeUnit.MICROSECONDS, j, qsx.A2H())) {
                return fA01 * ((P6M) mediaEffect).A00;
            }
        }
        return fA01;
    }

    private final float A01(long j) {
        QZ6 qz6 = this.A0B;
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv == null) {
            return 1.0f;
        }
        QR5 qr5 = new QR5(c54044Qmv, qz6.A0E.A2H());
        qr5.A01(PfR.A02, this.A00);
        return qr5.A00(TimeUnit.MICROSECONDS, j);
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AFa() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AHT(int i) throws P6G, IOException {
        C52787PtN c52787PtN;
        C53778Qax c53778QaxA07;
        this.A00 = i;
        QZ6 qz6 = this.A0B;
        C54044Qmv c54044Qmv = qz6.A0C;
        String str = (c54044Qmv == null || (c53778QaxA07 = c54044Qmv.A07(PfR.A02, i)) == null) ? null : c53778QaxA07.A02;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0C = this.A04.A00(str);
        InterfaceC56022RuS interfaceC56022RuSAJM = this.A07.AJM(this.A05, this.A08, qz6.A0E, i, !r11.A2H());
        this.A06 = interfaceC56022RuSAJM;
        QTB.A01(interfaceC56022RuSAJM, qz6);
        PfR pfR = PfR.A02;
        interfaceC56022RuSAJM.Cuk(pfR, this.A00);
        QZ6 qz62 = this.A0B;
        C54044Qmv c54044Qmv2 = qz62.A0C;
        if (c54044Qmv2 != null) {
            boolean zA2H = qz62.A0E.A2H();
            c52787PtN = new C52787PtN();
            c52787PtN.A01 = c54044Qmv2;
            c52787PtN.A05 = zA2H;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52787PtN.A00(pfR, this.A00);
        } else {
            c52787PtN = null;
        }
        this.A0H = c52787PtN;
        MediaFormat mediaFormatBBa = interfaceC56022RuSAJM.BBa();
        if (mediaFormatBBa == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0q = AbstractC50863Ofy.A0q(mediaFormatBBa);
        if (strA0q == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(strA0q);
        this.A02 = mediaCodecCreateDecoderByType;
        if (mediaCodecCreateDecoderByType == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (mediaFormatBBa.containsKey("encoder-delay") && mediaFormatBBa.getInteger("encoder-delay") > 10000) {
            mediaFormatBBa.setInteger("encoder-delay", 0);
        }
        mediaCodecCreateDecoderByType.configure(mediaFormatBBa, (Surface) null, (MediaCrypto) null, 0);
        mediaCodecCreateDecoderByType.start();
        this.A0F = mediaCodecCreateDecoderByType.getInputBuffers();
        this.A0G = mediaCodecCreateDecoderByType.getOutputBuffers();
    }

    @Override // p000X.InterfaceC56028RuZ
    public long AMt() {
        throw AnonymousClass001.A0p();
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x0007, code lost:
    
        continue;
     */
    @Override // p000X.InterfaceC56028RuZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AMu(long j) throws MediaCodec.CryptoException {
        ByteBuffer byteBuffer = this.A0C;
        if (byteBuffer == null) {
            throw AnonymousClass001.A0O();
        }
        byteBuffer.clear();
        while (byteBuffer.hasRemaining() && !this.A0E) {
            int iMin = (int) Math.min(byteBuffer.remaining(), this.A0D.remaining());
            if (iMin > 0) {
                ByteBuffer byteBufferDuplicate = this.A0D.duplicate();
                byteBufferDuplicate.limit(byteBufferDuplicate.position() + iMin);
                byteBuffer.put(byteBufferDuplicate);
                AbstractC50864Ofz.A1U(this.A0D, iMin);
            } else {
                if (!this.A0E) {
                    MediaCodec mediaCodec = this.A02;
                    if (mediaCodec == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    MediaCodec.BufferInfo bufferInfo = this.A01;
                    int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                    if (iDequeueOutputBuffer >= 0) {
                        if ((bufferInfo.flags & 4) != 0) {
                            this.A0E = true;
                            C53744QaA c53744QaA = this.A0A;
                            if (c53744QaA != null) {
                                c53744QaA.A01();
                            }
                        } else {
                            ByteBuffer[] byteBufferArr = this.A0G;
                            if (byteBufferArr == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            ByteBuffer byteBuffer2 = byteBufferArr[iDequeueOutputBuffer];
                            AbstractC50865Og0.A1I(bufferInfo, byteBuffer2);
                            C53744QaA c53744QaA2 = this.A0A;
                            if (c53744QaA2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c53744QaA2.A02(byteBuffer2);
                            C53744QaA c53744QaA3 = this.A0A;
                            if (c53744QaA3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            ByteBuffer byteBufferA00 = c53744QaA3.A00();
                            C53705QYj c53705QYj = this.A09;
                            if (c53705QYj != null) {
                                c53705QYj.A00(byteBufferA00);
                                byteBufferA00 = c53705QYj.A02;
                                c53705QYj.A02 = c53705QYj.A01;
                            }
                            this.A0D = byteBufferA00;
                            mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        }
                    } else if (iDequeueOutputBuffer == -3) {
                        this.A0G = mediaCodec.getOutputBuffers();
                    } else if (iDequeueOutputBuffer == -2) {
                        MediaFormat outputFormat = mediaCodec.getOutputFormat();
                        this.A03 = outputFormat;
                        if (outputFormat == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        int integer = outputFormat.getInteger("channel-count");
                        int i = this.A0B.A0F.A01;
                        this.A09 = integer != i ? new C53705QYj(integer, i) : null;
                        MediaFormat mediaFormat = this.A03;
                        if (mediaFormat == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        int integer2 = mediaFormat.getInteger("sample-rate");
                        MediaFormat mediaFormat2 = this.A03;
                        if (mediaFormat2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        int integer3 = mediaFormat2.getInteger("channel-count");
                        int i2 = this.A0B.A0F.A03;
                        ByteBuffer byteBuffer3 = C53744QaA.A02;
                        float fA01 = A01(0L);
                        float fA00 = A00(0L);
                        C53230Q8d c53230Q8d = new C53230Q8d();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0A = new C53744QaA(c53230Q8d, fA01, fA00, integer2, i2, integer3);
                    }
                }
                while (true) {
                    if (this.A0J || this.A0I) {
                        break;
                    }
                    MediaCodec mediaCodec2 = this.A02;
                    if (mediaCodec2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    InterfaceC56022RuS interfaceC56022RuS = this.A06;
                    if (interfaceC56022RuS == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int iDequeueInputBuffer = mediaCodec2.dequeueInputBuffer(0L);
                    if (iDequeueInputBuffer < 0) {
                        break;
                    }
                    ByteBuffer[] byteBufferArr2 = this.A0F;
                    if (byteBufferArr2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int iCl2 = interfaceC56022RuS.Cl2(byteBufferArr2[iDequeueInputBuffer]);
                    if (iCl2 <= 0) {
                        mediaCodec2.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                        this.A0J = true;
                        break;
                    } else {
                        mediaCodec2.queueInputBuffer(iDequeueInputBuffer, 0, iCl2, interfaceC56022RuS.BBb(), interfaceC56022RuS.BBZ());
                        interfaceC56022RuS.A80();
                    }
                }
            }
        }
        C53744QaA c53744QaA4 = this.A0A;
        if (c53744QaA4 != null) {
            c53744QaA4.A01.A00 = A00(j);
        }
        while (byteBuffer.position() < byteBuffer.limit()) {
            byteBuffer.put((byte) 0);
        }
        byteBuffer.flip();
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ void AOP() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ void AQX() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public long Ahd() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC56028RuZ
    public Map AyQ() {
        return AnonymousClass001.A0w();
    }

    @Override // p000X.InterfaceC56028RuZ
    public long B1w() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ boolean BRA() {
        return true;
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ boolean BRQ(long j) {
        return true;
    }

    @Override // p000X.InterfaceC56028RuZ
    public boolean BS2() {
        return true;
    }

    @Override // p000X.InterfaceC56028RuZ
    public void BUU() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public boolean BWP() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC56028RuZ
    public long CuX(long j) {
        this.A0K = (long) (j * A01(j));
        MediaCodec mediaCodec = this.A02;
        if (mediaCodec == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        mediaCodec.flush();
        this.A0D = A0L;
        this.A0J = false;
        this.A0E = false;
        InterfaceC56022RuS interfaceC56022RuS = this.A06;
        if (interfaceC56022RuS == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC56022RuS.CuY(this.A0K);
        InterfaceC56022RuS interfaceC56022RuS2 = this.A06;
        if (interfaceC56022RuS2 != null) {
            return interfaceC56022RuS2.BBb();
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ void DI7(long j) {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void DJZ(C51764P1g c51764P1g) {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void DLR(long j) {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void cancel() {
        this.A0I = true;
    }

    @Override // p000X.InterfaceC56028RuZ
    public void release() throws Throwable {
        QZR qzr = new QZR();
        new P65(qzr, this.A02, 2).A00();
        new P65(qzr, this.A06, 1).A00();
        qzr.A02();
        this.A0C = null;
        this.A02 = null;
    }

    @Override // p000X.InterfaceC56028RuZ
    public void start() {
    }
}
