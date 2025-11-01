package p000X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.ffmpeg.FFMpegAVStream;
import com.facebook.ffmpeg.FFMpegBadDataException;
import com.facebook.ffmpeg.FFMpegBufferInfo;
import com.facebook.ffmpeg.FFMpegMediaFormat;
import com.facebook.ffmpeg.FFMpegMediaMuxer;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qnh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54070Qnh {
    public static final Q8J A0N = new Q8J();
    public static final int[] A0O = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000};
    public long A00;
    public long A01;
    public MediaCodec A02;
    public MediaCodec A03;
    public FFMpegAVStream A04;
    public InterfaceC55824RqK A05;
    public InterfaceC55725RnQ A06;
    public InterfaceC56022RuS A07;
    public C53744QaA A08;
    public C53862QhZ A09;
    public File A0A;
    public WritableByteChannel A0B;
    public boolean A0C;
    public ByteBuffer[] A0D;
    public FFMpegBufferInfo A0E;
    public FFMpegMediaMuxer A0F;
    public FileOutputStream A0G;
    public ByteBuffer A0H;
    public boolean A0I;
    public ByteBuffer[] A0J;
    public final byte[] A0M = new byte[7];
    public final MediaCodec.BufferInfo A0K = new MediaCodec.BufferInfo();
    public final MediaCodec.BufferInfo A0L = new MediaCodec.BufferInfo();

    public static final void A00(C54070Qnh c54070Qnh) {
        if (c54070Qnh.A0C) {
            c54070Qnh.A0H = ByteBuffer.allocateDirect(Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
            c54070Qnh.A0E = new FFMpegBufferInfo();
            C117345fP c117345fP = AbstractC53315QBw.A00;
            File file = c54070Qnh.A0A;
            if (file == null) {
                throw AnonymousClass001.A0O();
            }
            FFMpegMediaMuxer fFMpegMediaMuxer = new FFMpegMediaMuxer(c117345fP, file.getCanonicalPath(), false);
            c54070Qnh.A0F = fFMpegMediaMuxer;
            fFMpegMediaMuxer.initialize();
        } else {
            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(c54070Qnh.A0A);
            c54070Qnh.A0G = fileOutputStreamA0b;
            c54070Qnh.A0B = fileOutputStreamA0b.getChannel();
        }
        c54070Qnh.A0I = false;
    }

    public static final void A01(C54070Qnh c54070Qnh) throws Throwable {
        if (c54070Qnh.A0I) {
            return;
        }
        QZR qzr = new QZR();
        MediaCodec mediaCodec = c54070Qnh.A02;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (Throwable th) {
                QZR.A00(qzr, th);
            }
        }
        new P65(qzr, c54070Qnh.A02, 2).A00();
        MediaCodec mediaCodec2 = c54070Qnh.A03;
        if (mediaCodec2 != null) {
            try {
                mediaCodec2.stop();
            } catch (Throwable th2) {
                QZR.A00(qzr, th2);
            }
        }
        new P65(qzr, c54070Qnh.A03, 2).A00();
        new P65(qzr, c54070Qnh.A07, 1).A00();
        if (c54070Qnh.A0C) {
            try {
                FFMpegMediaMuxer fFMpegMediaMuxer = c54070Qnh.A0F;
                if (fFMpegMediaMuxer == null) {
                    throw AnonymousClass001.A0O();
                }
                fFMpegMediaMuxer.A02();
            } catch (Throwable th3) {
                QZR.A00(qzr, th3);
            }
        } else {
            WritableByteChannel writableByteChannel = c54070Qnh.A0B;
            if (writableByteChannel != null) {
                try {
                    writableByteChannel.close();
                } catch (Throwable th4) {
                    QZR.A00(qzr, th4);
                }
            }
            FileOutputStream fileOutputStream = c54070Qnh.A0G;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        }
        InterfaceC55824RqK interfaceC55824RqK = c54070Qnh.A05;
        if (interfaceC55824RqK != null) {
            interfaceC55824RqK.destroy();
        }
        c54070Qnh.A0I = true;
        qzr.A02();
    }

    public static final void A02(C54070Qnh c54070Qnh, int i, byte[] bArr, int i2) throws IOException {
        Object next;
        MediaCodec mediaCodec = c54070Qnh.A03;
        if (mediaCodec != null) {
            QZR qzr = new QZR();
            try {
                mediaCodec.release();
            } catch (Throwable th) {
                QZR.A00(qzr, th);
            }
        }
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("audio/mp4a-latm");
        C24750yX.A0C(mediaCodecCreateEncoderByType);
        c54070Qnh.A03 = mediaCodecCreateEncoderByType;
        C53862QhZ c53862QhZ = c54070Qnh.A09;
        if (c53862QhZ == null) {
            throw AnonymousClass001.A0O();
        }
        int i3 = c53862QhZ.A00;
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", i, i2);
        C24750yX.A0C(mediaFormatCreateAudioFormat);
        mediaFormatCreateAudioFormat.setInteger(TraceFieldType.Bitrate, i3);
        mediaFormatCreateAudioFormat.setInteger("sample-rate", i);
        mediaFormatCreateAudioFormat.setInteger("channel-count", i2);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("max-input-size", 64000);
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
        bArr[0] = -1;
        bArr[1] = -15;
        int[] iArr = A0O;
        C24750yX.A0G(iArr, 0);
        Iterator it = new C066307b(0, 11).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (i == iArr[AnonymousClass001.A01(next)]) {
                    break;
                }
            }
        }
        byte bA03 = (byte) C18P.A03((Number) next);
        byte b = (byte) i2;
        byte b2 = (byte) (1 << 6);
        bArr[2] = b2;
        byte b3 = (byte) ((bA03 << 2) | b2);
        bArr[2] = b3;
        bArr[2] = (byte) (b3 | (b >> 2));
        bArr[3] = (byte) ((b & 3) << 6);
        bArr[4] = 0;
        bArr[5] = 0;
        bArr[6] = -4;
        mediaCodecCreateEncoderByType.start();
        c54070Qnh.A0D = mediaCodecCreateEncoderByType.getInputBuffers();
        c54070Qnh.A0J = mediaCodecCreateEncoderByType.getOutputBuffers();
    }

    public static final void A03(C54070Qnh c54070Qnh, MediaCodec.BufferInfo bufferInfo, MediaFormat mediaFormat, byte[] bArr, float f, int i) throws MediaCodec.CryptoException, IOException, C52300PkE {
        A04(c54070Qnh, bufferInfo, bArr);
        int integer = mediaFormat.getInteger("channel-count");
        C53862QhZ c53862QhZ = c54070Qnh.A09;
        if (c53862QhZ == null) {
            throw AnonymousClass001.A0O();
        }
        int i2 = (i * c53862QhZ.A01) / integer;
        ByteBuffer byteBuffer = C53744QaA.A02;
        int integer2 = mediaFormat.getInteger("sample-rate");
        C53230Q8d c53230Q8d = new C53230Q8d();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c54070Qnh.A08 = new C53744QaA(c53230Q8d, f, 1.0f, integer2, i2, integer);
    }

    public static final void A04(C54070Qnh c54070Qnh, MediaCodec.BufferInfo bufferInfo, byte[] bArr) throws MediaCodec.CryptoException, IOException, C52300PkE {
        while (true) {
            C53744QaA c53744QaA = c54070Qnh.A08;
            if (c53744QaA == null || c53744QaA.A01.A04 == 0) {
                return;
            }
            MediaCodec mediaCodec = c54070Qnh.A03;
            if (mediaCodec == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer[] byteBufferArr = c54070Qnh.A0D;
                if (byteBufferArr == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ByteBuffer byteBuffer = byteBufferArr[iDequeueInputBuffer];
                C53744QaA c53744QaA2 = c54070Qnh.A08;
                if (c53744QaA2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                byteBuffer.clear();
                int iPosition = 0;
                Qly qly = c53744QaA2.A01;
                if (qly.A04 != 0) {
                    ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
                    int iPosition2 = shortBufferAsShortBuffer.position();
                    qly.A05(shortBufferAsShortBuffer);
                    iPosition = (shortBufferAsShortBuffer.position() - iPosition2) * 2;
                }
                mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, iPosition, 0L, 1);
            }
            A06(bufferInfo, c54070Qnh, bArr);
        }
    }

    public static final void A05(C54070Qnh c54070Qnh, C54044Qmv c54044Qmv, InterfaceC56022RuS interfaceC56022RuS, File file) throws P6G {
        if (c54044Qmv != null) {
            interfaceC56022RuS.CyD(c54044Qmv);
        } else {
            if (file == null) {
                throw new P6G("No data source provided");
            }
            interfaceC56022RuS.CyE(file);
            interfaceC56022RuS.D5o(new C51764P1g(TimeUnit.MILLISECONDS, c54070Qnh.A01, c54070Qnh.A00));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: FFMpegBadDataException | IOException -> 0x009d, TryCatch #2 {FFMpegBadDataException | IOException -> 0x009d, blocks: (B:17:0x0034, B:19:0x0038, B:21:0x0059, B:22:0x005c, B:24:0x0060, B:26:0x0071, B:30:0x0081, B:37:0x009c, B:31:0x0086, B:33:0x008a, B:36:0x0098, B:34:0x008e, B:27:0x0075, B:29:0x0079, B:35:0x0093), top: B:76:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0086 A[Catch: FFMpegBadDataException | IOException -> 0x009d, TryCatch #2 {FFMpegBadDataException | IOException -> 0x009d, blocks: (B:17:0x0034, B:19:0x0038, B:21:0x0059, B:22:0x005c, B:24:0x0060, B:26:0x0071, B:30:0x0081, B:37:0x009c, B:31:0x0086, B:33:0x008a, B:36:0x0098, B:34:0x008e, B:27:0x0075, B:29:0x0079, B:35:0x0093), top: B:76:0x0034 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A06(MediaCodec.BufferInfo bufferInfo, C54070Qnh c54070Qnh, byte[] bArr) throws IOException, C52300PkE {
        IllegalStateException illegalStateExceptionA0P;
        MediaCodec mediaCodec = c54070Qnh.A03;
        if (mediaCodec == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
        boolean z = false;
        while (iDequeueOutputBuffer != -1) {
            if (iDequeueOutputBuffer >= 0) {
                ByteBuffer[] byteBufferArr = c54070Qnh.A0J;
                if (byteBufferArr == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ByteBuffer byteBuffer = byteBufferArr[iDequeueOutputBuffer];
                AbstractC50865Og0.A1I(bufferInfo, byteBuffer);
                if ((bufferInfo.flags & 2) == 0) {
                    FFMpegBufferInfo fFMpegBufferInfo = c54070Qnh.A0E;
                    if (fFMpegBufferInfo == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ByteBuffer byteBuffer2 = c54070Qnh.A0H;
                    if (byteBuffer2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    AbstractC50865Og0.A1H((bufferInfo.size - bufferInfo.offset) + 7, bArr);
                    try {
                        if (c54070Qnh.A0C) {
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                            byteBuffer2.clear();
                            C24750yX.A0F(byteBufferWrap);
                            C24750yX.A0G(byteBufferWrap, 0);
                            AbstractC50867Og2.A16(byteBuffer2, byteBufferWrap);
                            int iRemaining = byteBuffer2.remaining();
                            fFMpegBufferInfo.offset = 0;
                            fFMpegBufferInfo.size = iRemaining;
                            fFMpegBufferInfo.presentationTimeUs = 0L;
                            fFMpegBufferInfo.flags = 1;
                            FFMpegAVStream fFMpegAVStream = c54070Qnh.A04;
                            if (fFMpegAVStream == null) {
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                throw illegalStateExceptionA0P;
                            }
                            fFMpegAVStream.writeFrame(fFMpegBufferInfo, byteBuffer2);
                            if (c54070Qnh.A0C) {
                                WritableByteChannel writableByteChannel = c54070Qnh.A0B;
                                if (writableByteChannel == null) {
                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                    throw illegalStateExceptionA0P;
                                }
                                writableByteChannel.write(byteBuffer);
                            } else {
                                int i = bufferInfo.offset;
                                int i2 = bufferInfo.size;
                                fFMpegBufferInfo.offset = i;
                                fFMpegBufferInfo.size = i2;
                                fFMpegBufferInfo.presentationTimeUs = 0L;
                                fFMpegBufferInfo.flags = 1;
                                FFMpegAVStream fFMpegAVStream2 = c54070Qnh.A04;
                                if (fFMpegAVStream2 == null) {
                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                    throw illegalStateExceptionA0P;
                                }
                                fFMpegAVStream2.writeFrame(fFMpegBufferInfo, byteBuffer);
                            }
                        } else {
                            WritableByteChannel writableByteChannel2 = c54070Qnh.A0B;
                            if (writableByteChannel2 == null) {
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                throw illegalStateExceptionA0P;
                            }
                            writableByteChannel2.write(ByteBuffer.wrap(bArr));
                            if (c54070Qnh.A0C) {
                            }
                        }
                    } catch (FFMpegBadDataException | IOException unused) {
                    }
                }
                if ((bufferInfo.flags & 4) != 0) {
                    z = true;
                }
                byteBuffer.clear();
                mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
            } else if (iDequeueOutputBuffer == -3) {
                c54070Qnh.A0J = mediaCodec.getOutputBuffers();
            } else if (iDequeueOutputBuffer == -2) {
                MediaFormat outputFormat = mediaCodec.getOutputFormat();
                C24750yX.A0C(outputFormat);
                FFMpegMediaMuxer fFMpegMediaMuxer = c54070Qnh.A0F;
                if (fFMpegMediaMuxer == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (c54070Qnh.A0C) {
                    try {
                        FFMpegAVStream fFMpegAVStreamA00 = fFMpegMediaMuxer.A00(FFMpegMediaFormat.toFFMpegMediaFormat(outputFormat), -1);
                        C24750yX.A0C(fFMpegAVStreamA00);
                        c54070Qnh.A04 = fFMpegAVStreamA00;
                        fFMpegMediaMuxer.A01();
                        ByteBuffer byteBuffer3 = outputFormat.getByteBuffer("csd-0");
                        if (byteBuffer3 != null) {
                            FFMpegBufferInfo fFMpegBufferInfo2 = new FFMpegBufferInfo();
                            int iLimit = byteBuffer3.limit();
                            fFMpegBufferInfo2.offset = 0;
                            fFMpegBufferInfo2.size = iLimit;
                            fFMpegBufferInfo2.presentationTimeUs = 0L;
                            fFMpegBufferInfo2.flags = 2;
                            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
                            byteBufferAllocateDirect.clear();
                            AbstractC50867Og2.A16(byteBufferAllocateDirect, byteBuffer3);
                            try {
                                fFMpegAVStreamA00.writeFrame(fFMpegBufferInfo2, byteBufferAllocateDirect);
                            } catch (Exception e) {
                                throw new C52300PkE("Error in writing CSD data", e);
                            }
                        } else {
                            continue;
                        }
                    } catch (Exception unused2) {
                        continue;
                    }
                } else {
                    continue;
                }
            } else {
                continue;
            }
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009b, code lost:
    
        p000X.QZR.A00(r4, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A07(C53862QhZ c53862QhZ, File file, long j) throws C52313PkT {
        int iDequeueInputBuffer;
        long j2;
        MediaCodec mediaCodec;
        int i;
        int i2;
        int i3;
        this.A09 = c53862QhZ;
        this.A0A = file;
        String name = file.getName();
        C24750yX.A0C(name);
        if (AbstractC44810L6p.A1a(".mp4", name)) {
            this.A0C = true;
        }
        A00(this);
        if (c53862QhZ.A00 == -1) {
            c53862QhZ.A00 = 32000;
        }
        QZR qzr = new QZR();
        try {
            try {
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                byte[] bArr = new byte[7];
                int i4 = c53862QhZ.A03;
                int i5 = c53862QhZ.A01;
                long jA07 = AbstractC93734aB.A07(i4 * j * i5);
                A02(this, i4, bArr, i5);
                byte[] bArr2 = new byte[EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH];
                long j3 = 0;
                do {
                    MediaCodec mediaCodec2 = this.A03;
                    if (mediaCodec2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (j3 >= jA07) {
                        iDequeueInputBuffer = mediaCodec2.dequeueInputBuffer(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                        if (iDequeueInputBuffer >= 0) {
                            j2 = 0;
                            i3 = 4;
                            i2 = 0;
                            mediaCodec = mediaCodec2;
                            i = 0;
                            mediaCodec.queueInputBuffer(iDequeueInputBuffer, i, i2, j2, i3);
                        }
                    } else {
                        iDequeueInputBuffer = mediaCodec2.dequeueInputBuffer(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                        if (iDequeueInputBuffer >= 0) {
                            j3 += OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
                            ByteBuffer[] byteBufferArr = this.A0D;
                            if (byteBufferArr == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            ByteBuffer byteBuffer = byteBufferArr[iDequeueInputBuffer];
                            byteBuffer.clear();
                            byteBuffer.position(0);
                            byteBuffer.put(bArr2);
                            j2 = 0;
                            mediaCodec = mediaCodec2;
                            i = 0;
                            i2 = 2048;
                            i3 = 1;
                            mediaCodec.queueInputBuffer(iDequeueInputBuffer, i, i2, j2, i3);
                        }
                    }
                } while (!A06(bufferInfo, this, bArr));
                A01(this);
                Throwable th = qzr.A01;
                if (th != null) {
                    throw new C52313PkT("generateSilentAudioFileForVideo failed", th);
                }
            } catch (Exception e) {
                QZR.A00(qzr, e);
                try {
                    A01(this);
                } catch (Throwable th2) {
                    QZR.A00(qzr, th2);
                }
                Throwable th3 = qzr.A01;
                if (th3 != null) {
                    throw new C52313PkT("generateSilentAudioFileForVideo failed", th3);
                }
            }
        } catch (Throwable th4) {
            try {
                A01(this);
            } catch (Throwable th5) {
                QZR.A00(qzr, th5);
            }
            Throwable th6 = qzr.A01;
            if (th6 == null) {
                throw th4;
            }
            throw new C52313PkT("generateSilentAudioFileForVideo failed", th6);
        }
    }
}
