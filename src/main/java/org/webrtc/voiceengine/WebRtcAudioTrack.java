package org.webrtc.voiceengine;

import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.AudioTrack;
import java.nio.ByteBuffer;
import org.webrtc.ContextUtils;
import org.webrtc.Logging;
import org.webrtc.ThreadUtils;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC50862Ofx;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C208019u6;
import p000X.C21681AWd;
import p000X.C53524QMp;
import p000X.EnumC198199Xz;
import p000X.InterfaceC21917Acb;
import p000X.InterfaceC21918Acc;

/* loaded from: classes5.dex */
public class WebRtcAudioTrack {
    public static final long AUDIO_TRACK_THREAD_JOIN_TIMEOUT_MS = 2000;
    public static final int BITS_PER_SAMPLE = 16;
    public static final int BUFFERS_PER_SECOND = 100;
    public static final int CALLBACK_BUFFER_SIZE_MS = 10;
    public static final boolean DEBUG = false;
    public static final String TAG = "WebRtcAudioTrack";
    public static InterfaceC21917Acb errorCallback;
    public static InterfaceC21918Acc errorCallbackOld;
    public static volatile boolean speakerMute;
    public final AudioManager audioManager;
    public C21681AWd audioThread;
    public AudioTrack audioTrack;
    public ByteBuffer byteBuffer;
    public WebRtcAudioEffects effects;
    public byte[] emptyBytes;
    public final C208019u6 latencyUtils;
    public final long nativeAudioTrack;
    public final C53524QMp threadChecker;
    public static final int DEFAULT_USAGE = 2;
    public static int usageAttribute = 2;

    public WebRtcAudioTrack(long j) {
        C53524QMp c53524QMp = new C53524QMp();
        this.threadChecker = c53524QMp;
        this.latencyUtils = new C208019u6();
        c53524QMp.A00();
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("ctor", WebRtcAudioUtils.getThreadInfo()));
        this.nativeAudioTrack = j;
        this.audioManager = (AudioManager) ContextUtils.applicationContext.getSystemService("audio");
        this.effects = new WebRtcAudioEffects();
    }

    public static void assertTrue(boolean z) {
        if (!z) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    private int channelCountToConfiguration(int i) {
        return i == 1 ? 4 : 12;
    }

    public static AudioTrack createAudioTrackOnLollipopOrHigher(int i, int i2, int i3) {
        Logging.m493d(TAG, "createAudioTrackOnLollipopOrHigher");
        int nativeOutputSampleRate = AudioTrack.getNativeOutputSampleRate(0);
        AbstractC165607oQ.A1V("nativeOutputSampleRate: ", nativeOutputSampleRate, TAG);
        if (i != nativeOutputSampleRate) {
            Logging.m497w(TAG, "Unable to use fast mode since requested sample rate is not native");
        }
        int i4 = usageAttribute;
        if (i4 != DEFAULT_USAGE) {
            Logging.m497w(TAG, AbstractC10760Rg.A0V("A non default usage attribute is used: ", i4));
        }
        return new AudioTrack(new AudioAttributes.Builder().setUsage(usageAttribute).setContentType(1).build(), AbstractC165647oU.A0E(i, i2), i3, 1, 0);
    }

    public static AudioTrack createAudioTrackOnLowerThanLollipop(int i, int i2, int i3) {
        return new AudioTrack(0, i, i2, 2, i3, 1);
    }

    private boolean enableBuiltInDP(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A0T("enableBuiltInDP(", ')', z));
        WebRtcAudioEffects webRtcAudioEffects = this.effects;
        if (webRtcAudioEffects != null) {
            return webRtcAudioEffects.setDP(z);
        }
        Logging.m494e(TAG, "Built-in audio effects are not supported on this platform");
        return false;
    }

    private boolean enableBuiltInLE(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A0T("enableBuiltInLE(", ')', z));
        WebRtcAudioEffects webRtcAudioEffects = this.effects;
        if (webRtcAudioEffects != null) {
            return webRtcAudioEffects.setLE(z);
        }
        Logging.m494e(TAG, "Built-in audio effects are not supported on this platform");
        return false;
    }

    private int getBufferSizeInFrames() {
        return this.audioTrack.getBufferSizeInFrames();
    }

    public static int getDefaultUsageAttribute() {
        return 2;
    }

    private int getStreamMaxVolume() {
        this.threadChecker.A00();
        Logging.m493d(TAG, "getStreamMaxVolume");
        assertTrue(AnonymousClass001.A1S(this.audioManager));
        return this.audioManager.getStreamMaxVolume(0);
    }

    private int getStreamVolume() {
        this.threadChecker.A00();
        Logging.m493d(TAG, "getStreamVolume");
        assertTrue(AnonymousClass001.A1S(this.audioManager));
        return this.audioManager.getStreamVolume(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int initPlayout(int i, int i2, double d, boolean z, int i3) {
        String str;
        String strA0q;
        int i4 = i3;
        this.threadChecker.A00();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("initPlayout(sampleRate=");
        sbA0k.append(i);
        sbA0k.append(", channels=");
        sbA0k.append(i2);
        sbA0k.append(", bufferSizeFactor=");
        sbA0k.append(d);
        Logging.m493d(TAG, AnonymousClass001.A0e(")", sbA0k));
        int i5 = i2 * 2;
        C208019u6 c208019u6 = this.latencyUtils;
        c208019u6.A03 = 0L;
        c208019u6.A02 = i * 5;
        c208019u6.A01 = 0;
        c208019u6.A00 = i5;
        c208019u6.A04 = true;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i5 * (i / 100));
        this.byteBuffer = byteBufferAllocateDirect;
        AbstractC165607oQ.A1V("byteBuffer.capacity: ", byteBufferAllocateDirect.capacity(), TAG);
        this.emptyBytes = new byte[this.byteBuffer.capacity()];
        nativeCacheDirectBufferAddress(this.byteBuffer, this.nativeAudioTrack);
        int i6 = i2 == 1 ? 4 : 12;
        int minBufferSize = AudioTrack.getMinBufferSize(i, i6, 2);
        if (minBufferSize == -2) {
            str = "Error while finding AudioTrack min buffer size: ERROR_BAD_VALUE";
        } else if (minBufferSize != -1) {
            AbstractC165607oQ.A1V("AudioTrack.getMinBufferSize = ", minBufferSize, TAG);
            int i7 = (int) (minBufferSize * d);
            int iCapacity = this.byteBuffer.capacity();
            if (!z) {
                if (i7 < iCapacity) {
                    reportWebRtcAudioTrackInitError(AbstractC10760Rg.A0s("AudioTrack.getMinBufferSize returned a size that is too small.  bufferSizeInBytes = ", " whereas the configured frame size is = ", " bytes. Falling back to buffer size = ", i7, this.byteBuffer.capacity(), i4));
                }
                if (this.audioTrack != null) {
                    strA0q = "Conflict with existing AudioTrack.";
                    reportWebRtcAudioTrackInitError(strA0q);
                    return -1;
                }
                try {
                    AudioTrack audioTrackCreateAudioTrackOnLollipopOrHigher = createAudioTrackOnLollipopOrHigher(i, i6, i4);
                    this.audioTrack = audioTrackCreateAudioTrackOnLollipopOrHigher;
                    if (audioTrackCreateAudioTrackOnLollipopOrHigher.getState() != 1) {
                        reportWebRtcAudioTrackInitError("Initialization of audio track failed.");
                        releaseAudioResources();
                        return -1;
                    }
                    WebRtcAudioEffects webRtcAudioEffects = this.effects;
                    if (webRtcAudioEffects != null) {
                        webRtcAudioEffects.enable(this.audioTrack.getAudioSessionId(), false);
                    }
                    logMainParameters();
                    logMainParametersExtended();
                    return i4;
                } catch (IllegalArgumentException e) {
                    reportWebRtcAudioTrackInitError(e.getMessage());
                    releaseAudioResources();
                    return -1;
                }
            }
            if (i7 < iCapacity) {
                strA0q = AbstractC10760Rg.A0q("AudioTrack.getMinBufferSize returns an invalid value. bufferSizeInBytes = ", " whereas the configured frame size is = ", AbstractC50862Ofx.A00(22), i7, this.byteBuffer.capacity());
                reportWebRtcAudioTrackInitError(strA0q);
                return -1;
            }
            i4 = i7;
            if (this.audioTrack != null) {
            }
        } else {
            str = "Error while finding AudioTrack min buffer size: ERROR";
        }
        reportWebRtcAudioTrackInitError(str);
        int i72 = (int) (minBufferSize * d);
        int iCapacity2 = this.byteBuffer.capacity();
        if (!z) {
        }
        i4 = i72;
        if (this.audioTrack != null) {
        }
    }

    private boolean isVolumeFixed() {
        return this.audioManager.isVolumeFixed();
    }

    private void logBufferCapacityInFrames() {
        Logging.m493d(TAG, AbstractC10760Rg.A0V("AudioTrack: buffer capacity in frames: ", this.audioTrack.getBufferCapacityInFrames()));
    }

    private void logBufferSizeInFrames() {
        Logging.m493d(TAG, AbstractC10760Rg.A0V("AudioTrack: buffer size in frames: ", this.audioTrack.getBufferSizeInFrames()));
    }

    private void logMainParameters() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioTrack: session ID: ");
        sbA0k.append(this.audioTrack.getAudioSessionId());
        sbA0k.append(", channels: ");
        sbA0k.append(this.audioTrack.getChannelCount());
        sbA0k.append(", sample rate: ");
        sbA0k.append(this.audioTrack.getSampleRate());
        sbA0k.append(", max gain: ");
        sbA0k.append(AudioTrack.getMaxVolume());
        Logging.m493d(TAG, sbA0k.toString());
    }

    private void logMainParametersExtended() {
        logBufferSizeInFrames();
        logBufferCapacityInFrames();
    }

    private void logUnderrunCount() {
        Logging.m493d(TAG, AbstractC10760Rg.A0V("underrun count: ", this.audioTrack.getUnderrunCount()));
    }

    private native void nativeCacheDirectBufferAddress(ByteBuffer byteBuffer, long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeGetPlayoutData(int i, long j);

    private native void nativeReportWebRtcAudioTrackError(String str, long j);

    private native void nativeReportWebRtcAudioTrackInitError(String str, long j);

    private native void nativeReportWebRtcAudioTrackStartError(String str, String str2, long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeReportWebRtcTrackLatencyInMs(int i, long j);

    private void releaseAudioResources() {
        Logging.m493d(TAG, "releaseAudioResources");
        AudioTrack audioTrack = this.audioTrack;
        if (audioTrack != null) {
            audioTrack.release();
            this.audioTrack = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportWebRtcAudioTrackError(String str) {
        Logging.m494e(TAG, AbstractC10760Rg.A0Z("Run-time playback error: ", str));
        WebRtcAudioUtils.logAudioState(TAG);
        nativeReportWebRtcAudioTrackError(AbstractC10760Rg.A0Z("Run-time playback error: ", str), this.nativeAudioTrack);
    }

    private void reportWebRtcAudioTrackInitError(String str) {
        Logging.m494e(TAG, AbstractC10760Rg.A0Z("Init playout error: ", str));
        WebRtcAudioUtils.logAudioState(TAG);
        nativeReportWebRtcAudioTrackInitError(AbstractC10760Rg.A0Z("Init playout error: ", str), this.nativeAudioTrack);
    }

    private void reportWebRtcAudioTrackStartError(EnumC198199Xz enumC198199Xz, String str) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Start playout error: ");
        sbA0k.append(enumC198199Xz);
        Logging.m494e(TAG, C18P.A0n(". ", str, sbA0k));
        WebRtcAudioUtils.logAudioState(TAG);
        nativeReportWebRtcAudioTrackStartError(enumC198199Xz.toString(), AbstractC10760Rg.A0Z("Start playout error: ", str), this.nativeAudioTrack);
    }

    public static synchronized void setAudioTrackUsageAttribute(int i) {
        Logging.m497w(TAG, AbstractC10760Rg.A0C(DEFAULT_USAGE, i, "Default usage attribute is changed from: ", " to "));
        usageAttribute = i;
    }

    private boolean setBuiltInEQPreset(int i) {
        Logging.m493d(TAG, AbstractC10760Rg.A0R("setBuiltInEQPreset(", ')', i));
        if (this.effects == null) {
            Logging.m494e(TAG, "Built-in audio effects are not supported on this platform");
            return false;
        }
        Logging.m497w(WebRtcAudioEffects.TAG, "Platform EQ is not supported");
        return false;
    }

    private boolean setBuiltInLEGainDb(int i) {
        Logging.m493d(TAG, AbstractC10760Rg.A0R("setBuiltInLEGainDb(", ')', i));
        WebRtcAudioEffects webRtcAudioEffects = this.effects;
        if (webRtcAudioEffects != null) {
            return webRtcAudioEffects.setBuiltInLEGainDb(i);
        }
        Logging.m494e(TAG, "Built-in audio effects are not supported on this platform");
        return false;
    }

    public static void setErrorCallback(InterfaceC21917Acb interfaceC21917Acb) {
        Logging.m493d(TAG, "Set extended error callback");
        errorCallback = interfaceC21917Acb;
    }

    public static void setSpeakerMute(boolean z) {
        Logging.m497w(TAG, AbstractC10760Rg.A19("setSpeakerMute(", ")", z));
        speakerMute = z;
    }

    private boolean setStreamVolume(int i) {
        this.threadChecker.A00();
        Logging.m493d(TAG, AbstractC10760Rg.A0i("setStreamVolume(", ")", i));
        assertTrue(AnonymousClass001.A1S(this.audioManager));
        if (this.audioManager.isVolumeFixed()) {
            Logging.m494e(TAG, "The device implements a fixed volume policy.");
            return false;
        }
        this.audioManager.setStreamVolume(0, i, 0);
        return true;
    }

    private boolean startPlayout() throws IllegalStateException {
        this.threadChecker.A00();
        Logging.m493d(TAG, "startPlayout");
        assertTrue(AnonymousClass001.A1S(this.audioTrack));
        assertTrue(AnonymousClass001.A1T(this.audioThread));
        try {
            this.audioTrack.play();
            if (this.audioTrack.getPlayState() != 3) {
                reportWebRtcAudioTrackStartError(EnumC198199Xz.AUDIO_TRACK_START_STATE_MISMATCH, AbstractC10760Rg.A0V("AudioTrack.play failed - incorrect state :", this.audioTrack.getPlayState()));
                releaseAudioResources();
                return false;
            }
            C21681AWd c21681AWd = new C21681AWd(this);
            this.audioThread = c21681AWd;
            c21681AWd.start();
            return true;
        } catch (IllegalStateException e) {
            reportWebRtcAudioTrackStartError(EnumC198199Xz.AUDIO_TRACK_START_EXCEPTION, AbstractC10760Rg.A1C("AudioTrack.play failed: ", e));
            releaseAudioResources();
            return false;
        }
    }

    private boolean stopPlayout() {
        this.threadChecker.A00();
        Logging.m493d(TAG, "stopPlayout");
        assertTrue(AnonymousClass001.A1S(this.audioThread));
        logUnderrunCount();
        C21681AWd c21681AWd = this.audioThread;
        Logging.m493d(TAG, "stopThread");
        c21681AWd.A00 = false;
        Logging.m493d(TAG, "Stopping the AudioTrackThread...");
        this.audioThread.interrupt();
        if (!ThreadUtils.joinUninterruptibly(this.audioThread, 2000L)) {
            Logging.m494e(TAG, "Join of AudioTrackThread timed out.");
            WebRtcAudioUtils.logAudioState(TAG);
        }
        Logging.m493d(TAG, "AudioTrackThread has now been stopped.");
        this.audioThread = null;
        releaseAudioResources();
        return true;
    }

    @Deprecated
    public static void setErrorCallback(InterfaceC21918Acc interfaceC21918Acc) {
        Logging.m493d(TAG, "Set error callback (deprecated");
        errorCallbackOld = interfaceC21918Acc;
    }
}
