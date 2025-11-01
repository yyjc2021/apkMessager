package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.facebook.proxygen.LigerSamplePolicy;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;

/* renamed from: X.RXw */
/* loaded from: classes10.dex */
public final class CallableC55034RXw implements Callable {

    /* renamed from: $t */
    public final int f3218$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public CallableC55034RXw(int i, int i2, long j, Object obj, Object obj2) {
        this.f3218$t = i2;
        this.A00 = i;
        this.A03 = obj2;
        this.A02 = obj;
        this.A01 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x031d A[SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        int i;
        QGI qgi;
        InterfaceC56014RuK interfaceC56014RuK;
        C52872Pus c52872Pus;
        if (this.f3218$t != 0) {
            AbstractC53794QbQ.A01("EncodeMuxerWrapper.setup");
            AbstractC13400bm.A00(this.A00 - 1, -1301634018);
            AbstractC53794QbQ.A00();
            RC1 rc1 = (RC1) this.A03;
            boolean z = false;
            while (!rc1.A0A) {
                Thread threadCurrentThread = Thread.currentThread();
                if (threadCurrentThread.isInterrupted()) {
                    return null;
                }
                AbstractC53794QbQ.A01("EncodeMuxerWrapper.loop");
                AbstractC53794QbQ.A01("EncodeMuxerWrapper.dequeue");
                try {
                    InterfaceC56014RuK interfaceC56014RuK2 = rc1.A09;
                    if (interfaceC56014RuK2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    RB6 rb6ANo = interfaceC56014RuK2.ANo();
                    AbstractC53794QbQ.A00();
                    if (rb6ANo != null) {
                        AbstractC53794QbQ.A01("EncodeMuxerWrapper.mux");
                        AbstractC52795PtV abstractC52795PtV = (AbstractC52795PtV) this.A02;
                        long j = this.A01;
                        if (rb6ANo.A02 >= 0) {
                            MediaCodec.BufferInfo bufferInfo = rb6ANo.A00;
                            if ((bufferInfo.flags & 4) != 0) {
                                z = true;
                                AbstractC53794QbQ.A00();
                                AbstractC53794QbQ.A01("EncodeMuxerWrapper.release");
                                interfaceC56014RuK = rc1.A09;
                                if (interfaceC56014RuK != null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                interfaceC56014RuK.Cmx(rb6ANo);
                                AbstractC53794QbQ.A00();
                            } else {
                                C53926Qj3 c53926Qj3 = rc1.A04;
                                c53926Qj3.A0W = true;
                                long j2 = bufferInfo.presentationTimeUs;
                                long j3 = c53926Qj3.A08;
                                if (j2 <= j3) {
                                    if (!c53926Qj3.A0f) {
                                        c53926Qj3.A0f = true;
                                        c53926Qj3.A0E = j2 - j3;
                                    }
                                    C53734QZx c53734QZx = rc1.A06.A0A;
                                    if (c53734QZx != null && (c52872Pus = c53734QZx.A0G) != null && 1 == c52872Pus.A01 && Pfp.A0B == c52872Pus.A02) {
                                        long j4 = j3 + 1;
                                        bufferInfo.presentationTimeUs = j4;
                                        j2 = j4;
                                    }
                                }
                                abstractC52795PtV.A00(PfR.A05, null, j2 / j);
                                try {
                                    AbstractC53794QbQ.A02("EncodeMuxerWrapper.writeVideoSampleData ts: ", bufferInfo.presentationTimeUs);
                                    rc1.A05.DMh(rb6ANo);
                                    AbstractC53794QbQ.A00();
                                } catch (Exception unused) {
                                    c53926Qj3.A0C++;
                                }
                                c53926Qj3.A08 = bufferInfo.presentationTimeUs;
                                c53926Qj3.A0D++;
                            }
                        } else if (rb6ANo.A01) {
                            AbstractC53794QbQ.A01("EncodeMuxerWrapper.initTracksAndStartMuxer");
                            if (rc1.A06.A0Q) {
                                MediaFormat mediaFormat = rc1.A01;
                                if (mediaFormat != null) {
                                    rc1.A05.A07 = mediaFormat;
                                    rc1.A04.A0T = true;
                                }
                                RC1.A00(rc1);
                            } else {
                                RC1.A00(rc1);
                                MediaFormat mediaFormat2 = rc1.A01;
                                if (mediaFormat2 != null) {
                                    rc1.A05.A07 = mediaFormat2;
                                    rc1.A04.A0T = true;
                                }
                            }
                            RBL rbl = rc1.A05;
                            rbl.start();
                            rc1.A04.A0M = rbl.B1T();
                            AbstractC53794QbQ.A00();
                        }
                        z = false;
                        AbstractC53794QbQ.A00();
                        AbstractC53794QbQ.A01("EncodeMuxerWrapper.release");
                        interfaceC56014RuK = rc1.A09;
                        if (interfaceC56014RuK != null) {
                        }
                    }
                    AbstractC53794QbQ.A00();
                    if (z) {
                        return null;
                    }
                } catch (Throwable th) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("isCanceled:");
                    sbA0k.append(rc1.A0A);
                    sbA0k.append(", isReleased:");
                    sbA0k.append(rc1.A0B);
                    AbstractC165647oU.A1K(sbA0k, ", codecHasStarted: ");
                    sbA0k.append(", isInterrupted:");
                    sbA0k.append(threadCurrentThread.isInterrupted());
                    throw new Exception(sbA0k.toString(), th);
                }
            }
            return null;
        }
        AbstractC53794QbQ.A01("AudioEncodeMuxerWrapper.setup");
        AbstractC13400bm.A00(this.A00 - 1, -1600865764);
        RC0 rc0 = (RC0) this.A03;
        AbstractC53794QbQ.A00();
        boolean z2 = false;
        while (!z2 && !rc0.A0F) {
            Thread threadCurrentThread2 = Thread.currentThread();
            if (threadCurrentThread2.isInterrupted()) {
                break;
            }
            AbstractC53794QbQ.A01("AudioEncodeMuxerWrapper.loop");
            try {
                QGI qgi2 = rc0.A0E;
                String str = "audioEncoder";
                if (qgi2 == null) {
                    C24750yX.A0O("audioEncoder");
                } else {
                    C53783Qb5 c53783Qb5 = qgi2.A00;
                    if (c53783Qb5 == null) {
                        C24750yX.A0O("encoderCodec");
                    } else {
                        RB6 rb6A02 = c53783Qb5.A02(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                        if (rb6A02 != null) {
                            if (rc0.A0A && rb6A02.A01) {
                                QGI qgi3 = rc0.A0E;
                                if (qgi3 != null) {
                                    C53783Qb5 c53783Qb52 = qgi3.A00;
                                    if (c53783Qb52 == null) {
                                        str = "encoderCodec";
                                    } else {
                                        MediaFormat mediaFormat3 = c53783Qb52.A00;
                                        if (mediaFormat3 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        QGK qgk = rc0.A05;
                                        if (qgk != null) {
                                            C54557RAs c54557RAs = qgk.A00;
                                            c54557RAs.A00 = mediaFormat3;
                                            c54557RAs.A0B.countDown();
                                        }
                                        AbstractC52795PtV abstractC52795PtV2 = (AbstractC52795PtV) this.A02;
                                        long j5 = this.A01;
                                        MediaCodec.BufferInfo bufferInfo2 = rb6A02.A00;
                                        i = rb6A02.A02;
                                        if (i < 0) {
                                        }
                                        z2 = false;
                                        qgi = rc0.A0E;
                                        if (qgi != null) {
                                        }
                                    }
                                }
                            } else {
                                AbstractC52795PtV abstractC52795PtV22 = (AbstractC52795PtV) this.A02;
                                long j52 = this.A01;
                                MediaCodec.BufferInfo bufferInfo22 = rb6A02.A00;
                                i = rb6A02.A02;
                                if (i < 0) {
                                    int i2 = bufferInfo22.flags;
                                    if ((i2 & 2) == 0) {
                                        if ((i2 & 4) != 0) {
                                            z2 = true;
                                            qgi = rc0.A0E;
                                            if (qgi != null) {
                                                C53783Qb5 c53783Qb53 = qgi.A00;
                                                if (c53783Qb53 != null) {
                                                    c53783Qb53.A07(rb6A02, c53783Qb53.A0B);
                                                } else {
                                                    str = "encoderCodec";
                                                }
                                            }
                                        } else {
                                            C53926Qj3 c53926Qj32 = rc0.A03;
                                            c53926Qj32.A0V = true;
                                            long j6 = bufferInfo22.presentationTimeUs;
                                            long j7 = c53926Qj32.A06;
                                            if (j6 <= j7 && !c53926Qj32.A0f) {
                                                c53926Qj32.A0f = true;
                                                c53926Qj32.A0E = j6 - j7;
                                            }
                                            abstractC52795PtV22.A00(PfR.A02, null, j6 / j52);
                                            try {
                                                if (rc0.A0C) {
                                                    int i3 = bufferInfo22.size;
                                                    byte[] bArr = rc0.A0D;
                                                    int length = i3 + bArr.length;
                                                    AbstractC50865Og0.A1H(length, bArr);
                                                    ByteBuffer byteBuffer = rc0.A07;
                                                    byteBuffer.clear();
                                                    byteBuffer.limit(length);
                                                    byteBuffer.put(bArr);
                                                    ByteBuffer byteBuffer2 = rb6A02.getByteBuffer();
                                                    if (byteBuffer2 == null) {
                                                        throw AnonymousClass001.A0O();
                                                    }
                                                    AbstractC50865Og0.A1I(bufferInfo22, byteBuffer2);
                                                    byteBuffer.put(byteBuffer2);
                                                    MediaCodec.BufferInfo bufferInfo3 = rc0.A01;
                                                    bufferInfo3.set(0, length, bufferInfo22.presentationTimeUs, bufferInfo22.flags);
                                                    rc0.A04.DMC(new RB6(i, byteBuffer, bufferInfo3));
                                                } else {
                                                    rc0.A04.DMC(rb6A02);
                                                }
                                            } catch (Exception unused2) {
                                                c53926Qj32.A09++;
                                            }
                                            c53926Qj32.A06 = bufferInfo22.presentationTimeUs;
                                            c53926Qj32.A0A++;
                                        }
                                    }
                                } else if (rb6A02.A01) {
                                    QGI qgi4 = rc0.A0E;
                                    if (qgi4 != null) {
                                        C53783Qb5 c53783Qb54 = qgi4.A00;
                                        if (c53783Qb54 == null) {
                                            str = "encoderCodec";
                                        } else {
                                            MediaFormat mediaFormat4 = c53783Qb54.A00;
                                            if (mediaFormat4 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            InterfaceC55996Rty interfaceC55996Rty = rc0.A04;
                                            interfaceC55996Rty.CwS(mediaFormat4);
                                            interfaceC55996Rty.start();
                                            ByteBuffer byteBuffer3 = mediaFormat4.getByteBuffer("csd-0");
                                            if (byteBuffer3 == null) {
                                                throw AnonymousClass001.A0P("CSD should not be null. Verify encoder was configured properly.");
                                            }
                                            if (rc0.A0B) {
                                                MediaCodec.BufferInfo bufferInfo4 = rc0.A01;
                                                bufferInfo4.set(0, byteBuffer3.limit(), 0L, 2);
                                                ByteBuffer byteBuffer4 = rc0.A07;
                                                byteBuffer4.clear();
                                                byteBuffer4.limit(byteBuffer3.limit());
                                                byteBuffer3.position(0);
                                                byteBuffer4.put(byteBuffer3);
                                                rc0.A04.DMC(new RB6(-1, byteBuffer4, bufferInfo4));
                                            }
                                            if (rc0.A0C) {
                                                byte[] bArr2 = rc0.A0D;
                                                int i4 = (byteBuffer3.get(0) >> 3) & 31;
                                                int i5 = ((byteBuffer3.get(0) & 7) << 1) | ((byteBuffer3.get(1) >> 7) & 1);
                                                int i6 = (byteBuffer3.get(1) >> 3) & 15;
                                                bArr2[0] = -1;
                                                bArr2[1] = -15;
                                                byte b = (byte) (i4 << 6);
                                                bArr2[2] = b;
                                                byte b2 = (byte) (b | (i5 << 2));
                                                bArr2[2] = b2;
                                                bArr2[2] = (byte) (b2 | (i6 >> 2));
                                                bArr2[3] = (byte) ((i6 & 3) << 6);
                                                bArr2[4] = 0;
                                                bArr2[5] = 0;
                                                bArr2[6] = -4;
                                            }
                                            rc0.A03.A0T = true;
                                        }
                                    }
                                }
                                z2 = false;
                                qgi = rc0.A0E;
                                if (qgi != null) {
                                }
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        AbstractC53794QbQ.A00();
                    }
                }
                throw C0RU.createAndThrow();
            } catch (Throwable th2) {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("isCanceled:");
                sbA0k2.append(rc0.A0F);
                sbA0k2.append(", isReleased:");
                sbA0k2.append(rc0.A0G);
                AbstractC165647oU.A1K(sbA0k2, ", codecHasStarted: ");
                sbA0k2.append(", isInterrupted:");
                sbA0k2.append(threadCurrentThread2.isInterrupted());
                throw new Exception(sbA0k2.toString(), th2);
            }
        }
        rc0.A04.stop();
        Throwable th3 = (Throwable) rc0.A09.get();
        if (th3 == null) {
            return null;
        }
        throw th3;
    }
}
