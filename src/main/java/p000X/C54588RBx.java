package p000X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.RBx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54588RBx implements InterfaceC56028RuZ {
    public static final ByteBuffer A0L = AbstractC44813L6s.A0l(0);
    public long A00;
    public QOL A01;
    public InterfaceC56077RvR A02;
    public InterfaceC56022RuS A03;
    public InterfaceC55726RnR A04;
    public InterfaceC55877RrW A05;
    public C53705QYj A06;
    public C53744QaA A07;
    public QZ6 A08;
    public C52288Pjv A09;
    public C51345Or9 A0A;
    public ByteBuffer A0B;
    public ByteBuffer A0C;
    public ReentrantLock A0D;
    public boolean A0E;
    public boolean A0F;
    public int A0G;
    public long A0H;
    public MediaCodec A0I;
    public Handler A0J;
    public HandlerThread A0K;

    public static final float A00(C54588RBx c54588RBx, long j) {
        C53778Qax c53778QaxA07;
        float fA01 = A01(c54588RBx, j);
        QZ6 qz6 = c54588RBx.A08;
        QSX qsx = qz6.A0E;
        if (!qsx.A0w() || fA01 < 3.0f) {
            fA01 = 1.0f;
        }
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv == null || (c53778QaxA07 = c54044Qmv.A07(PfR.A02, c54588RBx.A0G)) == null) {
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

    public static final float A01(C54588RBx c54588RBx, long j) {
        QZ6 qz6 = c54588RBx.A08;
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv == null) {
            return 1.0f;
        }
        boolean zA2H = qz6.A0E.A2H();
        int i = c54588RBx.A0G;
        QR5 qr5 = new QR5(c54044Qmv, zA2H);
        qr5.A01(PfR.A02, i);
        return qr5.A00(TimeUnit.MICROSECONDS, j);
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AFa() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AHT(int i) throws P6G {
        PfR pfR;
        C53778Qax c53778QaxA07;
        String strA0q;
        QZ6 qz6 = this.A08;
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv == null || (c53778QaxA07 = c54044Qmv.A07((pfR = PfR.A02), i)) == null) {
            throw AnonymousClass001.A0O();
        }
        String str = c53778QaxA07.A02;
        this.A0G = i;
        this.A0B = this.A01.A00(str);
        InterfaceC56022RuS interfaceC56022RuSAJM = this.A04.AJM(this.A02, this.A05, qz6.A0E, this.A0G, !r8.A2H());
        this.A03 = interfaceC56022RuSAJM;
        String str2 = "mediaDemuxer";
        QTB.A01(interfaceC56022RuSAJM, qz6);
        InterfaceC56022RuS interfaceC56022RuS = this.A03;
        if (interfaceC56022RuS != null) {
            interfaceC56022RuS.Cuk(pfR, this.A0G);
            InterfaceC56022RuS interfaceC56022RuS2 = this.A03;
            if (interfaceC56022RuS2 != null) {
                MediaFormat mediaFormatBBa = interfaceC56022RuS2.BBa();
                if (mediaFormatBBa == null || (strA0q = AbstractC50863Ofy.A0q(mediaFormatBBa)) == null) {
                    strA0q = "";
                }
                this.A0I = MediaCodec.createDecoderByType(strA0q);
                if (mediaFormatBBa != null && mediaFormatBBa.containsKey("encoder-delay") && mediaFormatBBa.getInteger("encoder-delay") > 10000) {
                    mediaFormatBBa.setInteger("encoder-delay", 0);
                }
                HandlerThread handlerThreadA0V = AbstractC50864Ofz.A0V("AsyncAudioDemuxDecodeThread");
                this.A0K = handlerThreadA0V;
                handlerThreadA0V.start();
                HandlerThread handlerThread = this.A0K;
                if (handlerThread != null) {
                    Handler handlerA0W = AbstractC36437HSs.A0W(handlerThread);
                    this.A0J = handlerA0W;
                    MediaCodec mediaCodec = this.A0I;
                    if (mediaCodec != null) {
                        mediaCodec.setCallback(this.A0A, handlerA0W);
                        mediaCodec.configure(mediaFormatBBa, (Surface) null, (MediaCrypto) null, 0);
                        mediaCodec.start();
                        return;
                    }
                    return;
                }
                str2 = "handlerThread";
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56028RuZ
    public long AMt() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AMu(long j) {
        ReentrantLock reentrantLock = this.A0D;
        reentrantLock.lock();
        try {
            C52288Pjv c52288Pjv = this.A09;
            if (c52288Pjv != null) {
                this.A0F = true;
                throw c52288Pjv;
            }
            reentrantLock.unlock();
            this.A0B.clear();
            while (true) {
                reentrantLock = this.A0D;
                reentrantLock.lock();
                try {
                    if (!this.A0B.hasRemaining()) {
                        break;
                    }
                    int iMin = Math.min(this.A0B.remaining(), this.A0C.remaining());
                    if (iMin > 0) {
                        ByteBuffer byteBufferDuplicate = this.A0C.duplicate();
                        byteBufferDuplicate.limit(byteBufferDuplicate.position() + iMin);
                        this.A0B.put(byteBufferDuplicate);
                        AbstractC50864Ofz.A1U(this.A0C, iMin);
                    } else {
                        C53744QaA c53744QaA = this.A07;
                        if (c53744QaA != null) {
                            ByteBuffer byteBufferA00 = c53744QaA.A00();
                            C53705QYj c53705QYj = this.A06;
                            if (c53705QYj != null) {
                                if (byteBufferA00 == null) {
                                    byteBufferA00 = A0L;
                                }
                                C24750yX.A0F(byteBufferA00);
                                c53705QYj.A00(byteBufferA00);
                                byteBufferA00 = c53705QYj.A02;
                                c53705QYj.A02 = c53705QYj.A01;
                            }
                            if (byteBufferA00 != null) {
                                this.A0C = byteBufferA00;
                            }
                            if (BWP()) {
                                C53744QaA c53744QaA2 = this.A07;
                                if (c53744QaA2 != null) {
                                    c53744QaA2.A01();
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                    reentrantLock.unlock();
                } finally {
                }
            }
            C53744QaA c53744QaA3 = this.A07;
            if (c53744QaA3 != null) {
                c53744QaA3.A01.A00 = A00(this, j);
            }
            while (this.A0B.position() < this.A0B.limit()) {
                this.A0B.put((byte) 0);
            }
            this.A0B.flip();
        } finally {
        }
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
        ReentrantLock reentrantLock = this.A0D;
        reentrantLock.lock();
        try {
            return this.A0A.A00;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000X.InterfaceC56028RuZ
    public long CuX(long j) {
        InterfaceC56022RuS interfaceC56022RuS = this.A03;
        if (interfaceC56022RuS == null) {
            C24750yX.A0O("mediaDemuxer");
            throw C0RU.createAndThrow();
        }
        long jBBb = interfaceC56022RuS.BBb();
        ReentrantLock reentrantLock = this.A0D;
        reentrantLock.lock();
        try {
            if (this.A0I == null || this.A0F) {
                return jBBb;
            }
            this.A0H = (long) (j * A01(this, j));
            this.A0A.A00 = false;
            this.A0C = A0L;
            this.A0E = true;
            C53744QaA c53744QaA = this.A07;
            if (c53744QaA != null) {
                Qly qly = c53744QaA.A01;
                qly.A05 = 0;
                qly.A04 = 0;
                qly.A0E = 0;
                qly.A0D = 0;
                qly.A0C = 0;
                qly.A0H = 0;
                qly.A0G = 0;
                qly.A0F = 0;
                qly.A0A = 0;
                qly.A07 = 0;
            }
            MediaCodec mediaCodec = this.A0I;
            if (mediaCodec != null) {
                mediaCodec.flush();
            }
            this.A00++;
            InterfaceC56022RuS interfaceC56022RuS2 = this.A03;
            if (interfaceC56022RuS2 != null) {
                interfaceC56022RuS2.CuY(this.A0H);
                Handler handler = this.A0J;
                if (handler == null) {
                    C24750yX.A0O("handler");
                } else {
                    handler.post(new ROL(this));
                    MediaCodec mediaCodec2 = this.A0I;
                    if (mediaCodec2 != null) {
                        mediaCodec2.start();
                    }
                    InterfaceC56022RuS interfaceC56022RuS3 = this.A03;
                    if (interfaceC56022RuS3 != null) {
                        return interfaceC56022RuS3.BBb();
                    }
                    C24750yX.A0O("mediaDemuxer");
                }
            } else {
                C24750yX.A0O("mediaDemuxer");
            }
            throw C0RU.createAndThrow();
        } finally {
            reentrantLock.unlock();
        }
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
        ReentrantLock reentrantLock = this.A0D;
        reentrantLock.lock();
        try {
            this.A0F = true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000X.InterfaceC56028RuZ
    public void release() throws Throwable {
        String str;
        QZR qzr = new QZR();
        ReentrantLock reentrantLock = this.A0D;
        reentrantLock.lock();
        try {
            this.A0F = true;
            reentrantLock.unlock();
            MediaCodec mediaCodec = this.A0I;
            if (mediaCodec != null) {
                try {
                    mediaCodec.release();
                } catch (Throwable th) {
                    QZR.A00(qzr, th);
                }
            }
            InterfaceC56022RuS interfaceC56022RuS = this.A03;
            if (interfaceC56022RuS == null) {
                str = "mediaDemuxer";
            } else {
                try {
                    interfaceC56022RuS.release();
                } catch (Throwable th2) {
                    QZR.A00(qzr, th2);
                }
                qzr.A02();
                this.A0B = A0L;
                this.A0I = null;
                HandlerThread handlerThread = this.A0K;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                    return;
                }
                str = "handlerThread";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        } catch (Throwable th3) {
            reentrantLock.unlock();
            throw th3;
        }
    }

    @Override // p000X.InterfaceC56028RuZ
    public void start() {
    }
}
