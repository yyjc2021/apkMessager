package org.webrtc.voiceengine;

import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.os.Build;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.Timer;
import org.webrtc.ContextUtils;
import org.webrtc.Logging;
import org.webrtc.audio.VolumeLogger;
import p000X.AbstractC10760Rg;
import p000X.C0RU;
import p000X.C21686AWl;
import p000X.C8UU;

/* loaded from: classes5.dex */
public class WebRtcAudioManager {
    public static final int BITS_PER_SAMPLE = 16;
    public static final boolean DEBUG = false;
    public static final int DEFAULT_FRAME_PER_BUFFER = 256;
    public static final String TAG = "WebRtcAudioManager";
    public static final boolean blacklistDeviceForAAudioUsage = true;
    public static boolean blacklistDeviceForOpenSLESUsage;
    public static boolean blacklistDeviceForOpenSLESUsageIsOverridden;
    public static boolean useStereoInput;
    public static boolean useStereoOutput;
    public boolean aAudio;
    public final AudioManager audioManager;
    public boolean hardwareAEC;
    public boolean hardwareAGC;
    public boolean hardwareDP;
    public boolean hardwareEQ;
    public boolean hardwareLE;
    public boolean hardwareNS;
    public boolean initialized;
    public int inputBufferSize;
    public int inputChannels;
    public boolean lowLatencyInput;
    public boolean lowLatencyOutput;
    public final long nativeAudioManager;
    public int nativeChannels;
    public int nativeSampleRate;
    public int outputBufferSize;
    public int outputChannels;
    public boolean proAudio;
    public int sampleRate;
    public final C8UU volumeLogger;

    public WebRtcAudioManager(long j) {
        this(j, false);
    }

    public static void assertTrue(boolean z) {
        if (!z) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    private void dispose() {
        C8UU c8uu;
        Timer timer;
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("dispose", WebRtcAudioUtils.getThreadInfo()));
        if (!this.initialized || (timer = (c8uu = this.volumeLogger).A00) == null) {
            return;
        }
        timer.cancel();
        c8uu.A00 = null;
    }

    private void enableCommunicationMode() {
        this.audioManager.setMode(3);
    }

    private int getLowLatencyInputFramesPerBuffer() {
        boolean zIsLowLatencyInputSupported = isLowLatencyInputSupported();
        if (zIsLowLatencyInputSupported) {
            return getLowLatencyOutputFramesPerBuffer();
        }
        assertTrue(zIsLowLatencyInputSupported);
        throw C0RU.createAndThrow();
    }

    private int getLowLatencyOutputFramesPerBuffer() {
        boolean zIsLowLatencyOutputSupported = isLowLatencyOutputSupported();
        if (!zIsLowLatencyOutputSupported) {
            assertTrue(zIsLowLatencyOutputSupported);
            throw C0RU.createAndThrow();
        }
        String property = this.audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        if (property != null) {
            return Integer.parseInt(property);
        }
        return 256;
    }

    public static int getMinInputFrameSize(int i, int i2) {
        return AudioRecord.getMinBufferSize(i, i2 == 1 ? 16 : 12, 2) / (i2 * 2);
    }

    public static int getMinOutputFrameSize(int i, int i2) {
        return AudioTrack.getMinBufferSize(i, i2 == 1 ? 4 : 12, 2) / (i2 * 2);
    }

    private int getNativeOutputSampleRate() {
        if (WebRtcAudioUtils.runningOnEmulator()) {
            Logging.m493d(TAG, "Running emulator, overriding sample rate to 8 kHz.");
            return 8000;
        }
        if (WebRtcAudioUtils.isDefaultSampleRateOverridden()) {
            Logging.m493d(TAG, AbstractC10760Rg.A0i("Default sample rate is overriden to ", " Hz", WebRtcAudioUtils.getDefaultSampleRateHz()));
            return WebRtcAudioUtils.getDefaultSampleRateHz();
        }
        int sampleRateForApiLevel = getSampleRateForApiLevel();
        Logging.m493d(TAG, AbstractC10760Rg.A0i("Sample rate is set to ", " Hz", sampleRateForApiLevel));
        return sampleRateForApiLevel;
    }

    private int getSampleRateForApiLevel() {
        String property = this.audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        return property == null ? WebRtcAudioUtils.getDefaultSampleRateHz() : Integer.parseInt(property);
    }

    public static synchronized boolean getStereoInput() {
        return useStereoInput;
    }

    public static synchronized boolean getStereoOutput() {
        return useStereoOutput;
    }

    private boolean hasEarpiece() {
        return ContextUtils.applicationContext.getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    private boolean init() {
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("init", WebRtcAudioUtils.getThreadInfo()));
        if (!this.initialized) {
            Logging.m493d(TAG, AbstractC10760Rg.A0Z("audio mode is: ", WebRtcAudioUtils.modeToString(this.audioManager.getMode())));
            this.initialized = true;
            C8UU c8uu = this.volumeLogger;
            Timer timer = new Timer(VolumeLogger.THREAD_NAME);
            c8uu.A00 = timer;
            AudioManager audioManager = c8uu.A01;
            timer.schedule(new C21686AWl(c8uu, audioManager.getStreamMaxVolume(2), audioManager.getStreamMaxVolume(0)), 0L, LocationComponentOptions.STALE_STATE_DELAY_MS);
            Logging.m493d(TAG, "init finished");
        }
        return true;
    }

    private boolean initWithoutLogging() {
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("initWithoutLogging", WebRtcAudioUtils.getThreadInfo()));
        if (!this.initialized) {
            this.initialized = true;
            Logging.m493d(TAG, "initWithoutLogging finished");
        }
        return true;
    }

    private boolean isAAudioSupported() {
        Logging.m497w(TAG, "AAudio support is currently disabled on all devices!");
        return false;
    }

    public static boolean isAcousticEchoCancelerSupported() {
        return WebRtcAudioEffects.canUseAcousticEchoCanceler();
    }

    private boolean isCommunicationModeEnabled() {
        return this.audioManager.getMode() == 3;
    }

    private boolean isDeviceBlacklistedForOpenSLESUsage() {
        boolean zDeviceIsBlacklistedForOpenSLESUsage = blacklistDeviceForOpenSLESUsageIsOverridden ? blacklistDeviceForOpenSLESUsage : WebRtcAudioUtils.deviceIsBlacklistedForOpenSLESUsage();
        if (zDeviceIsBlacklistedForOpenSLESUsage) {
            Logging.m493d(TAG, AbstractC10760Rg.A0Z(Build.MODEL, " is blacklisted for OpenSL ES usage!"));
        }
        return zDeviceIsBlacklistedForOpenSLESUsage;
    }

    public static boolean isDynamicsProcessingSupported() {
        Logging.m497w(TAG, AbstractC10760Rg.A1D("isDynamicsProcessingSupported() ", WebRtcAudioEffects.canUseDynamicsProcessing()));
        return WebRtcAudioEffects.canUseDynamicsProcessing();
    }

    public static boolean isLoudnessEnhancerSupported() {
        Logging.m497w(TAG, AbstractC10760Rg.A1D("isLoudnessEnhancerSupported() ", WebRtcAudioEffects.canUseLoudnessEnhancer()));
        return WebRtcAudioEffects.canUseLoudnessEnhancer();
    }

    private boolean isLowLatencyOutputSupported() {
        return ContextUtils.applicationContext.getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
    }

    public static boolean isNoiseSuppressorSupported() {
        return WebRtcAudioEffects.canUseNoiseSuppressor();
    }

    private boolean isProAudioSupported() {
        return ContextUtils.applicationContext.getPackageManager().hasSystemFeature("android.hardware.audio.pro");
    }

    private native void nativeCacheAudioParameters(int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i4, int i5, long j);

    public static synchronized void setBlacklistDeviceForOpenSLESUsage(boolean z) {
        blacklistDeviceForOpenSLESUsageIsOverridden = true;
        blacklistDeviceForOpenSLESUsage = z;
    }

    public static synchronized void setStereoInput(boolean z) {
        Logging.m497w(TAG, AbstractC10760Rg.A0T("Overriding default input behavior: setStereoInput(", ')', z));
        useStereoInput = z;
    }

    public static synchronized void setStereoOutput(boolean z) {
        Logging.m497w(TAG, AbstractC10760Rg.A0T("Overriding default output behavior: setStereoOutput(", ')', z));
        useStereoOutput = z;
    }

    private void storeAudioParameters() {
        this.outputChannels = getStereoOutput() ? 2 : 1;
        this.inputChannels = getStereoInput() ? 2 : 1;
        this.sampleRate = getNativeOutputSampleRate();
        this.hardwareAEC = WebRtcAudioEffects.canUseAcousticEchoCanceler();
        this.hardwareAGC = false;
        this.hardwareNS = WebRtcAudioEffects.canUseNoiseSuppressor();
        this.hardwareLE = isLoudnessEnhancerSupported();
        this.hardwareDP = isDynamicsProcessingSupported();
        this.lowLatencyOutput = isLowLatencyOutputSupported();
        this.lowLatencyInput = isLowLatencyInputSupported();
        this.proAudio = isProAudioSupported();
        Logging.m497w(TAG, "AAudio support is currently disabled on all devices!");
        this.aAudio = false;
        this.outputBufferSize = this.lowLatencyOutput ? getLowLatencyOutputFramesPerBuffer() : getMinOutputFrameSize(this.sampleRate, this.outputChannels);
        this.inputBufferSize = this.lowLatencyInput ? getLowLatencyInputFramesPerBuffer() : getMinInputFrameSize(this.sampleRate, this.inputChannels);
    }

    public boolean isLowLatencyInputSupported() {
        return isLowLatencyOutputSupported();
    }

    public WebRtcAudioManager(long j, boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("ctor", WebRtcAudioUtils.getThreadInfo()));
        this.nativeAudioManager = j;
        AudioManager audioManager = (AudioManager) ContextUtils.applicationContext.getSystemService("audio");
        this.audioManager = audioManager;
        this.volumeLogger = new C8UU(audioManager);
        storeAudioParameters();
        nativeCacheAudioParameters(this.sampleRate, this.outputChannels, this.inputChannels, this.hardwareAEC, this.hardwareAGC, this.hardwareNS, this.hardwareLE, this.hardwareDP, this.lowLatencyOutput, this.lowLatencyInput, this.proAudio, this.aAudio, this.outputBufferSize, this.inputBufferSize, j);
        if (!z) {
            Logging.m493d(TAG, "ctor logAudioState begin");
            WebRtcAudioUtils.logAudioState(TAG);
            Logging.m493d(TAG, "ctor logAudioState finished");
        }
    }
}
