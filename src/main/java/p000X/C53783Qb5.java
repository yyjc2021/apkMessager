package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Process;
import android.view.Surface;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* renamed from: X.Qb5, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53783Qb5 {
    public MediaFormat A00;
    public String A01;
    public ByteBuffer[] A02;
    public ByteBuffer[] A03;
    public int A04;
    public final MediaCodec A05;
    public final Surface A06;
    public final C51346OrA A07;
    public final Integer A08;
    public final StringBuilder A09;
    public final boolean A0A;
    public final boolean A0B;
    public final long A0C;
    public final boolean A0D;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53783Qb5(MediaCodec mediaCodec, Surface surface, C51346OrA c51346OrA, Integer num, String str, long j, boolean z, boolean z2, boolean z3) {
        boolean z4;
        if (surface != null) {
            z4 = num == C0RG.A01;
        }
        AbstractC54086QoK.A09(z4, null);
        this.A08 = num;
        this.A05 = mediaCodec;
        this.A06 = surface;
        this.A0B = z;
        this.A01 = str;
        this.A0A = z2;
        this.A0D = z3;
        this.A0C = j;
        this.A07 = c51346OrA;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        this.A09 = sbA0k;
        sbA0k.append("MediaCodecWrapper ");
        sbA0k.append(hashCode());
        sbA0k.append(" ctor codec=");
        sbA0k.append(mediaCodec.hashCode());
        sbA0k.append(", use async callback = ");
        sbA0k.append(c51346OrA != null);
        sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
    }

    public static IllegalStateException A00(C53783Qb5 c53783Qb5, String str, Throwable th) {
        return new IllegalStateException(AbstractC10760Rg.A0x("codec info:  ", c53783Qb5.A01, " mediaCodecException: ", str), th);
    }

    public final RB6 A01(long j) {
        int iDequeueInputBuffer;
        ByteBuffer inputBuffer;
        QJR qjr;
        int i;
        AbstractC54086QoK.A09(AnonymousClass001.A1T(this.A06), null);
        C51346OrA c51346OrA = this.A07;
        if (c51346OrA != null) {
            synchronized (c51346OrA.A09) {
                IllegalStateException illegalStateException = c51346OrA.A05;
                if (illegalStateException != null) {
                    c51346OrA.A05 = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = c51346OrA.A01;
                if (codecException != null) {
                    c51346OrA.A01 = null;
                    throw codecException;
                }
                if (c51346OrA.A00 > 0 || c51346OrA.A06 || (i = (qjr = c51346OrA.A08).A01) == qjr.A02) {
                    return null;
                }
                iDequeueInputBuffer = qjr.A03[i];
                qjr.A01 = (i + 1) & qjr.A00;
            }
        } else {
            iDequeueInputBuffer = this.A05.dequeueInputBuffer(j);
        }
        if (iDequeueInputBuffer < 0) {
            return null;
        }
        if (c51346OrA != null || this.A0A) {
            inputBuffer = this.A05.getInputBuffer(iDequeueInputBuffer);
        } else {
            ByteBuffer[] byteBufferArr = this.A02;
            inputBuffer = byteBufferArr != null ? byteBufferArr[iDequeueInputBuffer] : null;
        }
        return new RB6(iDequeueInputBuffer, inputBuffer, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070 A[Catch: all -> 0x010a, DONT_GENERATE, TryCatch #1 {all -> 0x010a, blocks: (B:4:0x000e, B:6:0x0012, B:7:0x0014, B:32:0x006e, B:34:0x0070, B:37:0x0074, B:38:0x0075, B:39:0x0076, B:8:0x0015, B:10:0x0019, B:11:0x001c, B:12:0x001d, B:14:0x0021, B:15:0x0025, B:17:0x002d, B:19:0x0031, B:21:0x0039, B:23:0x0047, B:25:0x004e, B:27:0x0052, B:29:0x0056, B:30:0x0062, B:31:0x0069), top: B:93:0x000e, outer: #3, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RB6 A02(long j) {
        String str;
        EnumC17420kO enumC17420kO;
        int iDequeueOutputBuffer;
        RB6 rb6;
        MediaFormat outputFormat;
        ByteBuffer outputBuffer;
        AbstractC53794QbQ.A02(" dequeueNextOutputBuffer with timeout: ", j);
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            AbstractC53794QbQ.A02(" dequeueNextOutputBuffer with timeout: ", j);
            try {
                C51346OrA c51346OrA = this.A07;
                if (c51346OrA != null) {
                    synchronized (c51346OrA.A09) {
                        IllegalStateException illegalStateException = c51346OrA.A05;
                        if (illegalStateException != null) {
                            c51346OrA.A05 = null;
                            throw illegalStateException;
                        }
                        MediaCodec.CodecException codecException = c51346OrA.A01;
                        if (codecException != null) {
                            c51346OrA.A01 = null;
                            throw codecException;
                        }
                        if (c51346OrA.A00 > 0 || c51346OrA.A06) {
                            iDequeueOutputBuffer = -1;
                        } else {
                            ArrayDeque arrayDeque = c51346OrA.A0A;
                            if (!arrayDeque.isEmpty()) {
                                C53482QJk c53482QJk = (C53482QJk) arrayDeque.removeFirst();
                                C24750yX.A0F(c53482QJk);
                                iDequeueOutputBuffer = c53482QJk.A00;
                                if (iDequeueOutputBuffer == -2) {
                                    c51346OrA.A02 = c53482QJk.A02;
                                } else if (iDequeueOutputBuffer >= 0) {
                                    if (c51346OrA.A02 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    MediaCodec.BufferInfo bufferInfo2 = c53482QJk.A01;
                                    if (bufferInfo2 == null) {
                                        throw C18O.A0V("Null BufferInfo for bufferIndex: ", iDequeueOutputBuffer);
                                    }
                                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                                }
                            }
                        }
                    }
                } else {
                    iDequeueOutputBuffer = this.A05.dequeueOutputBuffer(bufferInfo, j);
                }
                AbstractC53794QbQ.A00();
                if (iDequeueOutputBuffer >= 0) {
                    if (this.A0A) {
                        outputBuffer = this.A05.getOutputBuffer(iDequeueOutputBuffer);
                    } else {
                        ByteBuffer[] byteBufferArr = this.A03;
                        outputBuffer = byteBufferArr != null ? byteBufferArr[iDequeueOutputBuffer] : null;
                    }
                    rb6 = new RB6(iDequeueOutputBuffer, outputBuffer, bufferInfo);
                    AbstractC53794QbQ.A02(" MediaCodecWrapper.dequeueOutputBuffer done buffer ts: ", rb6.A00.presentationTimeUs);
                    this.A04++;
                } else {
                    rb6 = null;
                    if (iDequeueOutputBuffer != -3) {
                        if (iDequeueOutputBuffer == -2) {
                            if (c51346OrA != null) {
                                synchronized (c51346OrA.A09) {
                                    try {
                                        outputFormat = c51346OrA.A02;
                                        if (outputFormat == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            } else {
                                outputFormat = this.A05.getOutputFormat();
                                C24750yX.A0F(outputFormat);
                            }
                            this.A00 = outputFormat;
                            this.A01 = AbstractC10760Rg.A0Z(this.A01, C18N.A0x(Locale.US, "New output format: %s", Arrays.copyOf(new Object[]{outputFormat}, 1)));
                            RB6 rb62 = new RB6(-1, null, null);
                            rb62.A01 = true;
                            return rb62;
                        }
                        return rb6;
                    }
                    AbstractC53794QbQ.A01(" MediaCodecWrapper.buffersChanged()");
                    this.A03 = this.A05.getOutputBuffers();
                }
                AbstractC53794QbQ.A00();
                return rb6;
            } catch (Throwable th2) {
                String strA0s = AbstractC50865Og0.A0s(th2);
                StringBuilder sb = this.A09;
                sb.append(AbstractC10760Rg.A0S("tid:", ',', Process.myTid()));
                EnumC52176Peg enumC52176Peg = this.A08 == C0RG.A00 ? EnumC52176Peg.A02 : EnumC52176Peg.A04;
                List listA00 = AbstractC17540ka.A00();
                C03R c03r = (C03R) AbstractC50863Ofy.A0o(AbstractC17540ka.A00, this.A05.hashCode());
                if (c03r == null || (enumC17420kO = (EnumC17420kO) c03r.first) == null || (str = enumC17420kO.state) == null) {
                    str = XplatRemoteAsset.UNKNOWN;
                }
                long j2 = AbstractC17580ke.A04.get() - AbstractC17580ke.A05.get();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Codec info: ");
                sbA0k.append(this.A01);
                sbA0k.append(" state: ");
                sbA0k.append(str);
                AbstractC36438HSt.A1X(" unreleased: ", sbA0k, listA00);
                sbA0k.append(" list: ");
                sbA0k.append(listA00);
                sbA0k.append(" cross check counter: ");
                sbA0k.append(j2);
                sbA0k.append(" dequeueCounter: ");
                sbA0k.append(this.A04);
                sbA0k.append(" methodInvocationList: ");
                sbA0k.append((Object) sb);
                sbA0k.append(" mediaCodecException: ");
                sbA0k.append(strA0s);
                throw new C52307PkM(enumC52176Peg, AnonymousClass001.A0g(sbA0k, ' '), th2);
            }
        } finally {
            AbstractC53794QbQ.A00();
        }
    }

    public final void A03() {
        StringBuilder sb = this.A09;
        sb.append("flushB,");
        MediaCodec mediaCodec = this.A05;
        mediaCodec.flush();
        C51346OrA c51346OrA = this.A07;
        if (c51346OrA != null) {
            synchronized (c51346OrA.A09) {
                c51346OrA.A00++;
                Handler handler = c51346OrA.A04;
                if (handler == null) {
                    throw AnonymousClass001.A0O();
                }
                handler.post(new ROM(c51346OrA));
            }
            mediaCodec.start();
        }
        sb.append("flushE,");
    }

    public final void A04() {
        StringBuilder sb = this.A09;
        sb.append(AbstractC10760Rg.A0S("tid:", ',', Process.myTid()));
        sb.append("startB,");
        MediaCodec mediaCodec = this.A05;
        mediaCodec.start();
        if (this.A07 == null) {
            if (this.A06 == null) {
                sb.append(AbstractC10760Rg.A0S("tid:", ',', Process.myTid()));
                sb.append("getInputBuffersB,");
                this.A02 = mediaCodec.getInputBuffers();
                sb.append("getInputBuffersE,");
            }
            sb.append(AbstractC10760Rg.A0S("tid:", ',', Process.myTid()));
            sb.append("getOutputBuffersB,");
            this.A03 = mediaCodec.getOutputBuffers();
            sb.append("getOutputBuffersE,");
        }
        sb.append("startE,");
    }

    public final void A05() throws Throwable {
        StringBuilder sb = this.A09;
        sb.append(AbstractC10760Rg.A0S("tid:", ',', Process.myTid()));
        sb.append("stopB,");
        QZR qzr = new QZR();
        C51346OrA c51346OrA = this.A07;
        if (c51346OrA != null) {
            synchronized (c51346OrA.A09) {
                c51346OrA.A06 = true;
                c51346OrA.A07.quit();
                C51346OrA.A00(c51346OrA);
            }
        }
        MediaCodec mediaCodec = this.A05;
        try {
            mediaCodec.stop();
        } catch (Exception unused) {
            if (this.A0D) {
                try {
                    Thread.sleep(this.A0C);
                    mediaCodec.stop();
                } catch (Exception unused2) {
                }
            }
        }
        (this.A0D ? new P64(mediaCodec, qzr, this.A0C) : new P65(qzr, mediaCodec, 2)).A00();
        this.A02 = null;
        this.A03 = null;
        this.A00 = null;
        Surface surface = this.A06;
        if (surface != null) {
            surface.release();
        }
        Throwable th = qzr.A00;
        if (th != null) {
            throw th;
        }
        sb.append("stopE,");
    }

    public final void A06(RB6 rb6) throws MediaCodec.CryptoException {
        MediaCodec mediaCodec = this.A05;
        int i = rb6.A02;
        MediaCodec.BufferInfo bufferInfo = rb6.A00;
        mediaCodec.queueInputBuffer(i, bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
    }

    public final void A07(RB6 rb6, boolean z) {
        AbstractC53794QbQ.A02(" MediaCodecWrapper.releaseOutputBuffer ts: ", rb6.A00.presentationTimeUs);
        int i = rb6.A02;
        if (i >= 0) {
            this.A05.releaseOutputBuffer(i, z);
        }
        AbstractC53794QbQ.A00();
    }
}
