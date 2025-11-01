package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.nio.ByteBuffer;
import org.webrtc.JavaI420Buffer;
import org.webrtc.Logging;
import org.webrtc.NV12Buffer;
import org.webrtc.RefCountDelegate;
import org.webrtc.VideoFrame;
import org.webrtc.YuvHelper;
import org.webrtc.legacy.MediaCodecVideoDecoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.RcI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55196RcI extends Thread {
    public static final String __redex_internal_original_name = "AndroidVideoDecoder$1";
    public final /* synthetic */ C55154RbK A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55196RcI(C55154RbK c55154RbK) {
        super("AndroidVideoDecoder.outputThread");
        this.A00 = c55154RbK;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        MediaCodec.BufferInfo bufferInfo;
        int iDequeueOutputBuffer;
        int integer;
        int integer2;
        int i;
        int i2;
        Integer numValueOf;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        VideoFrame.I420Buffer i420;
        C55154RbK c55154RbK = this.A00;
        c55154RbK.A0G = new C53524QMp();
        while (c55154RbK.A0P) {
            c55154RbK.A0G.A00();
            try {
                bufferInfo = new MediaCodec.BufferInfo();
                iDequeueOutputBuffer = c55154RbK.A0D.A00.dequeueOutputBuffer(bufferInfo, 100000L);
            } catch (IllegalStateException e) {
                Logging.m495e("AndroidVideoDecoder", "deliverDecodedFrame failed", e);
            }
            if (iDequeueOutputBuffer == -2) {
                MediaFormat outputFormat = c55154RbK.A0D.A00.getOutputFormat();
                c55154RbK.A0G.A00();
                Logging.m493d("AndroidVideoDecoder", AnonymousClass001.A0Z(outputFormat, "Decoder format changed: ", AnonymousClass001.A0k()));
                if (outputFormat.containsKey("crop-left") && outputFormat.containsKey(MediaCodecVideoDecoder.FORMAT_KEY_CROP_RIGHT) && outputFormat.containsKey(MediaCodecVideoDecoder.FORMAT_KEY_CROP_BOTTOM) && outputFormat.containsKey("crop-top")) {
                    integer = (outputFormat.getInteger(MediaCodecVideoDecoder.FORMAT_KEY_CROP_RIGHT) + 1) - outputFormat.getInteger("crop-left");
                    integer2 = (outputFormat.getInteger(MediaCodecVideoDecoder.FORMAT_KEY_CROP_BOTTOM) + 1) - outputFormat.getInteger("crop-top");
                } else {
                    integer = outputFormat.getInteger(Property.ICON_TEXT_FIT_WIDTH);
                    integer2 = outputFormat.getInteger(Property.ICON_TEXT_FIT_HEIGHT);
                }
                Object obj = c55154RbK.A08;
                synchronized (obj) {
                    try {
                        int i8 = c55154RbK.A06;
                        if (integer != i8 || integer2 != c55154RbK.A03) {
                            if (!c55154RbK.A0K) {
                                if (integer > 0 && integer2 > 0) {
                                    c55154RbK.A06 = integer;
                                    c55154RbK.A03 = integer2;
                                }
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Unexpected format dimensions. Configured ");
                                sbA0k.append(i8);
                                sbA0k.append("*");
                                sbA0k.append(c55154RbK.A03);
                                C18P.A1M(". New ", "*", sbA0k, integer, integer2);
                                Logging.m497w("AndroidVideoDecoder", AnonymousClass001.A0e(". Skip it", sbA0k));
                            } else if (!c55154RbK.A0J || (i = c55154RbK.A02) < integer || (i2 = c55154RbK.A01) < integer2) {
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                sbA0k2.append("Unexpected size change. Configured ");
                                sbA0k2.append(i8);
                                sbA0k2.append("*");
                                sbA0k2.append(c55154RbK.A03);
                                C18P.A1M(". New ", "*", sbA0k2, integer, integer2);
                                RuntimeException runtimeExceptionA0T = AnonymousClass001.A0T(sbA0k2.toString());
                                c55154RbK.A0G.A00();
                                c55154RbK.A0P = false;
                                c55154RbK.A0O = runtimeExceptionA0T;
                            } else {
                                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                                sbA0k3.append("Size change allowed with adaptive playback. Configured ");
                                sbA0k3.append(i);
                                sbA0k3.append("*");
                                sbA0k3.append(i2);
                                AbstractC50864Ofz.A1R(". Current ", "*", sbA0k3, i8);
                                sbA0k3.append(c55154RbK.A03);
                                C18P.A1M(". New ", "*", sbA0k3, integer, integer2);
                                Logging.m493d("AndroidVideoDecoder", sbA0k3.toString());
                                c55154RbK.A06 = integer;
                                c55154RbK.A03 = integer2;
                            }
                        }
                        if (c55154RbK.A0E == null && outputFormat.containsKey("color-format")) {
                            int integer3 = outputFormat.getInteger("color-format");
                            c55154RbK.A00 = integer3;
                            Logging.m493d("AndroidVideoDecoder", AbstractC10760Rg.A0Z("Color: 0x", Integer.toHexString(integer3)));
                            int i9 = c55154RbK.A00;
                            int[] iArr = AbstractC51282OpH.A00;
                            int i10 = 0;
                            while (iArr[i10] != i9) {
                                i10++;
                                if (i10 >= 7) {
                                    IllegalStateException illegalStateExceptionA0V = C18O.A0V("Unsupported color format: ", i9);
                                    c55154RbK.A0G.A00();
                                    c55154RbK.A0P = false;
                                    c55154RbK.A0O = illegalStateExceptionA0V;
                                    break;
                                }
                            }
                        }
                        synchronized (obj) {
                            try {
                                if (outputFormat.containsKey(MediaCodecVideoDecoder.FORMAT_KEY_STRIDE)) {
                                    c55154RbK.A05 = outputFormat.getInteger(MediaCodecVideoDecoder.FORMAT_KEY_STRIDE);
                                }
                                if (outputFormat.containsKey(MediaCodecVideoDecoder.FORMAT_KEY_SLICE_HEIGHT)) {
                                    c55154RbK.A04 = outputFormat.getInteger(MediaCodecVideoDecoder.FORMAT_KEY_SLICE_HEIGHT);
                                }
                                Logging.m493d("AndroidVideoDecoder", AbstractC10760Rg.A0C(c55154RbK.A05, c55154RbK.A04, "Frame stride and slice height: ", " x "));
                                c55154RbK.A05 = Math.max(c55154RbK.A06, c55154RbK.A05);
                                c55154RbK.A04 = Math.max(c55154RbK.A03, c55154RbK.A04);
                            } catch (Throwable th) {
                                th = th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } else if (iDequeueOutputBuffer < 0) {
                Logging.m496v("AndroidVideoDecoder", AbstractC10760Rg.A0V("dequeueOutputBuffer returned ", iDequeueOutputBuffer));
            } else {
                C52512Poe c52512Poe = (C52512Poe) c55154RbK.A0B.poll();
                if (c52512Poe != null) {
                    numValueOf = Integer.valueOf((int) (SystemClock.elapsedRealtime() - c52512Poe.A01));
                    i3 = c52512Poe.A00;
                } else {
                    numValueOf = null;
                    i3 = 0;
                }
                c55154RbK.A0K = true;
                if (c55154RbK.A0E != null) {
                    C55154RbK.A02(bufferInfo, numValueOf, c55154RbK, iDequeueOutputBuffer, i3);
                } else {
                    synchronized (c55154RbK.A08) {
                        try {
                            i4 = c55154RbK.A06;
                            i5 = c55154RbK.A03;
                            i6 = c55154RbK.A05;
                            i7 = c55154RbK.A04;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    int i11 = bufferInfo.size;
                    if (i11 < ((i4 * i5) * 3) / 2) {
                        Logging.m494e("AndroidVideoDecoder", AbstractC10760Rg.A0V("Insufficient output buffer size: ", i11));
                    } else {
                        if (i11 < ((i6 * i5) * 3) / 2 && i7 == i5 && i6 > i4) {
                            i6 = (i11 * 2) / (i5 * 3);
                        }
                        ByteBuffer outputBuffer = c55154RbK.A0D.A00.getOutputBuffer(iDequeueOutputBuffer);
                        AbstractC50865Og0.A1I(bufferInfo, outputBuffer);
                        ByteBuffer byteBufferSlice = outputBuffer.slice();
                        if (c55154RbK.A00 != 19) {
                            NV12Buffer nV12Buffer = new NV12Buffer();
                            nV12Buffer.A03 = i4;
                            nV12Buffer.A00 = i5;
                            nV12Buffer.A02 = i6;
                            nV12Buffer.A01 = i7;
                            nV12Buffer.A04 = byteBufferSlice;
                            nV12Buffer.A05 = new RefCountDelegate(null);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            i420 = nV12Buffer.toI420();
                        } else {
                            if (i6 % 2 != 0) {
                                th = AnonymousClass001.A0J(AbstractC10760Rg.A0V("Stride is not divisible by two: ", i6));
                                throw th;
                            }
                            int i12 = (i4 + 1) / 2;
                            int i13 = i7 % 2;
                            int i14 = i13 == 0 ? (i5 + 1) / 2 : i5 / 2;
                            int i15 = i6 / 2;
                            int i16 = i6 * i7;
                            int i17 = i15 * i14;
                            int i18 = i16 + ((i15 * i7) / 2);
                            int i19 = i18 + i17;
                            i420 = JavaI420Buffer.A00(i4, i5);
                            ByteBuffer byteBufferA0r = AbstractC50866Og1.A0r(byteBufferSlice, i6 * i5, 0);
                            ByteBuffer dataY = i420.getDataY();
                            int strideY = i420.getStrideY();
                            YuvHelper.A00(byteBufferA0r, "src");
                            YuvHelper.A00(dataY, "dst");
                            YuvHelper.nativeCopyPlane(byteBufferA0r, i6, dataY, strideY, i4, i5);
                            ByteBuffer byteBufferA0r2 = AbstractC50866Og1.A0r(byteBufferSlice, i16 + i17, i16);
                            ByteBuffer dataU = i420.getDataU();
                            int strideU = i420.getStrideU();
                            YuvHelper.A00(byteBufferA0r2, "src");
                            YuvHelper.A00(dataU, "dst");
                            int i20 = i14;
                            YuvHelper.nativeCopyPlane(byteBufferA0r2, i15, dataU, strideU, i12, i20);
                            if (i13 == 1) {
                                byteBufferSlice.position(i16 + ((i14 - 1) * i15));
                                ByteBuffer dataU2 = i420.getDataU();
                                dataU2.position(strideU * i14);
                                dataU2.put(byteBufferSlice);
                            }
                            ByteBuffer byteBufferA0r3 = AbstractC50866Og1.A0r(byteBufferSlice, i19, i18);
                            ByteBuffer dataV = i420.getDataV();
                            int strideV = i420.getStrideV();
                            YuvHelper.A00(byteBufferA0r3, "src");
                            YuvHelper.A00(dataV, "dst");
                            YuvHelper.nativeCopyPlane(byteBufferA0r3, i15, dataV, strideV, i12, i20);
                            if (i13 == 1) {
                                byteBufferSlice.position(i18 + (i15 * (i14 - 1)));
                                ByteBuffer dataV2 = i420.getDataV();
                                dataV2.position(strideV * i14);
                                dataV2.put(byteBufferSlice);
                            }
                        }
                        c55154RbK.A0D.A00.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        VideoFrame videoFrame = new VideoFrame(i420, i3, bufferInfo.presentationTimeUs * 1000);
                        c55154RbK.A0I.onDecodedFrame(videoFrame, numValueOf, null);
                        videoFrame.release();
                    }
                }
            }
        }
        c55154RbK.A0G.A00();
        Logging.m493d("AndroidVideoDecoder", "Releasing MediaCodec on output thread");
        try {
            c55154RbK.A0D.A00.stop();
        } catch (Exception e2) {
            Logging.m495e("AndroidVideoDecoder", "Media decoder stop failed", e2);
        }
        try {
            c55154RbK.A0D.A00.release();
        } catch (Exception e3) {
            Logging.m495e("AndroidVideoDecoder", "Media decoder release failed", e3);
            c55154RbK.A0O = e3;
        }
        Logging.m493d("AndroidVideoDecoder", "Release on output thread done");
    }
}
