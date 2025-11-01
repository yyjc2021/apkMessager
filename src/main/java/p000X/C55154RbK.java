package p000X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import com.facebook.proxygen.LigerSamplePolicy;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.TimeUnit;
import org.webrtc.EglBase$Context;
import org.webrtc.EncodedImage;
import org.webrtc.Logging;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoCodecStatus;
import org.webrtc.VideoDecoder;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import redex.C$StoreFenceHelper;

/* renamed from: X.RbK */
/* loaded from: classes10.dex */
public final class C55154RbK implements VideoSink, VideoDecoder {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public Surface A07;
    public Object A08;
    public Object A09;
    public String A0A;
    public BlockingDeque A0B;
    public EglBase$Context A0C;
    public C52418Pmz A0D;
    public QZ1 A0E;
    public C53524QMp A0F;
    public C53524QMp A0G;
    public EnumC51308Oq7 A0H;
    public VideoDecoder.Callback A0I;
    public boolean A0J;
    public boolean A0K;
    public Thread A0L;
    public C52511Pod A0M;
    public boolean A0N;
    public volatile Exception A0O;
    public volatile boolean A0P;

    private VideoCodecStatus A00() {
        if (!this.A0P) {
            Logging.m493d("AndroidVideoDecoder", "release: Decoder is not running.");
            return VideoCodecStatus.OK;
        }
        try {
            this.A0P = false;
            if (!ThreadUtils.joinUninterruptibly(this.A0L, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT)) {
                Logging.m495e("AndroidVideoDecoder", "Media decoder release timeout", new RuntimeException());
                return VideoCodecStatus.TIMEOUT;
            }
            if (this.A0O != null) {
                Logging.m495e("AndroidVideoDecoder", "Media decoder release error", AnonymousClass001.A0U(this.A0O));
                this.A0O = null;
                return VideoCodecStatus.ERROR;
            }
            this.A0D = null;
            this.A0L = null;
            this.A0B.clear();
            return VideoCodecStatus.OK;
        } finally {
            this.A0D = null;
            this.A0L = null;
            this.A0B.clear();
        }
    }

    private VideoCodecStatus A01(int i, int i2) throws InterruptedException, IOException {
        this.A0F.A00();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("initDecodeInternal name: ");
        String str = this.A0A;
        sbA0k.append(str);
        sbA0k.append(" type: ");
        EnumC51308Oq7 enumC51308Oq7 = this.A0H;
        sbA0k.append(enumC51308Oq7);
        sbA0k.append(" width: ");
        sbA0k.append(i);
        sbA0k.append(" height: ");
        sbA0k.append(i2);
        sbA0k.append(" color format: ");
        Logging.m493d("AndroidVideoDecoder", AbstractC93734aB.A1A(sbA0k, this.A00));
        if (this.A0L != null) {
            Logging.m494e("AndroidVideoDecoder", "initDecodeInternal called while the codec is already running");
        } else {
            this.A06 = i;
            this.A03 = i2;
            this.A05 = i;
            this.A04 = i2;
            this.A0K = false;
            this.A0N = true;
            try {
                MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                C52418Pmz c52418Pmz = new C52418Pmz();
                c52418Pmz.A00 = mediaCodecCreateByCodecName;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0D = c52418Pmz;
                try {
                    MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(enumC51308Oq7.mimeType, i, i2);
                    if (this.A0C == null) {
                        mediaFormatCreateVideoFormat.setInteger("color-format", this.A00);
                    }
                    C52418Pmz c52418Pmz2 = this.A0D;
                    c52418Pmz2.A00.configure(mediaFormatCreateVideoFormat, this.A07, (MediaCrypto) null, 0);
                    this.A0D.A00.start();
                    this.A02 = i;
                    this.A01 = i2;
                    this.A0P = true;
                    C55196RcI c55196RcI = new C55196RcI(this);
                    this.A0L = c55196RcI;
                    c55196RcI.start();
                    Logging.m493d("AndroidVideoDecoder", "initDecodeInternal done");
                    return VideoCodecStatus.OK;
                } catch (IllegalArgumentException | IllegalStateException e) {
                    Logging.m495e("AndroidVideoDecoder", "initDecode failed", e);
                    release();
                }
            } catch (IOException | IllegalArgumentException | IllegalStateException unused) {
                Logging.m494e("AndroidVideoDecoder", AbstractC10760Rg.A0Z("Cannot create media decoder ", str));
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
        }
        return VideoCodecStatus.FALLBACK_SOFTWARE;
    }

    public static void A02(MediaCodec.BufferInfo bufferInfo, Integer num, C55154RbK c55154RbK, int i, int i2) {
        int i3;
        int i4;
        C52418Pmz c52418Pmz;
        boolean z;
        synchronized (c55154RbK.A08) {
            i3 = c55154RbK.A06;
            i4 = c55154RbK.A03;
        }
        synchronized (c55154RbK.A09) {
            if (c55154RbK.A0M != null) {
                c52418Pmz = c55154RbK.A0D;
                z = false;
            } else {
                c55154RbK.A0E.A02(i3, i4);
                QZ1 qz1 = c55154RbK.A0E;
                qz1.A05.post(new RunnableC54902RSb(qz1, i2));
                long j = bufferInfo.presentationTimeUs;
                C52511Pod c52511Pod = new C52511Pod();
                c52511Pod.A00 = j;
                c52511Pod.A01 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c55154RbK.A0M = c52511Pod;
                c52418Pmz = c55154RbK.A0D;
                z = true;
            }
            c52418Pmz.A00.releaseOutputBuffer(i, z);
        }
    }

    @Override // org.webrtc.VideoDecoder
    public /* synthetic */ long createNative(long j) {
        return 0L;
    }

    @Override // org.webrtc.VideoDecoder
    public VideoCodecStatus decode(EncodedImage encodedImage, VideoDecoder.DecodeInfo decodeInfo) throws MediaCodec.CryptoException, InterruptedException, IOException {
        int i;
        int i2;
        String str;
        String strA0i;
        this.A0F.A00();
        C52418Pmz c52418Pmz = this.A0D;
        if (c52418Pmz == null || this.A0I == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("decode uninitalized, codec: ");
            sbA0k.append(c52418Pmz != null);
            sbA0k.append(", callback: ");
            Logging.m493d("AndroidVideoDecoder", AnonymousClass001.A0b(this.A0I, sbA0k));
            return VideoCodecStatus.UNINITIALIZED;
        }
        ByteBuffer byteBuffer = encodedImage.buffer;
        if (byteBuffer == null) {
            Logging.m494e("AndroidVideoDecoder", "decode() - no input data");
            return VideoCodecStatus.ERR_PARAMETER;
        }
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            Logging.m494e("AndroidVideoDecoder", "decode() - input buffer empty");
            return VideoCodecStatus.ERR_PARAMETER;
        }
        synchronized (this.A08) {
            i = this.A06;
            i2 = this.A03;
        }
        int i3 = encodedImage.encodedWidth;
        int i4 = encodedImage.encodedHeight;
        if (i3 * i4 > 0 && (i3 != i || i4 != i2)) {
            if (!this.A0J || i3 > this.A02 || i4 > this.A01) {
                this.A0F.A00();
                VideoCodecStatus videoCodecStatusA00 = A00();
                VideoCodecStatus videoCodecStatus = VideoCodecStatus.OK;
                if (videoCodecStatusA00 == videoCodecStatus) {
                    videoCodecStatusA00 = A01(i3, i4);
                }
                if (videoCodecStatusA00 != videoCodecStatus) {
                    return videoCodecStatusA00;
                }
            } else {
                this.A0N = true;
                Logging.m496v("AndroidVideoDecoder", "decode() - no reinit with adaptive playback enabled");
            }
        }
        if (this.A0N && encodedImage.frameType != EncodedImage.FrameType.VideoFrameKey) {
            Logging.m494e("AndroidVideoDecoder", "decode() - key frame required first");
            return VideoCodecStatus.NO_OUTPUT;
        }
        try {
            int iDequeueInputBuffer = this.A0D.A00.dequeueInputBuffer(500000L);
            if (iDequeueInputBuffer < 0) {
                Logging.m494e("AndroidVideoDecoder", "decode() - no HW buffers available; decoder falling behind");
                return VideoCodecStatus.ERROR;
            }
            try {
                ByteBuffer inputBuffer = this.A0D.A00.getInputBuffer(iDequeueInputBuffer);
                if (inputBuffer.capacity() < iRemaining) {
                    Logging.m494e("AndroidVideoDecoder", "decode() - HW buffer too small");
                    return VideoCodecStatus.ERROR;
                }
                inputBuffer.put(encodedImage.buffer);
                BlockingDeque blockingDeque = this.A0B;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int i5 = encodedImage.rotation;
                C52512Poe c52512Poe = new C52512Poe();
                c52512Poe.A01 = jElapsedRealtime;
                c52512Poe.A00 = i5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                blockingDeque.offer(c52512Poe);
                try {
                    this.A0D.A00.queueInputBuffer(iDequeueInputBuffer, 0, iRemaining, TimeUnit.NANOSECONDS.toMicros(encodedImage.captureTimeNs), 0);
                    if (this.A0N) {
                        this.A0N = false;
                    }
                    return VideoCodecStatus.OK;
                } catch (IllegalStateException e) {
                    Logging.m495e("AndroidVideoDecoder", "queueInputBuffer failed", e);
                    blockingDeque.pollLast();
                    return VideoCodecStatus.ERROR;
                }
            } catch (IllegalStateException e2) {
                e = e2;
                str = "AndroidVideoDecoder";
                strA0i = AbstractC10760Rg.A0i("getInputBuffer with index=", " failed", iDequeueInputBuffer);
                Logging.m495e(str, strA0i, e);
                return VideoCodecStatus.ERROR;
            }
        } catch (IllegalStateException e3) {
            e = e3;
            str = "AndroidVideoDecoder";
            strA0i = "dequeueInputBuffer failed";
        }
    }

    @Override // org.webrtc.VideoDecoder
    public String getImplementationName() {
        return this.A0A;
    }

    @Override // org.webrtc.VideoDecoder
    public VideoCodecStatus initDecode(VideoDecoder.Settings settings, VideoDecoder.Callback callback) {
        this.A0F = new C53524QMp();
        this.A0I = callback;
        EglBase$Context eglBase$Context = this.A0C;
        if (eglBase$Context != null) {
            QK6 qk6 = new QK6();
            Handler handlerA0A = AnonymousClass001.A0A(AbstractC50864Ofz.A0V("decoder-texture-thread"));
            QZ1 qz1 = (QZ1) ThreadUtils.invokeAtFrontUninterruptibly(handlerA0A, new RY0(qk6, handlerA0A, eglBase$Context, "decoder-texture-thread", 1));
            this.A0E = qz1;
            this.A07 = new Surface(qz1.A04);
            QZ1 qz12 = this.A0E;
            if (qz12.A09 != null || qz12.A0A != null) {
                throw AnonymousClass001.A0P("SurfaceTextureHelper listener has already been set.");
            }
            qz12.A0A = this;
            qz12.A05.post(qz12.A06);
        }
        return A01(settings.width, settings.height);
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        long j;
        Integer num;
        synchronized (this.A09) {
            C52511Pod c52511Pod = this.A0M;
            if (c52511Pod == null) {
                throw AnonymousClass001.A0P("Rendered texture metadata was null in onTextureFrameAvailable.");
            }
            j = c52511Pod.A00 * 1000;
            num = c52511Pod.A01;
            this.A0M = null;
        }
        this.A0I.onDecodedFrame(new VideoFrame(videoFrame.buffer, videoFrame.rotation, j), num, null);
    }

    @Override // org.webrtc.VideoDecoder
    public VideoCodecStatus release() throws InterruptedException {
        Logging.m493d("AndroidVideoDecoder", "release");
        VideoCodecStatus videoCodecStatusA00 = A00();
        Surface surface = this.A07;
        if (surface != null) {
            surface.release();
            this.A07 = null;
            QZ1 qz1 = this.A0E;
            Logging.m493d("SurfaceTextureHelper", "stopListening()");
            Handler handler = qz1.A05;
            handler.removeCallbacks(qz1.A06);
            ThreadUtils.invokeAtFrontUninterruptibly(handler, new RP4(qz1));
            QZ1 qz12 = this.A0E;
            Logging.m493d("SurfaceTextureHelper", "dispose()");
            ThreadUtils.invokeAtFrontUninterruptibly(qz12.A05, new RP5(qz12));
            this.A0E = null;
        }
        synchronized (this.A09) {
            this.A0M = null;
        }
        this.A0I = null;
        return videoCodecStatusA00;
    }
}
