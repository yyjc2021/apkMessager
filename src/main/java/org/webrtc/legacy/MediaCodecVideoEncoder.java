package org.webrtc.legacy;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import com.facebook.common.dextricks.Constants;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.webrtc.Logging;
import org.webrtc.legacy.EglBase14;
import org.webrtc.legacy.opengl.GlRectDrawer;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC50865Og0;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C18N;

/* loaded from: classes10.dex */
public class MediaCodecVideoEncoder {
    public static final int BITRATE_ADJUSTMENT_FPS = 30;
    public static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    public static final int DEQUEUE_TIMEOUT = 0;
    public static final int EXYNOS_OMX = 2;
    public static final String[] H264_HW_EXCEPTION_MODELS;
    public static final String H264_MIME_TYPE = "video/avc";
    public static final String H265_MIME_TYPE = "video/hevc";
    public static final int INTEL_OMX = 4;
    public static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 5000;
    public static final int MTK_OMX = 8;
    public static final int QCOM_OMX = 1;
    public static final String TAG = "MediaCodecVideoEncoder";
    public static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    public static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    public static volatile int bitrateKbps;
    public static int codecErrors;
    public static MediaCodecVideoEncoderErrorCallback errorCallback;
    public static final MediaCodecProperties exynosH264HwProperties;
    public static final MediaCodecProperties exynosVp8HwProperties;
    public static final MediaCodecProperties exynosVp9HwProperties;
    public static final MediaCodecProperties[] h264HwList;
    public static final MediaCodecProperties[] h265HwList;
    public static final Set hwEncoderDisabledTypes = AnonymousClass001.A0x();
    public static final MediaCodecProperties imgH264HwProperties;
    public static final MediaCodecProperties intelVp8HwProperties;
    public static final MediaCodecProperties mtekH264HwProperties;
    public static final MediaCodecProperties qcomH264HwProperties;
    public static final MediaCodecProperties qcomH265HwProperties;
    public static final MediaCodecProperties qcomVp8HwProperties;
    public static final MediaCodecProperties qcomVp9HwProperties;
    public static MediaCodecVideoEncoder runningInstance;
    public static final MediaCodecProperties secH264HwProperties;
    public static final int[] supportedColorList;
    public static final int[] supportedSurfaceColorList;
    public static final MediaCodecProperties[] vp8HwList;
    public static final MediaCodecProperties[] vp9HwList;
    public boolean bitrateAdjustmentRequired;
    public int colorFormat;
    public ByteBuffer configData = null;
    public GlRectDrawer drawer;
    public EglBase14 eglBase;
    public int height;
    public Surface inputSurface;
    public MediaCodec mediaCodec;
    public Thread mediaCodecThread;
    public ByteBuffer[] outputBuffers;
    public VideoCodecMimeType type;
    public int width;

    public class EncoderProperties {
        public final boolean bitrateAdjustment;
        public final String codecName;
        public final int colorFormat;

        public EncoderProperties(String str, int i, boolean z) {
            this.codecName = str;
            this.colorFormat = i;
            this.bitrateAdjustment = z;
        }
    }

    public class MediaCodecProperties {
        public final boolean bitrateAdjustmentRequired;
        public final String codecPrefix;
        public boolean enabled;
        public final int minSdk;

        public MediaCodecProperties(String str, int i, boolean z, boolean z2) {
            this.codecPrefix = str;
            this.minSdk = i;
            this.bitrateAdjustmentRequired = z;
            this.enabled = z2;
        }
    }

    public interface MediaCodecVideoEncoderErrorCallback {
        void onMediaCodecVideoEncoderCriticalError(int i);
    }

    public class OutputBufferInfo {
        public final ByteBuffer buffer;
        public final int index;
        public final boolean isKeyFrame;
        public final long presentationTimestampUs;

        public OutputBufferInfo(int i, ByteBuffer byteBuffer, boolean z, long j) {
            this.index = i;
            this.buffer = byteBuffer;
            this.isKeyFrame = z;
            this.presentationTimestampUs = j;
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

    static {
        MediaCodecProperties mediaCodecProperties = new MediaCodecProperties("OMX.qcom.", 19, false, true);
        qcomVp8HwProperties = mediaCodecProperties;
        MediaCodecProperties mediaCodecProperties2 = new MediaCodecProperties("OMX.Exynos.", 23, false, true);
        exynosVp8HwProperties = mediaCodecProperties2;
        MediaCodecProperties mediaCodecProperties3 = new MediaCodecProperties("OMX.Intel.", 21, false, true);
        intelVp8HwProperties = mediaCodecProperties3;
        vp8HwList = new MediaCodecProperties[]{mediaCodecProperties, mediaCodecProperties2, mediaCodecProperties3};
        MediaCodecProperties mediaCodecProperties4 = new MediaCodecProperties("OMX.qcom.", 23, false, true);
        qcomVp9HwProperties = mediaCodecProperties4;
        MediaCodecProperties mediaCodecProperties5 = new MediaCodecProperties("OMX.Exynos.", 23, false, true);
        exynosVp9HwProperties = mediaCodecProperties5;
        vp9HwList = new MediaCodecProperties[]{mediaCodecProperties4, mediaCodecProperties5};
        MediaCodecProperties mediaCodecProperties6 = new MediaCodecProperties("OMX.qcom.", 19, false, true);
        qcomH264HwProperties = mediaCodecProperties6;
        MediaCodecProperties mediaCodecProperties7 = new MediaCodecProperties("OMX.Exynos.", 21, true, true);
        exynosH264HwProperties = mediaCodecProperties7;
        MediaCodecProperties mediaCodecProperties8 = new MediaCodecProperties("OMX.SEC.AVC.Encoder", 19, true, true);
        secH264HwProperties = mediaCodecProperties8;
        MediaCodecProperties mediaCodecProperties9 = new MediaCodecProperties("OMX.IMG.TOPAZ.VIDEO.Encoder", 19, false, true);
        imgH264HwProperties = mediaCodecProperties9;
        MediaCodecProperties mediaCodecProperties10 = new MediaCodecProperties("OMX.MTK.", 19, false, false);
        mtekH264HwProperties = mediaCodecProperties10;
        h264HwList = new MediaCodecProperties[]{mediaCodecProperties6, mediaCodecProperties7, mediaCodecProperties8, mediaCodecProperties10, mediaCodecProperties9};
        MediaCodecProperties mediaCodecProperties11 = new MediaCodecProperties("OMX.qcom.", 19, false, true);
        qcomH265HwProperties = mediaCodecProperties11;
        h265HwList = new MediaCodecProperties[]{mediaCodecProperties11};
        H264_HW_EXCEPTION_MODELS = new String[]{"SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4"};
        supportedColorList = new int[]{19, 21, 2141391872, 2141391876};
        supportedSurfaceColorList = new int[]{2130708361};
    }

    private void checkOnMediaCodecThread() {
    }

    public static MediaCodec createByCodecName(String str) {
        try {
            return MediaCodec.createByCodecName(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void disableH264HwCodec() {
        Logging.m497w(TAG, "H.264 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/avc");
    }

    public static void disableVp8HwCodec() {
        Logging.m497w(TAG, "VP8 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/x-vnd.on2.vp8");
    }

    public static void disableVp9HwCodec() {
        Logging.m497w(TAG, "VP9 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/x-vnd.on2.vp9");
    }

    public static void enableH264MTKCodec() {
        Logging.m497w(TAG, "H.264 encoding is enabled by application for Mediatek codec");
        mtekH264HwProperties.enabled = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        r7 = r2.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (r7 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        org.webrtc.Logging.m496v(org.webrtc.legacy.MediaCodecVideoEncoder.TAG, p000X.AbstractC10760Rg.A0Z("Found candidate encoder ", r7));
        r5 = r18.length;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
    
        if (r4 >= r5) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        r1 = r18[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if (r1.enabled == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        if (r7.startsWith(r1.codecPrefix) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        if (r1.bitrateAdjustmentRequired == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        org.webrtc.Logging.m497w(org.webrtc.legacy.MediaCodecVideoEncoder.TAG, p000X.AbstractC10760Rg.A0k("Codec ", r7, " does not use frame timestamps."));
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0087, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        r12 = r2.getCapabilitiesForType(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
    
        r2 = r12.getEncoderCapabilities();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0090, code lost:
    
        if (r2 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0092, code lost:
    
        r1 = p000X.AnonymousClass001.A0k();
        r1.append("Bitrate modes supported CBR:");
        r1.append(r2.isBitrateModeSupported(2));
        r1.append(" VBR:");
        r1.append(r2.isBitrateModeSupported(1));
        r1.append(" CQ:");
        r1.append(r2.isBitrateModeSupported(0));
        org.webrtc.Logging.m493d(org.webrtc.legacy.MediaCodecVideoEncoder.TAG, r1.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c2, code lost:
    
        r4 = r12.colorFormats;
        r3 = r4.length;
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c6, code lost:
    
        if (r2 >= r3) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c8, code lost:
    
        org.webrtc.Logging.m496v(org.webrtc.legacy.MediaCodecVideoEncoder.TAG, p000X.AbstractC10760Rg.A0Z("   Color: 0x", java.lang.Integer.toHexString(r4[r2])));
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00da, code lost:
    
        r9 = r19.length;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00de, code lost:
    
        if (r8 >= r9) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e0, code lost:
    
        r4 = r19[r8];
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e4, code lost:
    
        if (r4 != 19) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ec, code lost:
    
        if ("OMX.IMG.TOPAZ.VIDEO.Encoder".equalsIgnoreCase(r7) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ee, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f1, code lost:
    
        r3 = r12.colorFormats;
        r2 = r3.length;
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f5, code lost:
    
        if (r0 >= r2) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f7, code lost:
    
        r1 = r3[r0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f9, code lost:
    
        if (r1 != r4) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fb, code lost:
    
        org.webrtc.Logging.m493d(org.webrtc.legacy.MediaCodecVideoEncoder.TAG, p000X.AbstractC10760Rg.A13("Found target encoder for mime ", r17, " : ", r7, ". Color: 0x", java.lang.Integer.toHexString(r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0113, code lost:
    
        return new org.webrtc.legacy.MediaCodecVideoEncoder.EncoderProperties(r7, r1, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0114, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0117, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0118, code lost:
    
        r0 = "Cannot retrieve encoder capabilities";
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011e, code lost:
    
        org.webrtc.Logging.m495e(org.webrtc.legacy.MediaCodecVideoEncoder.TAG, r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0121, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0121, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0121, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0121, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EncoderProperties findHwEncoder(String str, MediaCodecProperties[] mediaCodecPropertiesArr, int[] iArr) {
        if (str.equals("video/avc")) {
            List listAsList = Arrays.asList(H264_HW_EXCEPTION_MODELS);
            String str2 = Build.MODEL;
            if (listAsList.contains(str2)) {
                Logging.m497w(TAG, AbstractC10760Rg.A0k("Model: ", str2, " has black listed H.264 encoder."));
            } else {
                for (int i = 0; i < MediaCodecList.getCodecCount(); i++) {
                    try {
                        MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                        if (codecInfoAt != null && codecInfoAt.isEncoder()) {
                            String[] supportedTypes = codecInfoAt.getSupportedTypes();
                            int length = supportedTypes.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    break;
                                }
                                if (supportedTypes[i2].equals(str)) {
                                    break;
                                }
                                i2++;
                            }
                        }
                    } catch (IllegalArgumentException e) {
                        e = e;
                        String str3 = "Cannot retrieve encoder codec info";
                    }
                }
            }
        }
        return null;
    }

    public static synchronized int getBitrateKbps() {
        if (runningInstance == null) {
            return 0;
        }
        return bitrateKbps;
    }

    public static String getBuildHardware() {
        String str = Build.HARDWARE;
        Logging.m497w(TAG, AbstractC10760Rg.A0Z("Build.HARDWARE = ", str));
        return str;
    }

    public static boolean isH264HwSupported() {
        return (hwEncoderDisabledTypes.contains("video/avc") || findHwEncoder("video/avc", h264HwList, supportedColorList) == null) ? false : true;
    }

    public static boolean isH264HwSupportedUsingTextures() {
        return (hwEncoderDisabledTypes.contains("video/avc") || findHwEncoder("video/avc", h264HwList, supportedSurfaceColorList) == null) ? false : true;
    }

    public static boolean isH265HwSupported() {
        return (hwEncoderDisabledTypes.contains("video/hevc") || findHwEncoder("video/hevc", h265HwList, supportedColorList) == null) ? false : true;
    }

    public static boolean isVp8HwSupported() {
        return (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp8") || findHwEncoder("video/x-vnd.on2.vp8", vp8HwList, supportedColorList) == null) ? false : true;
    }

    public static boolean isVp8HwSupportedUsingTextures() {
        return (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp8") || findHwEncoder("video/x-vnd.on2.vp8", vp8HwList, supportedSurfaceColorList) == null) ? false : true;
    }

    public static boolean isVp9HwSupported() {
        return (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp9") || findHwEncoder("video/x-vnd.on2.vp9", vp9HwList, supportedColorList) == null) ? false : true;
    }

    public static boolean isVp9HwSupportedUsingTextures() {
        return (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp9") || findHwEncoder("video/x-vnd.on2.vp9", vp9HwList, supportedSurfaceColorList) == null) ? false : true;
    }

    public static void printStackTrace() {
        Thread thread;
        StackTraceElement[] stackTrace;
        int length;
        MediaCodecVideoEncoder mediaCodecVideoEncoder = runningInstance;
        if (mediaCodecVideoEncoder == null || (thread = mediaCodecVideoEncoder.mediaCodecThread) == null || (length = (stackTrace = thread.getStackTrace()).length) <= 0) {
            return;
        }
        Logging.m493d(TAG, "MediaCodecVideoEncoder stacks trace:");
        int i = 0;
        do {
            Logging.m493d(TAG, stackTrace[i].toString());
            i++;
        } while (i < length);
    }

    public static void setErrorCallback(MediaCodecVideoEncoderErrorCallback mediaCodecVideoEncoderErrorCallback) {
        Logging.m493d(TAG, "Set error callback");
        errorCallback = mediaCodecVideoEncoderErrorCallback;
    }

    private boolean setRates(int i, int i2) {
        StringBuilder sbA0n;
        bitrateKbps = i;
        int i3 = i * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        if (!this.bitrateAdjustmentRequired || i2 <= 0) {
            sbA0n = AnonymousClass001.A0n("setRates: ");
            sbA0n.append(i);
        } else {
            i3 = (i3 * 30) / i2;
            sbA0n = AnonymousClass001.A0n("setRates: ");
            sbA0n.append(i);
            sbA0n.append(AnonymousClass000.A00(33));
            sbA0n.append(i3 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            sbA0n.append(" kbps. Fps: ");
            sbA0n.append(i2);
        }
        Logging.m496v(TAG, sbA0n.toString());
        try {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putInt("video-bitrate", i3);
            this.mediaCodec.setParameters(bundleA0G);
            return true;
        } catch (IllegalStateException e) {
            Logging.m495e(TAG, "setRates failed", e);
            return false;
        }
    }

    public int dequeueInputBuffer() {
        try {
            return this.mediaCodec.dequeueInputBuffer(0L);
        } catch (IllegalStateException e) {
            Logging.m495e(TAG, "dequeueIntputBuffer failed", e);
            return -2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x005a, code lost:
    
        if (r13 >= 0) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OutputBufferInfo dequeueOutputBuffer() {
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int iDequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer >= 0) {
                if ((bufferInfo.flags & 2) != 0) {
                    Logging.m493d(TAG, AbstractC10760Rg.A0C(bufferInfo.offset, bufferInfo.size, "Config frame generated. Offset: ", ". Size: "));
                    this.configData = ByteBuffer.allocateDirect(bufferInfo.size);
                    this.outputBuffers[iDequeueOutputBuffer].position(bufferInfo.offset);
                    this.outputBuffers[iDequeueOutputBuffer].limit(bufferInfo.offset + bufferInfo.size);
                    this.configData.put(this.outputBuffers[iDequeueOutputBuffer]);
                    this.mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    iDequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                }
                ByteBuffer byteBufferDuplicate = this.outputBuffers[iDequeueOutputBuffer].duplicate();
                AbstractC50865Og0.A1I(bufferInfo, byteBufferDuplicate);
                boolean z = true;
                if ((bufferInfo.flags & 1) != 0) {
                    Logging.m496v(TAG, "Sync frame generated");
                    VideoCodecMimeType videoCodecMimeType = this.type;
                    if (videoCodecMimeType == VideoCodecMimeType.VIDEO_CODEC_H264 || videoCodecMimeType == VideoCodecMimeType.VIDEO_CODEC_H265) {
                        Logging.m493d(TAG, AbstractC10760Rg.A0s("Appending config frame of size ", " to output buffer with offset ", ", size ", this.configData.capacity(), bufferInfo.offset, bufferInfo.size));
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.configData.capacity() + bufferInfo.size);
                        this.configData.rewind();
                        byteBufferAllocateDirect.put(this.configData);
                        byteBufferAllocateDirect.put(byteBufferDuplicate);
                        byteBufferAllocateDirect.position(0);
                        return new OutputBufferInfo(iDequeueOutputBuffer, byteBufferAllocateDirect, true, bufferInfo.presentationTimeUs);
                    }
                } else {
                    z = false;
                }
                return new OutputBufferInfo(iDequeueOutputBuffer, byteBufferDuplicate.slice(), z, bufferInfo.presentationTimeUs);
            }
            if (iDequeueOutputBuffer == -3) {
                this.outputBuffers = this.mediaCodec.getOutputBuffers();
                return dequeueOutputBuffer();
            }
            if (iDequeueOutputBuffer == -2) {
                return dequeueOutputBuffer();
            }
            if (iDequeueOutputBuffer == -1) {
                return null;
            }
            throw AbstractC50864Ofz.A11("dequeueOutputBuffer: ", iDequeueOutputBuffer);
        } catch (IllegalStateException e) {
            Logging.m495e(TAG, "dequeueOutputBuffer failed", e);
            return new OutputBufferInfo(-1, null, false, -1L);
        }
    }

    public boolean encodeBuffer(boolean z, int i, int i2, long j) throws MediaCodec.CryptoException {
        if (z) {
            try {
                Logging.m493d(TAG, "rtcengine encodeBuffer Sync frame request");
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putInt("request-sync", 0);
                this.mediaCodec.setParameters(bundleA0G);
            } catch (IllegalStateException e) {
                Logging.m495e(TAG, "encodeBuffer failed", e);
                return false;
            }
        }
        this.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
        return true;
    }

    public boolean encodeTexture(boolean z, int i, float[] fArr, long j) {
        if (z) {
            try {
                Logging.m493d(TAG, "rtcengine encodeTexture Sync frame request");
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putInt("request-sync", 0);
                this.mediaCodec.setParameters(bundleA0G);
            } catch (RuntimeException e) {
                Logging.m495e(TAG, "encodeTexture failed", e);
                return false;
            }
        }
        this.eglBase.makeCurrent();
        GLES20.glClear(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
        this.drawer.drawOes(i, fArr, 0, 0, this.width, this.height);
        this.eglBase.swapBuffers(TimeUnit.MICROSECONDS.toNanos(j));
        return true;
    }

    public ByteBuffer[] getInputBuffers() {
        ByteBuffer[] inputBuffers = this.mediaCodec.getInputBuffers();
        Logging.m493d(TAG, AbstractC10760Rg.A0V("Input buffers: ", inputBuffers.length));
        return inputBuffers;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean initEncode(VideoCodecMimeType videoCodecMimeType, int i, int i2, int i3, int i4, int i5, EglBase14.Context context, ExtendedSettings extendedSettings) throws IOException {
        String str;
        MediaCodecProperties[] mediaCodecPropertiesArr;
        EncoderProperties encoderPropertiesFindHwEncoder;
        int i6;
        MediaCodecProperties[] mediaCodecPropertiesArr2;
        MediaCodec mediaCodecCreateByCodecName;
        int i7 = i4;
        boolean zA1S = AnonymousClass001.A1S(context);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Java rtcengine initEncode: ");
        String strName = videoCodecMimeType.name();
        sbA0k.append(strName);
        sbA0k.append(" : ");
        sbA0k.append(i);
        sbA0k.append(" x ");
        sbA0k.append(i2);
        sbA0k.append(". @ ");
        sbA0k.append(i3);
        sbA0k.append(" kbps. Fps: ");
        sbA0k.append(i7);
        Logging.m493d(TAG, AbstractC50864Ofz.A17(". Encode from texture : ", sbA0k, zA1S));
        this.width = i;
        this.height = i2;
        if (this.mediaCodecThread != null) {
            throw AnonymousClass001.A0T("Forgot to release()?");
        }
        if (videoCodecMimeType == VideoCodecMimeType.VIDEO_CODEC_VP8) {
            str = "video/x-vnd.on2.vp8";
            mediaCodecPropertiesArr2 = vp8HwList;
        } else {
            if (videoCodecMimeType != VideoCodecMimeType.VIDEO_CODEC_VP9) {
                if (videoCodecMimeType != VideoCodecMimeType.VIDEO_CODEC_H264) {
                    if (videoCodecMimeType == VideoCodecMimeType.VIDEO_CODEC_H265) {
                        str = "video/hevc";
                        mediaCodecPropertiesArr = h265HwList;
                    }
                    throw AbstractC10760Rg.A06("Can not find HW encoder for ", strName);
                }
                str = "video/avc";
                mediaCodecPropertiesArr = h264HwList;
                encoderPropertiesFindHwEncoder = findHwEncoder(str, mediaCodecPropertiesArr, zA1S ? supportedSurfaceColorList : supportedColorList);
                i6 = 20;
                if (i5 > 0) {
                    i6 = i5;
                }
                if (encoderPropertiesFindHwEncoder != null) {
                    synchronized (MediaCodecVideoEncoder.class) {
                        runningInstance = this;
                    }
                    int i8 = encoderPropertiesFindHwEncoder.colorFormat;
                    this.colorFormat = i8;
                    boolean z = encoderPropertiesFindHwEncoder.bitrateAdjustment;
                    this.bitrateAdjustmentRequired = z;
                    if (z) {
                        i7 = 30;
                    }
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Color format: ");
                    sbA0k2.append(i8);
                    Logging.m493d(TAG, AbstractC50864Ofz.A17(". Bitrate adjustment: ", sbA0k2, z));
                    this.mediaCodecThread = Thread.currentThread();
                    try {
                        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, i, i2);
                        mediaFormatCreateVideoFormat.setInteger(TraceFieldType.Bitrate, i3 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        mediaFormatCreateVideoFormat.setInteger("bitrate-mode", 2);
                        mediaFormatCreateVideoFormat.setInteger("color-format", encoderPropertiesFindHwEncoder.colorFormat);
                        mediaFormatCreateVideoFormat.setInteger("frame-rate", i7);
                        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", i6);
                        Logging.m493d(TAG, AnonymousClass001.A0Z(mediaFormatCreateVideoFormat, "  Format: ", AnonymousClass001.A0k()));
                        try {
                            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(encoderPropertiesFindHwEncoder.codecName);
                        } catch (Exception unused) {
                            mediaCodecCreateByCodecName = null;
                        }
                        this.mediaCodec = mediaCodecCreateByCodecName;
                        this.type = videoCodecMimeType;
                        if (mediaCodecCreateByCodecName == null) {
                            Logging.m494e(TAG, "Can not create media encoder");
                            release();
                            return false;
                        }
                        if (extendedSettings != null) {
                            extendedSettings.applySettingsTo(mediaFormatCreateVideoFormat);
                        }
                        this.mediaCodec.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                        if (zA1S) {
                            this.eglBase = new EglBase14(context, EglBase.CONFIG_RECORDABLE);
                            Surface surfaceCreateInputSurface = this.mediaCodec.createInputSurface();
                            this.inputSurface = surfaceCreateInputSurface;
                            this.eglBase.createSurface(surfaceCreateInputSurface);
                            this.drawer = new GlRectDrawer();
                        }
                        this.mediaCodec.start();
                        ByteBuffer[] outputBuffers = this.mediaCodec.getOutputBuffers();
                        this.outputBuffers = outputBuffers;
                        Logging.m493d(TAG, AbstractC10760Rg.A0V("Output buffers: ", outputBuffers.length));
                        bitrateKbps = i3;
                        return true;
                    } catch (IllegalStateException e) {
                        Logging.m495e(TAG, "initEncode failed", e);
                        release();
                        return false;
                    }
                }
                throw AbstractC10760Rg.A06("Can not find HW encoder for ", strName);
            }
            str = "video/x-vnd.on2.vp9";
            mediaCodecPropertiesArr2 = vp9HwList;
        }
        encoderPropertiesFindHwEncoder = findHwEncoder(str, mediaCodecPropertiesArr2, zA1S ? supportedSurfaceColorList : supportedColorList);
        i6 = 100;
        if (i5 > 0) {
        }
        if (encoderPropertiesFindHwEncoder != null) {
        }
        throw AbstractC10760Rg.A06("Can not find HW encoder for ", strName);
    }

    public void release() {
        Logging.m493d(TAG, "Java releaseEncoder");
        boolean z = false;
        if (this.mediaCodec != null) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new Runnable() { // from class: org.webrtc.legacy.MediaCodecVideoEncoder.1
                @Override // java.lang.Runnable
                public void run() {
                    Logging.m493d(MediaCodecVideoEncoder.TAG, "Java releaseEncoder on release thread");
                    try {
                        MediaCodecVideoEncoder.this.mediaCodec.stop();
                    } catch (Exception e) {
                        Logging.m495e(MediaCodecVideoEncoder.TAG, "Media encoder stop failed", e);
                    }
                    try {
                        MediaCodecVideoEncoder.this.mediaCodec.release();
                    } catch (Exception e2) {
                        Logging.m495e(MediaCodecVideoEncoder.TAG, "Media encoder release failed", e2);
                    }
                    Logging.m493d(MediaCodecVideoEncoder.TAG, "Java releaseEncoder on release thread done");
                    countDownLatch.countDown();
                }
            }).start();
            if (!ThreadUtils.awaitUninterruptibly(countDownLatch, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT)) {
                Logging.m494e(TAG, "Media encoder release timeout");
                z = true;
            }
            this.mediaCodec = null;
        }
        this.mediaCodecThread = null;
        GlRectDrawer glRectDrawer = this.drawer;
        if (glRectDrawer != null) {
            glRectDrawer.release();
            this.drawer = null;
        }
        EglBase14 eglBase14 = this.eglBase;
        if (eglBase14 != null) {
            eglBase14.release();
            this.eglBase = null;
        }
        Surface surface = this.inputSurface;
        if (surface != null) {
            surface.release();
            this.inputSurface = null;
        }
        synchronized (MediaCodecVideoEncoder.class) {
            runningInstance = null;
        }
        if (z) {
            int i = codecErrors + 1;
            codecErrors = i;
            if (errorCallback != null) {
                Logging.m494e(TAG, AbstractC10760Rg.A0V("Invoke codec error callback. Errors: ", i));
                errorCallback.onMediaCodecVideoEncoderCriticalError(codecErrors);
            }
        }
        Logging.m493d(TAG, "Java releaseEncoder done");
    }

    public boolean releaseOutputBuffer(int i) {
        try {
            this.mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } catch (IllegalStateException e) {
            Logging.m495e(TAG, "releaseOutputBuffer failed", e);
            return false;
        }
    }

    public boolean initEncode(VideoCodecMimeType videoCodecMimeType, int i, int i2, int i3, int i4, int i5, EglBase14.Context context) {
        return initEncode(videoCodecMimeType, i, i2, i3, i4, i5, context, null);
    }
}
