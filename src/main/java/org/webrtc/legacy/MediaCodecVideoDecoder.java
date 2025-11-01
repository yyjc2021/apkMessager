package org.webrtc.legacy;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.view.Surface;
import com.facebook.proxygen.LigerSamplePolicy;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.webrtc.Logging;
import org.webrtc.legacy.SurfaceTextureHelper;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;

/* loaded from: classes10.dex */
public class MediaCodecVideoDecoder {
    public static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    public static final int DEQUEUE_INPUT_TIMEOUT = 500000;
    public static final String FORMAT_KEY_CROP_BOTTOM = "crop-bottom";
    public static final String FORMAT_KEY_CROP_RIGHT = "crop-right";
    public static final String FORMAT_KEY_SLICE_HEIGHT = "slice-height";
    public static final String FORMAT_KEY_STRIDE = "stride";
    public static final String H264_MIME_TYPE = "video/avc";
    public static final String H265_MIME_TYPE = "video/hevc";
    public static final int MAX_FATAL_CODEC_ERRORS = 3;
    public static final int MAX_QUEUED_OUTPUTBUFFERS = 3;
    public static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 5000;
    public static final String TAG = "MediaCodecVideoDecoder";
    public static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    public static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    public static MediaCodecVideoDecoderErrorCallback errorCallback;
    public static int sCodecErrors;
    public int colorFormat;
    public int droppedFrames;
    public boolean hasDecodedFirstFrame;
    public int height;
    public ByteBuffer[] inputBuffers;
    public MediaCodec mediaCodec;
    public Thread mediaCodecThread;
    public ByteBuffer[] outputBuffers;
    public int sliceHeight;
    public int stride;
    public SurfaceTextureHelper surfaceTextureHelper;
    public TextureListener textureListener;
    public boolean useSurface;
    public int width;
    public static final float[] EMPTY_TRANSFORM_MATRIX = new float[0];
    public static final String[] SUPPORTED_VP8_HW_CODEC_PREFIXES = {"OMX.qcom.", "OMX.Nvidia.", "OMX.Exynos.", "OMX.Intel."};
    public static final String[] SUPPORTED_VP8_SW_CODEC_PREFIXES = {"OMX.google."};
    public static final String[] SUPPORTED_VP9_HW_CODEC_PREFIXES = {"OMX.qcom.", "OMX.Exynos.", "OMX.MTK."};
    public static final String[] SUPPORTED_H264_HW_CODEC_PREFIXES = {"OMX.qcom.", "OMX.Exynos.", "OMX.Intel.", "OMX.MTK.", "OMX.SEC.", "OMX.IMG.MSVDX.Decoder."};
    public static final String[] SUPPORTED_H264_SW_CODEC_PREFIXES = {"OMX.google."};
    public static final String[] SUPPORTED_H265_HW_CODEC_PREFIXES = {"OMX.qcom."};
    public static final int COLOR_QCOM_FORMATYVU420PackedSemiPlanar32m4ka = 2141391873;
    public static final int COLOR_QCOM_FORMATYVU420PackedSemiPlanar16m4ka = 2141391874;
    public static final int COLOR_QCOM_FORMATYVU420PackedSemiPlanar64x32Tile2m8ka = 2141391875;
    public static final List SUPPORTED_COLOR_LIST = Arrays.asList(19, 21, 2141391872, Integer.valueOf(COLOR_QCOM_FORMATYVU420PackedSemiPlanar32m4ka), Integer.valueOf(COLOR_QCOM_FORMATYVU420PackedSemiPlanar16m4ka), Integer.valueOf(COLOR_QCOM_FORMATYVU420PackedSemiPlanar64x32Tile2m8ka), 2141391876);
    public final Queue decodeStartTimeMs = C18N.A11();
    public Surface surface = null;
    public final Queue dequeuedSurfaceOutputBuffers = C18N.A11();
    public boolean isInitialized = false;
    public DecoderProperties decoderProperties = null;
    public boolean isResolutionOverridden = false;

    public class DecodedOutputBuffer {
        public final long decStartTimeMs;
        public final long decodeTimeMs;
        public final long firstPacketTimeMs;
        public final int index;
        public final long ntpTimeStampMs;
        public final int offset;
        public ByteBuffer outputBuffer;
        public final long presentationTimeStampMs;
        public final int size;
        public final long timeStampMs;

        public DecodedOutputBuffer(int i, int i2, int i3, long j, long j2, long j3, long j4, long j5, long j6) {
            this.index = i;
            this.offset = i2;
            this.size = i3;
            this.presentationTimeStampMs = j;
            this.timeStampMs = j2;
            this.ntpTimeStampMs = j5;
            this.decodeTimeMs = j6;
            this.firstPacketTimeMs = j3;
            this.decStartTimeMs = j4;
        }
    }

    public class DecodedTextureBuffer {
        public final long decStartTimeMs;
        public final long decodeTimeMs;
        public final long firstPacketTimeMs;
        public final long ntpTimeStampMs;
        public final long presentationTimeStampMs;
        public final int textureID;
        public final long timeStampMs;
        public final float[] transformMatrix;

        public DecodedTextureBuffer(int i, float[] fArr, long j, long j2, long j3, long j4, long j5, long j6) {
            this.textureID = i;
            this.transformMatrix = fArr;
            this.presentationTimeStampMs = j;
            this.timeStampMs = j2;
            this.ntpTimeStampMs = j3;
            this.decodeTimeMs = j4;
            this.firstPacketTimeMs = j5;
            this.decStartTimeMs = j6;
        }

        public static DecodedTextureBuffer fromOutputBuffer(int i, float[] fArr, DecodedOutputBuffer decodedOutputBuffer) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = decodedOutputBuffer.decStartTimeMs;
            return new DecodedTextureBuffer(i, fArr, decodedOutputBuffer.presentationTimeStampMs, decodedOutputBuffer.timeStampMs, decodedOutputBuffer.ntpTimeStampMs, jElapsedRealtime - j, decodedOutputBuffer.firstPacketTimeMs, j);
        }
    }

    public class DecoderProperties {
        public final String codecName;
        public final int colorFormat;

        public DecoderProperties(String str, int i) {
            this.codecName = str;
            this.colorFormat = i;
        }
    }

    public interface MediaCodecVideoDecoderErrorCallback {
        void onMediaCodecVideoDecoderCriticalError(int i);
    }

    public class TextureListener implements SurfaceTextureHelper.OnTextureFrameAvailableListener {
        public DecodedOutputBuffer bufferToRender;
        public final Object newFrameLock = AnonymousClass001.A0S();
        public DecodedTextureBuffer renderedBuffer;
        public final SurfaceTextureHelper surfaceTextureHelper;

        public TextureListener(SurfaceTextureHelper surfaceTextureHelper) {
            this.surfaceTextureHelper = surfaceTextureHelper;
            surfaceTextureHelper.startListening(this);
        }

        public void addBufferToRender(DecodedOutputBuffer decodedOutputBuffer) {
            if (this.bufferToRender == null) {
                this.bufferToRender = decodedOutputBuffer;
            } else {
                Logging.m494e(MediaCodecVideoDecoder.TAG, "Unexpected addBufferToRender() called while waiting for a texture.");
                throw AnonymousClass001.A0P("Waiting for a texture.");
            }
        }

        public DecodedTextureBuffer dequeueTextureBuffer(int i) {
            DecodedTextureBuffer decodedTextureBuffer;
            synchronized (this.newFrameLock) {
                if (this.renderedBuffer == null && i > 0 && isWaitingForTexture()) {
                    try {
                        this.newFrameLock.wait(i);
                    } catch (InterruptedException unused) {
                        AnonymousClass001.A16();
                    }
                    decodedTextureBuffer = this.renderedBuffer;
                    this.renderedBuffer = null;
                } else {
                    decodedTextureBuffer = this.renderedBuffer;
                    this.renderedBuffer = null;
                }
            }
            return decodedTextureBuffer;
        }

        public boolean isWaitingForTexture() {
            boolean zA1S;
            synchronized (this.newFrameLock) {
                zA1S = AnonymousClass001.A1S(this.bufferToRender);
            }
            return zA1S;
        }

        @Override // org.webrtc.legacy.SurfaceTextureHelper.OnTextureFrameAvailableListener
        public void onTextureFrameAvailable(int i, float[] fArr, long j) {
            synchronized (this.newFrameLock) {
                if (this.renderedBuffer != null) {
                    Logging.m494e(MediaCodecVideoDecoder.TAG, "Unexpected onTextureFrameAvailable() called while already holding a texture.");
                    throw AnonymousClass001.A0P("Already holding a texture.");
                }
                this.renderedBuffer = DecodedTextureBuffer.fromOutputBuffer(i, fArr, this.bufferToRender);
                this.bufferToRender = null;
                this.newFrameLock.notifyAll();
            }
        }

        public void release() {
            this.surfaceTextureHelper.stopListening();
            synchronized (this.newFrameLock) {
                if (this.renderedBuffer != null) {
                    this.surfaceTextureHelper.returnTextureFrame();
                    this.renderedBuffer = null;
                }
            }
        }
    }

    public class TimeStamps {
        public final long decStartTimeMs;
        public final long firstPacketTimeMs;
        public final long ntpTimeStampMs;
        public final long timestampMs;

        public TimeStamps(long j, long j2, long j3, long j4) {
            this.timestampMs = j;
            this.firstPacketTimeMs = j2;
            this.decStartTimeMs = j3;
            this.ntpTimeStampMs = j4;
        }
    }

    public enum VideoCodecMimeType {
        VIDEO_CODEC_VP8,
        VIDEO_CODEC_VP9,
        VIDEO_CODEC_H264,
        VIDEO_CODEC_I420,
        VIDEO_CODEC_RED,
        VIDEO_CODEC_ULPFEC,
        VIDEO_CODEC_FLEXFEC,
        VIDEO_CODEC_GENERIC,
        VIDEO_CODEC_H265
    }

    public MediaCodecVideoDecoder() {
        Logging.m493d(TAG, "java MediaCodecVideoDecoder ctor called");
    }

    private void MaybeRenderDecodedTextureBuffer() {
        if (this.dequeuedSurfaceOutputBuffers.isEmpty() || this.textureListener.isWaitingForTexture()) {
            return;
        }
        DecodedOutputBuffer decodedOutputBuffer = (DecodedOutputBuffer) this.dequeuedSurfaceOutputBuffers.remove();
        this.textureListener.addBufferToRender(decodedOutputBuffer);
        this.mediaCodec.releaseOutputBuffer(decodedOutputBuffer.index, true);
    }

    private void checkOnMediaCodecThread() {
        long id = this.mediaCodecThread.getId();
        Thread threadCurrentThread = Thread.currentThread();
        if (id == threadCurrentThread.getId()) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaCodecVideoDecoder previously operated on ");
        sbA0k.append(this.mediaCodecThread);
        throw C18P.A0d(threadCurrentThread, " but is now called on ", sbA0k);
    }

    private int dequeueInputBuffer() {
        MediaCodec mediaCodec = this.mediaCodec;
        if (mediaCodec == null) {
            return -3;
        }
        try {
            return mediaCodec.dequeueInputBuffer(500000L);
        } catch (IllegalStateException e) {
            Logging.m495e(TAG, "dequeueIntputBuffer failed", e);
            return -2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0134, code lost:
    
        r2 = p000X.AnonymousClass001.A0k();
        r2.append("Unexpected size change. Configured ");
        r2.append(r1);
        r2.append("*");
        r2.append(r21.height);
        p000X.C18P.A1M(". New ", "*", r2, r8, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0157, code lost:
    
        throw p000X.AnonymousClass001.A0T(r2.toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private DecodedOutputBuffer dequeueOutputBuffer(int i) {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        while (true) {
            int iDequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, TimeUnit.MILLISECONDS.toMicros(i));
            if (iDequeueOutputBuffer == -3) {
                ByteBuffer[] outputBuffers = this.mediaCodec.getOutputBuffers();
                this.outputBuffers = outputBuffers;
                Logging.m493d(TAG, AbstractC10760Rg.A0V("Decoder output buffers changed: ", outputBuffers.length));
            } else {
                if (iDequeueOutputBuffer != -2) {
                    if (iDequeueOutputBuffer == -1) {
                        return null;
                    }
                    this.hasDecodedFirstFrame = true;
                    TimeStamps timeStamps = (TimeStamps) this.decodeStartTimeMs.remove();
                    return new DecodedOutputBuffer(iDequeueOutputBuffer, bufferInfo.offset, bufferInfo.size, TimeUnit.MICROSECONDS.toMillis(bufferInfo.presentationTimeUs), timeStamps.timestampMs, timeStamps.firstPacketTimeMs, timeStamps.decStartTimeMs, timeStamps.ntpTimeStampMs, SystemClock.elapsedRealtime() - timeStamps.decStartTimeMs);
                }
                MediaFormat outputFormat = this.mediaCodec.getOutputFormat();
                Logging.m493d(TAG, AbstractC93744aC.A0u("Decoder format changed: ", outputFormat));
                int integer = outputFormat.getInteger(Property.ICON_TEXT_FIT_WIDTH);
                int integer2 = outputFormat.getInteger(Property.ICON_TEXT_FIT_HEIGHT);
                if (outputFormat.containsKey(FORMAT_KEY_CROP_RIGHT) && outputFormat.containsKey(FORMAT_KEY_CROP_BOTTOM)) {
                    int integer3 = outputFormat.getInteger(FORMAT_KEY_CROP_RIGHT) + 1;
                    int integer4 = outputFormat.getInteger(FORMAT_KEY_CROP_BOTTOM) + 1;
                    if (integer3 > 0 && integer3 <= integer && integer4 > 0 && integer4 <= integer2) {
                        if (integer3 < integer - 32 || integer4 < integer2 - 32) {
                            Logging.m494e(TAG, AbstractC93744aC.A0u("Decoder specified large cropping, ignoring it: ", outputFormat));
                        } else {
                            integer = integer3;
                            integer2 = integer4;
                        }
                    }
                }
                boolean z = this.useSurface;
                if ((!z || !this.isResolutionOverridden) && this.hasDecodedFirstFrame && (integer != (r1 = this.width) || integer2 != this.height)) {
                    break;
                }
                this.width = integer;
                this.height = integer2;
                if (!z && outputFormat.containsKey("color-format")) {
                    int integer5 = outputFormat.getInteger("color-format");
                    this.colorFormat = integer5;
                    Logging.m493d(TAG, AbstractC10760Rg.A0Z("Color: 0x", Integer.toHexString(integer5)));
                    if (!AbstractC50864Ofz.A1Y(this.colorFormat, SUPPORTED_COLOR_LIST)) {
                        throw C18O.A0V("Non supported color format: ", this.colorFormat);
                    }
                }
                if (outputFormat.containsKey(FORMAT_KEY_STRIDE)) {
                    this.stride = outputFormat.getInteger(FORMAT_KEY_STRIDE);
                }
                if (outputFormat.containsKey(FORMAT_KEY_SLICE_HEIGHT)) {
                    this.sliceHeight = outputFormat.getInteger(FORMAT_KEY_SLICE_HEIGHT);
                }
                this.stride = Math.max(this.width, this.stride);
                this.sliceHeight = Math.max(this.height, this.sliceHeight);
            }
        }
    }

    private DecodedTextureBuffer dequeueTextureBuffer(int i) {
        String str;
        if (!this.useSurface) {
            throw AnonymousClass001.A0P("dequeueTexture() called for byte buffer decoding.");
        }
        DecodedOutputBuffer decodedOutputBufferDequeueOutputBuffer = dequeueOutputBuffer(i);
        if (decodedOutputBufferDequeueOutputBuffer != null) {
            this.dequeuedSurfaceOutputBuffers.add(decodedOutputBufferDequeueOutputBuffer);
        }
        MaybeRenderDecodedTextureBuffer();
        DecodedTextureBuffer decodedTextureBufferDequeueTextureBuffer = this.textureListener.dequeueTextureBuffer(i);
        if (decodedTextureBufferDequeueTextureBuffer != null) {
            MaybeRenderDecodedTextureBuffer();
            return decodedTextureBufferDequeueTextureBuffer;
        }
        if (this.dequeuedSurfaceOutputBuffers.size() < Math.min(3, this.outputBuffers.length) && (i <= 0 || this.dequeuedSurfaceOutputBuffers.isEmpty())) {
            return null;
        }
        this.droppedFrames++;
        DecodedOutputBuffer decodedOutputBuffer = (DecodedOutputBuffer) this.dequeuedSurfaceOutputBuffers.remove();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (i > 0) {
            str = "Draining decoder. Dropping frame with TS: ";
        } else {
            sbA0k.append("Too many output buffers ");
            sbA0k.append(this.dequeuedSurfaceOutputBuffers.size());
            str = ". Dropping frame with TS: ";
        }
        sbA0k.append(str);
        sbA0k.append(decodedOutputBuffer.presentationTimeStampMs);
        sbA0k.append(". Total number of dropped frames: ");
        Logging.m497w(TAG, AbstractC93734aB.A1A(sbA0k, this.droppedFrames));
        this.mediaCodec.releaseOutputBuffer(decodedOutputBuffer.index, false);
        return DecodedTextureBuffer.fromOutputBuffer(0, EMPTY_TRANSFORM_MATRIX, decodedOutputBuffer);
    }

    private DecodedOutputBuffer dequeueTextureBufferAndConvert(int i) {
        DecodedTextureBuffer decodedTextureBufferDequeueTextureBuffer = dequeueTextureBuffer(i);
        if (decodedTextureBufferDequeueTextureBuffer == null || decodedTextureBufferDequeueTextureBuffer.textureID == 0) {
            return null;
        }
        DecodedOutputBuffer decodedOutputBuffer = new DecodedOutputBuffer(-1, -1, -1, decodedTextureBufferDequeueTextureBuffer.presentationTimeStampMs, decodedTextureBufferDequeueTextureBuffer.timeStampMs, -1L, -1L, decodedTextureBufferDequeueTextureBuffer.ntpTimeStampMs, decodedTextureBufferDequeueTextureBuffer.decodeTimeMs);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(((this.stride * this.height) * 3) / 2);
        decodedOutputBuffer.outputBuffer = byteBufferAllocateDirect;
        this.surfaceTextureHelper.textureToYUV(byteBufferAllocateDirect, this.width, this.height, this.stride, decodedTextureBufferDequeueTextureBuffer.textureID, decodedTextureBufferDequeueTextureBuffer.transformMatrix);
        this.surfaceTextureHelper.returnTextureFrame();
        return decodedOutputBuffer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a2, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a2, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DecoderProperties findDecoder(String str, String[] strArr) {
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("Trying to find HW decoder for mime ", str));
        for (int i = 0; i < MediaCodecList.getCodecCount(); i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (!codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                int length = supportedTypes.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (supportedTypes[i2].equals(str)) {
                        String name = codecInfoAt.getName();
                        if (name != null) {
                            Logging.m493d(TAG, AbstractC10760Rg.A0Z("Found candidate decoder ", name));
                            int length2 = strArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length2) {
                                    break;
                                }
                                if (name.startsWith(strArr[i3])) {
                                    try {
                                        MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                                        for (int i4 : capabilitiesForType.colorFormats) {
                                            Logging.m496v(TAG, AbstractC10760Rg.A0Z("   Color: 0x", Integer.toHexString(i4)));
                                        }
                                        Iterator it = SUPPORTED_COLOR_LIST.iterator();
                                        while (it.hasNext()) {
                                            int iA08 = C18P.A08(it);
                                            for (int i5 : capabilitiesForType.colorFormats) {
                                                if (i5 == iA08) {
                                                    Logging.m493d(TAG, AbstractC10760Rg.A0x("Found target decoder ", name, ". Color: 0x", Integer.toHexString(i5)));
                                                    return new DecoderProperties(name, i5);
                                                }
                                            }
                                        }
                                    } catch (IllegalArgumentException e) {
                                        Logging.m495e(TAG, "Cannot retrieve decoder capabilities", e);
                                    }
                                } else {
                                    i3++;
                                }
                            }
                        } else {
                            continue;
                        }
                    } else {
                        i2++;
                    }
                }
            }
        }
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("No HW decoder found for mime ", str));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc A[Catch: IOException | IllegalStateException -> 0x0124, TryCatch #0 {IOException | IllegalStateException -> 0x0124, blocks: (B:39:0x00b6, B:41:0x00c0, B:43:0x00c4, B:44:0x00d6, B:46:0x00dc, B:47:0x00e5, B:50:0x00f3, B:51:0x00f6), top: B:60:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean initDecode(VideoCodecMimeType videoCodecMimeType, int i, int i2, boolean z, boolean z2, SurfaceTextureHelper surfaceTextureHelper, ExtendedSettings extendedSettings) throws IOException {
        String[] strArr;
        String str;
        MediaCodec mediaCodecCreateByCodecName;
        StringBuilder sbA0k;
        String string;
        if (this.mediaCodecThread != null) {
            throw AnonymousClass001.A0T("initDecode: Forgot to release()?");
        }
        this.useSurface = z2;
        if (extendedSettings != null) {
            this.isResolutionOverridden = extendedSettings.mIsResolutionOverriden;
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Java initDecode: ");
        sbA0k2.append(videoCodecMimeType.name());
        sbA0k2.append(" : ");
        sbA0k2.append(i);
        sbA0k2.append(" x ");
        sbA0k2.append(i2);
        sbA0k2.append(" useSurface: ");
        sbA0k2.append(z2);
        sbA0k2.append(", override resolution: ");
        sbA0k2.append(this.isResolutionOverridden);
        Logging.m493d(TAG, sbA0k2.toString());
        int i3 = sCodecErrors;
        if (i3 > 3) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("MediaCodec has irrecoverably failed too many times: ");
            sbA0k.append(i3);
        } else {
            if (this.isInitialized) {
                string = "Already inited, forgot to release?";
                Logging.m494e(TAG, string);
                return false;
            }
            if (videoCodecMimeType == VideoCodecMimeType.VIDEO_CODEC_VP8) {
                strArr = z ? SUPPORTED_VP8_SW_CODEC_PREFIXES : SUPPORTED_VP8_HW_CODEC_PREFIXES;
                str = "video/x-vnd.on2.vp8";
            } else if (videoCodecMimeType == VideoCodecMimeType.VIDEO_CODEC_H264) {
                strArr = z ? SUPPORTED_H264_SW_CODEC_PREFIXES : SUPPORTED_H264_HW_CODEC_PREFIXES;
                str = "video/avc";
            } else if (videoCodecMimeType == VideoCodecMimeType.VIDEO_CODEC_H265) {
                strArr = SUPPORTED_H265_HW_CODEC_PREFIXES;
                str = "video/hevc";
            } else {
                if (videoCodecMimeType != VideoCodecMimeType.VIDEO_CODEC_VP9 || z) {
                    throw AnonymousClass002.A05(videoCodecMimeType, "Non supported codec ", AnonymousClass001.A0k());
                }
                strArr = SUPPORTED_VP9_HW_CODEC_PREFIXES;
                str = "video/x-vnd.on2.vp9";
            }
            DecoderProperties decoderPropertiesFindDecoder = findDecoder(str, strArr);
            this.decoderProperties = decoderPropertiesFindDecoder;
            if (decoderPropertiesFindDecoder != null) {
                this.mediaCodecThread = Thread.currentThread();
                try {
                    this.width = i;
                    this.height = i2;
                    this.stride = i;
                    this.sliceHeight = i2;
                    if (z2) {
                        this.surfaceTextureHelper = surfaceTextureHelper;
                        if (surfaceTextureHelper != null) {
                            this.surface = new Surface(surfaceTextureHelper.surfaceTexture);
                            this.textureListener = new TextureListener(this.surfaceTextureHelper);
                            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, i, i2);
                            if (!z2) {
                                mediaFormatCreateVideoFormat.setInteger("color-format", this.decoderProperties.colorFormat);
                            }
                            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(this.decoderProperties.codecName);
                            this.mediaCodec = mediaCodecCreateByCodecName;
                            if (mediaCodecCreateByCodecName != null) {
                                if (extendedSettings != null) {
                                    extendedSettings.applySettingsTo(mediaFormatCreateVideoFormat);
                                }
                                this.mediaCodec.configure(mediaFormatCreateVideoFormat, this.surface, (MediaCrypto) null, 0);
                                this.mediaCodec.start();
                                this.colorFormat = this.decoderProperties.colorFormat;
                                this.outputBuffers = this.mediaCodec.getOutputBuffers();
                                this.inputBuffers = this.mediaCodec.getInputBuffers();
                                this.decodeStartTimeMs.clear();
                                this.hasDecodedFirstFrame = false;
                                this.isInitialized = true;
                                return true;
                            }
                        }
                    } else {
                        MediaFormat mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat(str, i, i2);
                        if (!z2) {
                        }
                        mediaCodecCreateByCodecName = MediaCodec.createByCodecName(this.decoderProperties.codecName);
                        this.mediaCodec = mediaCodecCreateByCodecName;
                        if (mediaCodecCreateByCodecName != null) {
                        }
                    }
                    return false;
                } catch (IOException | IllegalStateException e) {
                    Logging.m495e(TAG, "initDecode failed", e);
                    return false;
                }
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Cannot find HW decoder for .");
            sbA0k.append(videoCodecMimeType);
        }
        string = sbA0k.toString();
        Logging.m494e(TAG, string);
        return false;
    }

    public static boolean isH264HwSupported() {
        return findDecoder("video/avc", SUPPORTED_H264_HW_CODEC_PREFIXES) != null;
    }

    public static boolean isH265HwSupported() {
        return findDecoder("video/hevc", SUPPORTED_H265_HW_CODEC_PREFIXES) != null;
    }

    public static boolean isVp8HwSupported() {
        return findDecoder("video/x-vnd.on2.vp8", SUPPORTED_VP8_HW_CODEC_PREFIXES) != null;
    }

    public static boolean isVp9HwSupported() {
        return findDecoder("video/x-vnd.on2.vp9", SUPPORTED_VP9_HW_CODEC_PREFIXES) != null;
    }

    private boolean queueInputBuffer(int i, int i2, long j, long j2, long j3, long j4) throws MediaCodec.CryptoException {
        try {
            this.inputBuffers[i].position(0);
            this.inputBuffers[i].limit(i2);
            this.decodeStartTimeMs.add(new TimeStamps(j2, j3, SystemClock.elapsedRealtime(), j4));
            this.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
            return true;
        } catch (IllegalStateException e) {
            Logging.m495e(TAG, "decode failed", e);
            return false;
        }
    }

    private void release() {
        final CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
        new Thread(new Runnable() { // from class: org.webrtc.legacy.MediaCodecVideoDecoder.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logging.m493d(MediaCodecVideoDecoder.TAG, "Java releaseDecoder on release thread");
                    MediaCodecVideoDecoder.this.mediaCodec.stop();
                    MediaCodecVideoDecoder.this.mediaCodec.release();
                    Logging.m493d(MediaCodecVideoDecoder.TAG, "Java releaseDecoder on release thread done");
                } catch (Exception e) {
                    Logging.m495e(MediaCodecVideoDecoder.TAG, "Media decoder release failed", e);
                }
                countDownLatchA17.countDown();
            }
        }).start();
        if (!ThreadUtils.awaitUninterruptibly(countDownLatchA17, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT)) {
            Logging.m494e(TAG, "Media decoder release timeout");
            int i = sCodecErrors + 1;
            sCodecErrors = i;
            if (errorCallback != null) {
                Logging.m494e(TAG, AbstractC10760Rg.A0V("Invoke codec error callback. Errors: ", i));
                errorCallback.onMediaCodecVideoDecoderCriticalError(sCodecErrors);
            }
        }
        this.mediaCodec = null;
        this.mediaCodecThread = null;
        this.isInitialized = false;
        if (this.useSurface) {
            this.textureListener.release();
            this.textureListener = null;
            this.surface.release();
            this.surface = null;
            this.surfaceTextureHelper = null;
        }
    }

    private boolean releaseOutputBuffer(int i) {
        MediaCodec mediaCodec = this.mediaCodec;
        if (mediaCodec == null) {
            Logging.m494e(TAG, "mediaCodec is null when release.");
            return false;
        }
        try {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } catch (IllegalStateException e) {
            Logging.m495e(TAG, "releaseOutputBuffer failed", e);
            return false;
        }
    }

    private void reset(int i, int i2) {
        if (this.mediaCodecThread == null || this.mediaCodec == null) {
            throw AnonymousClass001.A0T("Incorrect reset call for non-initialized decoder.");
        }
        Logging.m493d(TAG, AbstractC10760Rg.A0C(i, i2, "Java reset: ", " x "));
        this.mediaCodec.flush();
        this.width = i;
        this.height = i2;
        this.decodeStartTimeMs.clear();
        this.dequeuedSurfaceOutputBuffers.clear();
        this.hasDecodedFirstFrame = false;
        this.droppedFrames = 0;
    }

    private void returnDecodedOutputBuffer(int i) {
        checkOnMediaCodecThread();
        if (this.useSurface) {
            throw AnonymousClass001.A0P("returnDecodedOutputBuffer() called for surface decoding.");
        }
        this.mediaCodec.releaseOutputBuffer(i, false);
    }

    public static void setErrorCallback(MediaCodecVideoDecoderErrorCallback mediaCodecVideoDecoderErrorCallback) {
        Logging.m493d(TAG, "Set error callback");
        errorCallback = mediaCodecVideoDecoderErrorCallback;
    }

    public boolean isAdaptivePlaybackSupported(VideoCodecMimeType videoCodecMimeType) {
        String str;
        if (videoCodecMimeType == VideoCodecMimeType.VIDEO_CODEC_VP8) {
            str = "video/x-vnd.on2.vp8";
        } else if (videoCodecMimeType == VideoCodecMimeType.VIDEO_CODEC_H264) {
            str = "video/avc";
        } else if (videoCodecMimeType == VideoCodecMimeType.VIDEO_CODEC_H265) {
            str = "video/hevc";
        } else {
            if (videoCodecMimeType != VideoCodecMimeType.VIDEO_CODEC_VP9) {
                Logging.m493d(TAG, "Can't check AdaptivePlayback feature, non supported codec ");
                return false;
            }
            str = "video/x-vnd.on2.vp9";
        }
        for (int i = 0; i < MediaCodecList.getCodecCount(); i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (!codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equals(str)) {
                        try {
                            boolean zIsFeatureSupported = codecInfoAt.getCapabilitiesForType(str).isFeatureSupported("adaptive-playback");
                            Logging.m493d(TAG, AbstractC10760Rg.A0x("Adaptive Playback support for ", str, ": ", String.valueOf(zIsFeatureSupported)));
                            return zIsFeatureSupported;
                        } catch (IllegalArgumentException e) {
                            Logging.m495e(TAG, "Cannot retrieve decoder capabilities", e);
                        }
                    }
                }
            }
        }
        Logging.m494e(TAG, "Cannot not found codec");
        return false;
    }

    private boolean initDecode(VideoCodecMimeType videoCodecMimeType, int i, int i2, boolean z, boolean z2, SurfaceTextureHelper surfaceTextureHelper) {
        return initDecode(videoCodecMimeType, i, i2, z, z2, surfaceTextureHelper, null);
    }
}
