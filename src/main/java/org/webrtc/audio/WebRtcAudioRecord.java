package org.webrtc.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.webrtc.Logging;
import org.webrtc.ThreadUtils;
import org.webrtc.audio.JavaAudioDeviceModule;
import p000X.AbstractC10760Rg;
import p000X.AbstractC13400bm;
import p000X.AbstractC165607oQ;
import p000X.AnonymousClass001;
import p000X.C18P;

/* loaded from: classes5.dex */
public class WebRtcAudioRecord {
    public static final int AUDIO_RECORD_START = 0;
    public static final int AUDIO_RECORD_STOP = 1;
    public static final long AUDIO_RECORD_THREAD_JOIN_TIMEOUT_MS = 2000;
    public static final int BUFFERS_PER_SECOND = 100;
    public static final int BUFFER_SIZE_FACTOR = 2;
    public static final int CALLBACK_BUFFER_SIZE_MS = 10;
    public static final int CHECK_REC_STATUS_DELAY_MS = 100;
    public static final int DEFAULT_AUDIO_FORMAT = 2;
    public static final int DEFAULT_AUDIO_SOURCE = 7;
    public static final String TAG = "WebRtcAudioRecordExternal";
    public static final AtomicInteger nextSchedulerId = new AtomicInteger(0);
    public final int audioFormat;
    public final AudioManager audioManager;
    public AudioRecord audioRecord;
    public final JavaAudioDeviceModule.SamplesReadyCallback audioSamplesReadyCallback;
    public final int audioSource;
    public final AtomicReference audioSourceMatchesRecordingSessionRef;
    public AudioRecordThread audioThread;
    public ByteBuffer byteBuffer;
    public final Context context;
    public final WebRtcAudioEffects effects;
    public byte[] emptyBytes;
    public final JavaAudioDeviceModule.AudioRecordErrorCallback errorCallback;
    public final ScheduledExecutorService executor;
    public ScheduledFuture future;
    public final boolean isAcousticEchoCancelerSupported;
    public final boolean isNoiseSuppressorSupported;
    public volatile boolean microphoneMute;
    public long nativeAudioRecord;
    public AudioDeviceInfo preferredDevice;
    public final JavaAudioDeviceModule.AudioRecordStateCallback stateCallback;

    public class AudioRecordThread extends Thread {
        public volatile boolean keepAlive;

        public AudioRecordThread(String str) {
            super(str);
            this.keepAlive = true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IllegalStateException {
            AbstractC13400bm.A00(-19, -1469562227);
            Logging.m493d(WebRtcAudioRecord.TAG, AbstractC10760Rg.A0Z("AudioRecordThread", WebRtcAudioUtils.getThreadInfo()));
            WebRtcAudioRecord.assertTrue(AnonymousClass001.A1P(WebRtcAudioRecord.this.audioRecord.getRecordingState(), 3));
            WebRtcAudioRecord.this.doAudioRecordStateCallback(0);
            System.nanoTime();
            AudioTimestamp audioTimestamp = new AudioTimestamp();
            while (this.keepAlive) {
                WebRtcAudioRecord webRtcAudioRecord = WebRtcAudioRecord.this;
                AudioRecord audioRecord = webRtcAudioRecord.audioRecord;
                ByteBuffer byteBuffer = webRtcAudioRecord.byteBuffer;
                int i = audioRecord.read(byteBuffer, byteBuffer.capacity());
                if (i == WebRtcAudioRecord.this.byteBuffer.capacity()) {
                    if (WebRtcAudioRecord.this.microphoneMute) {
                        WebRtcAudioRecord.this.byteBuffer.clear();
                        WebRtcAudioRecord webRtcAudioRecord2 = WebRtcAudioRecord.this;
                        webRtcAudioRecord2.byteBuffer.put(webRtcAudioRecord2.emptyBytes);
                    }
                    if (this.keepAlive) {
                        long j = WebRtcAudioRecord.this.audioRecord.getTimestamp(audioTimestamp, 0) == 0 ? audioTimestamp.nanoTime : 0L;
                        WebRtcAudioRecord webRtcAudioRecord3 = WebRtcAudioRecord.this;
                        webRtcAudioRecord3.nativeDataIsRecorded(webRtcAudioRecord3.nativeAudioRecord, i, j);
                    }
                    WebRtcAudioRecord webRtcAudioRecord4 = WebRtcAudioRecord.this;
                    if (webRtcAudioRecord4.audioSamplesReadyCallback != null) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(webRtcAudioRecord4.byteBuffer.array(), WebRtcAudioRecord.this.byteBuffer.arrayOffset(), WebRtcAudioRecord.this.byteBuffer.capacity() + WebRtcAudioRecord.this.byteBuffer.arrayOffset());
                        WebRtcAudioRecord webRtcAudioRecord5 = WebRtcAudioRecord.this;
                        webRtcAudioRecord5.audioSamplesReadyCallback.onWebRtcAudioRecordSamplesReady(new JavaAudioDeviceModule.AudioSamples(webRtcAudioRecord5.audioRecord.getAudioFormat(), WebRtcAudioRecord.this.audioRecord.getChannelCount(), WebRtcAudioRecord.this.audioRecord.getSampleRate(), bArrCopyOfRange));
                    }
                } else {
                    String strA0V = AbstractC10760Rg.A0V("AudioRecord.read failed: ", i);
                    Logging.m494e(WebRtcAudioRecord.TAG, strA0V);
                    if (i == -3) {
                        this.keepAlive = false;
                        WebRtcAudioRecord.this.reportWebRtcAudioRecordError(strA0V);
                    }
                }
            }
            try {
                AudioRecord audioRecord2 = WebRtcAudioRecord.this.audioRecord;
                if (audioRecord2 != null) {
                    audioRecord2.stop();
                    WebRtcAudioRecord.this.doAudioRecordStateCallback(1);
                }
            } catch (IllegalStateException e) {
                Logging.m494e(WebRtcAudioRecord.TAG, AbstractC10760Rg.A1C("AudioRecord.stop failed: ", e));
            }
        }

        public void stopThread() {
            Logging.m493d(WebRtcAudioRecord.TAG, "stopThread");
            this.keepAlive = false;
        }
    }

    public WebRtcAudioRecord(Context context, ScheduledExecutorService scheduledExecutorService, AudioManager audioManager, int i, int i2, JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback, JavaAudioDeviceModule.AudioRecordStateCallback audioRecordStateCallback, JavaAudioDeviceModule.SamplesReadyCallback samplesReadyCallback, boolean z, boolean z2) {
        this.effects = new WebRtcAudioEffects();
        this.audioSourceMatchesRecordingSessionRef = new AtomicReference();
        if (z && !WebRtcAudioEffects.isAcousticEchoCancelerSupported()) {
            throw AnonymousClass001.A0L("HW AEC not supported");
        }
        if (z2 && !WebRtcAudioEffects.isNoiseSuppressorSupported()) {
            throw AnonymousClass001.A0L("HW NS not supported");
        }
        this.context = context;
        this.executor = scheduledExecutorService;
        this.audioManager = audioManager;
        this.audioSource = i;
        this.audioFormat = i2;
        this.errorCallback = audioRecordErrorCallback;
        this.stateCallback = audioRecordStateCallback;
        this.audioSamplesReadyCallback = samplesReadyCallback;
        this.isAcousticEchoCancelerSupported = z;
        this.isNoiseSuppressorSupported = z2;
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("ctor", WebRtcAudioUtils.getThreadInfo()));
    }

    public static void assertTrue(boolean z) {
        if (!z) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    public static String audioStateToString(int i) {
        return i != 0 ? i != 1 ? "INVALID" : "STOP" : "START";
    }

    private int channelCountToConfiguration(int i) {
        return i == 1 ? 16 : 12;
    }

    public static boolean checkDeviceMatch(AudioDeviceInfo audioDeviceInfo, AudioDeviceInfo audioDeviceInfo2) {
        return audioDeviceInfo.getId() == audioDeviceInfo2.getId() && audioDeviceInfo.getType() == audioDeviceInfo2.getType();
    }

    public static AudioRecord createAudioRecordOnLowerThanM(int i, int i2, int i3, int i4, int i5) {
        Logging.m493d(TAG, "createAudioRecordOnLowerThanM");
        return new AudioRecord(i, i2, i3, i4, i5);
    }

    public static AudioRecord createAudioRecordOnMOrHigher(int i, int i2, int i3, int i4, int i5) {
        Logging.m493d(TAG, "createAudioRecordOnMOrHigher");
        return new AudioRecord.Builder().setAudioSource(i).setAudioFormat(new AudioFormat.Builder().setEncoding(i4).setSampleRate(i2).setChannelMask(i3).build()).setBufferSizeInBytes(i5).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doAudioRecordStateCallback(int i) {
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("doAudioRecordStateCallback: ", audioStateToString(i)));
        JavaAudioDeviceModule.AudioRecordStateCallback audioRecordStateCallback = this.stateCallback;
        if (audioRecordStateCallback != null) {
            if (i == 0) {
                audioRecordStateCallback.onWebRtcAudioRecordStart();
            } else if (i == 1) {
                audioRecordStateCallback.onWebRtcAudioRecordStop();
            } else {
                Logging.m494e(TAG, "Invalid audio state");
            }
        }
    }

    private boolean enableBuiltInAEC(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A19("enableBuiltInAEC(", ")", z));
        return this.effects.setAEC(z);
    }

    private boolean enableBuiltInNS(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A19("enableBuiltInNS(", ")", z));
        return this.effects.setNS(z);
    }

    public static int getBytesPerSample(int i) {
        int i2 = 1;
        if (i != 1 && i != 2) {
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    if (i != 13) {
                        throw AbstractC10760Rg.A03("Bad audio format ", i);
                    }
                }
            }
            return i2;
        }
        return 2;
    }

    private int initRecording(int i, int i2) throws IllegalStateException {
        String strA0V;
        String message;
        AudioRecord audioRecord;
        Logging.m493d(TAG, AbstractC10760Rg.A0q("initRecording(sampleRate=", ", channels=", ")", i, i2));
        if (this.audioRecord != null) {
            strA0V = "InitRecording called twice without StopRecording.";
        } else {
            int i3 = i / 100;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(getBytesPerSample(this.audioFormat) * i2 * i3);
            this.byteBuffer = byteBufferAllocateDirect;
            if (byteBufferAllocateDirect.hasArray()) {
                AbstractC165607oQ.A1V("byteBuffer.capacity: ", this.byteBuffer.capacity(), TAG);
                this.emptyBytes = new byte[this.byteBuffer.capacity()];
                nativeCacheDirectBufferAddress(this.nativeAudioRecord, this.byteBuffer);
                int iChannelCountToConfiguration = channelCountToConfiguration(i2);
                int minBufferSize = AudioRecord.getMinBufferSize(i, iChannelCountToConfiguration, this.audioFormat);
                if (minBufferSize != -1 && minBufferSize != -2) {
                    AbstractC165607oQ.A1V("AudioRecord.getMinBufferSize: ", minBufferSize, TAG);
                    int iMax = Math.max(minBufferSize * 2, this.byteBuffer.capacity());
                    AbstractC165607oQ.A1V("bufferSizeInBytes: ", iMax, TAG);
                    try {
                        this.audioRecord = createAudioRecordOnMOrHigher(this.audioSource, i, iChannelCountToConfiguration, this.audioFormat, iMax);
                        this.audioSourceMatchesRecordingSessionRef.set(null);
                        AudioDeviceInfo audioDeviceInfo = this.preferredDevice;
                        if (audioDeviceInfo != null) {
                            setPreferredDevice(audioDeviceInfo);
                        }
                        audioRecord = this.audioRecord;
                    } catch (IllegalArgumentException | UnsupportedOperationException e) {
                        message = e.getMessage();
                    }
                    if (audioRecord == null || audioRecord.getState() != 1) {
                        message = "Creation or initialization of audio recorder failed.";
                        reportWebRtcAudioRecordInitError(message);
                        releaseAudioResources();
                        return -1;
                    }
                    this.effects.enable(this.audioRecord.getAudioSessionId());
                    logMainParameters();
                    logMainParametersExtended();
                    int iLogRecordingConfigurations = logRecordingConfigurations(this.audioRecord, false);
                    if (iLogRecordingConfigurations != 0) {
                        Logging.m497w(TAG, AbstractC10760Rg.A0V("Potential microphone conflict. Active sessions: ", iLogRecordingConfigurations));
                    }
                    return i3;
                }
                strA0V = AbstractC10760Rg.A0V("AudioRecord.getMinBufferSize failed: ", minBufferSize);
            } else {
                strA0V = "ByteBuffer does not have backing array.";
            }
        }
        reportWebRtcAudioRecordInitError(strA0V);
        return -1;
    }

    public static boolean logActiveRecordingConfigs(int i, List list) {
        assertTrue(!list.isEmpty());
        Iterator it = list.iterator();
        String string = "AudioRecordingConfigurations: ";
        while (true) {
            Logging.m493d(TAG, string);
            if (!it.hasNext()) {
                return true;
            }
            AudioRecordingConfiguration audioRecordingConfiguration = (AudioRecordingConfiguration) it.next();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            int clientAudioSource = audioRecordingConfiguration.getClientAudioSource();
            sbA0k.append("  client audio source=");
            sbA0k.append(WebRtcAudioUtils.audioSourceToString(clientAudioSource));
            sbA0k.append(", client session id=");
            sbA0k.append(audioRecordingConfiguration.getClientAudioSessionId());
            sbA0k.append(" (");
            sbA0k.append(i);
            sbA0k.append(")");
            sbA0k.append("\n");
            AudioFormat format = audioRecordingConfiguration.getFormat();
            sbA0k.append("  Device AudioFormat: ");
            sbA0k.append("channel count=");
            sbA0k.append(format.getChannelCount());
            sbA0k.append(", channel index mask=");
            sbA0k.append(format.getChannelIndexMask());
            sbA0k.append(", channel mask=");
            sbA0k.append(WebRtcAudioUtils.channelMaskToString(format.getChannelMask()));
            sbA0k.append(", encoding=");
            sbA0k.append(WebRtcAudioUtils.audioEncodingToString(format.getEncoding()));
            sbA0k.append(", sample rate=");
            sbA0k.append(format.getSampleRate());
            sbA0k.append("\n");
            AudioFormat clientFormat = audioRecordingConfiguration.getClientFormat();
            sbA0k.append("  Client AudioFormat: ");
            sbA0k.append("channel count=");
            sbA0k.append(clientFormat.getChannelCount());
            sbA0k.append(", channel index mask=");
            sbA0k.append(clientFormat.getChannelIndexMask());
            sbA0k.append(", channel mask=");
            sbA0k.append(WebRtcAudioUtils.channelMaskToString(clientFormat.getChannelMask()));
            sbA0k.append(", encoding=");
            sbA0k.append(WebRtcAudioUtils.audioEncodingToString(clientFormat.getEncoding()));
            sbA0k.append(", sample rate=");
            sbA0k.append(clientFormat.getSampleRate());
            sbA0k.append("\n");
            AudioDeviceInfo audioDevice = audioRecordingConfiguration.getAudioDevice();
            if (audioDevice != null) {
                assertTrue(audioDevice.isSource());
                sbA0k.append("  AudioDevice: ");
                sbA0k.append("type=");
                sbA0k.append(WebRtcAudioUtils.deviceTypeToString(audioDevice.getType()));
                sbA0k.append(", id=");
                sbA0k.append(audioDevice.getId());
            }
            string = sbA0k.toString();
        }
    }

    private void logMainParameters() {
        Logging.m493d(TAG, AbstractC10760Rg.A0s("AudioRecord: session ID: ", ", channels: ", ", sample rate: ", this.audioRecord.getAudioSessionId(), this.audioRecord.getChannelCount(), this.audioRecord.getSampleRate()));
    }

    private void logMainParametersExtended() {
        Logging.m493d(TAG, AbstractC10760Rg.A0V("AudioRecord: buffer size in frames: ", this.audioRecord.getBufferSizeInFrames()));
    }

    private int logRecordingConfigurations(AudioRecord audioRecord, boolean z) {
        int size = 0;
        if (audioRecord != null) {
            List<AudioRecordingConfiguration> activeRecordingConfigurations = this.audioManager.getActiveRecordingConfigurations();
            size = activeRecordingConfigurations.size();
            AbstractC165607oQ.A1V("Number of active recording sessions: ", size, TAG);
            if (size > 0) {
                logActiveRecordingConfigs(audioRecord.getAudioSessionId(), activeRecordingConfigurations);
                if (z) {
                    this.audioSourceMatchesRecordingSessionRef.set(Boolean.valueOf(verifyAudioConfig(audioRecord.getAudioSource(), audioRecord.getAudioSessionId(), audioRecord.getFormat(), audioRecord.getRoutedDevice(), activeRecordingConfigurations)));
                }
            }
        }
        return size;
    }

    private native void nativeCacheDirectBufferAddress(long j, ByteBuffer byteBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeDataIsRecorded(long j, int i, long j2);

    public static ScheduledExecutorService newDefaultScheduler() {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        return Executors.newScheduledThreadPool(0, new ThreadFactory() { // from class: org.webrtc.audio.WebRtcAudioRecord.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                threadNewThread.setName(String.format("WebRtcAudioRecordScheduler-%s-%s", AnonymousClass001.A1a(Integer.valueOf(WebRtcAudioRecord.nextSchedulerId.getAndIncrement()), atomicInteger.getAndIncrement())));
                return threadNewThread;
            }
        });
    }

    private void releaseAudioResources() {
        Logging.m493d(TAG, "releaseAudioResources");
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord != null) {
            audioRecord.release();
            this.audioRecord = null;
        }
        this.audioSourceMatchesRecordingSessionRef.set(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportWebRtcAudioRecordError(String str) {
        Logging.m494e(TAG, AbstractC10760Rg.A0Z("Run-time recording error: ", str));
        WebRtcAudioUtils.logAudioState(TAG, this.context, this.audioManager);
        JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback = this.errorCallback;
        if (audioRecordErrorCallback != null) {
            audioRecordErrorCallback.onWebRtcAudioRecordError(str);
        }
    }

    private void reportWebRtcAudioRecordInitError(String str) {
        Logging.m494e(TAG, AbstractC10760Rg.A0Z("Init recording error: ", str));
        WebRtcAudioUtils.logAudioState(TAG, this.context, this.audioManager);
        logRecordingConfigurations(this.audioRecord, false);
        JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback = this.errorCallback;
        if (audioRecordErrorCallback != null) {
            audioRecordErrorCallback.onWebRtcAudioRecordInitError(str);
        }
    }

    private void reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode audioRecordStartErrorCode, String str) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Start recording error: ");
        sbA0k.append(audioRecordStartErrorCode);
        Logging.m494e(TAG, C18P.A0n(". ", str, sbA0k));
        WebRtcAudioUtils.logAudioState(TAG, this.context, this.audioManager);
        logRecordingConfigurations(this.audioRecord, false);
        JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback = this.errorCallback;
        if (audioRecordErrorCallback != null) {
            audioRecordErrorCallback.onWebRtcAudioRecordStartError(audioRecordStartErrorCode, str);
        }
    }

    private void scheduleLogRecordingConfigurationsTask(final AudioRecord audioRecord) {
        Logging.m493d(TAG, "scheduleLogRecordingConfigurationsTask");
        Callable callable = new Callable() { // from class: org.webrtc.audio.WebRtcAudioRecord$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m500xd3061741(audioRecord);
            }
        };
        ScheduledFuture scheduledFuture = this.future;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            this.future.cancel(true);
        }
        this.future = this.executor.schedule(callable, 100L, TimeUnit.MILLISECONDS);
    }

    private boolean startRecording() throws IllegalStateException {
        Logging.m493d(TAG, "startRecording");
        assertTrue(AnonymousClass001.A1S(this.audioRecord));
        assertTrue(AnonymousClass001.A1T(this.audioThread));
        try {
            this.audioRecord.startRecording();
            if (this.audioRecord.getRecordingState() != 3) {
                reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode.AUDIO_RECORD_START_STATE_MISMATCH, AbstractC10760Rg.A0V("AudioRecord.startRecording failed - incorrect state: ", this.audioRecord.getRecordingState()));
                return false;
            }
            AudioRecordThread audioRecordThread = new AudioRecordThread("AudioRecordJavaThread");
            this.audioThread = audioRecordThread;
            audioRecordThread.start();
            scheduleLogRecordingConfigurationsTask(this.audioRecord);
            return true;
        } catch (IllegalStateException e) {
            reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode.AUDIO_RECORD_START_EXCEPTION, AbstractC10760Rg.A1C("AudioRecord.startRecording failed: ", e));
            return false;
        }
    }

    private boolean stopRecording() {
        Logging.m493d(TAG, "stopRecording");
        assertTrue(AnonymousClass001.A1S(this.audioThread));
        ScheduledFuture scheduledFuture = this.future;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isDone()) {
                this.future.cancel(true);
            }
            this.future = null;
        }
        this.audioThread.stopThread();
        if (!ThreadUtils.joinUninterruptibly(this.audioThread, 2000L)) {
            Logging.m494e(TAG, "Join of AudioRecordJavaThread timed out");
            WebRtcAudioUtils.logAudioState(TAG, this.context, this.audioManager);
        }
        this.audioThread = null;
        this.effects.release();
        releaseAudioResources();
        return true;
    }

    public static boolean verifyAudioConfig(int i, int i2, AudioFormat audioFormat, AudioDeviceInfo audioDeviceInfo, List list) {
        assertTrue(!list.isEmpty());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioRecordingConfiguration audioRecordingConfiguration = (AudioRecordingConfiguration) it.next();
            AudioDeviceInfo audioDevice = audioRecordingConfiguration.getAudioDevice();
            if (audioDevice != null && audioRecordingConfiguration.getClientAudioSource() == i && audioRecordingConfiguration.getClientAudioSessionId() == i2 && audioRecordingConfiguration.getClientFormat().getEncoding() == audioFormat.getEncoding() && audioRecordingConfiguration.getClientFormat().getSampleRate() == audioFormat.getSampleRate() && audioRecordingConfiguration.getClientFormat().getChannelMask() == audioFormat.getChannelMask() && audioRecordingConfiguration.getClientFormat().getChannelIndexMask() == audioFormat.getChannelIndexMask() && audioRecordingConfiguration.getFormat().getEncoding() != 0 && audioRecordingConfiguration.getFormat().getSampleRate() > 0 && (audioRecordingConfiguration.getFormat().getChannelMask() != 0 || audioRecordingConfiguration.getFormat().getChannelIndexMask() != 0)) {
                if (checkDeviceMatch(audioDevice, audioDeviceInfo)) {
                    Logging.m493d(TAG, "verifyAudioConfig: PASS");
                    return true;
                }
            }
        }
        Logging.m494e(TAG, "verifyAudioConfig: FAILED");
        return false;
    }

    public boolean isAcousticEchoCancelerSupported() {
        return this.isAcousticEchoCancelerSupported;
    }

    public boolean isAudioConfigVerified() {
        return this.audioSourceMatchesRecordingSessionRef.get() != null;
    }

    public boolean isAudioSourceMatchingRecordingSession() {
        Boolean bool = (Boolean) this.audioSourceMatchesRecordingSessionRef.get();
        if (bool != null) {
            return bool.booleanValue();
        }
        Logging.m497w(TAG, "Audio configuration has not yet been verified");
        return false;
    }

    public boolean isNoiseSuppressorSupported() {
        return this.isNoiseSuppressorSupported;
    }

    /* renamed from: lambda$scheduleLogRecordingConfigurationsTask$0$org-webrtc-audio-WebRtcAudioRecord */
    public /* synthetic */ String m500xd3061741(AudioRecord audioRecord) {
        if (this.audioRecord == audioRecord) {
            logRecordingConfigurations(audioRecord, true);
            return "Scheduled task is done";
        }
        Logging.m493d(TAG, "audio record has changed");
        return "Scheduled task is done";
    }

    public void setMicrophoneMute(boolean z) {
        Logging.m497w(TAG, AbstractC10760Rg.A19("setMicrophoneMute(", ")", z));
        this.microphoneMute = z;
    }

    public void setNativeAudioRecord(long j) {
        this.nativeAudioRecord = j;
    }

    public boolean setNoiseSuppressorEnabled(boolean z) {
        if (WebRtcAudioEffects.isNoiseSuppressorSupported()) {
            Logging.m497w(TAG, AbstractC10760Rg.A19("SetNoiseSuppressorEnabled(", ")", z));
            return this.effects.toggleNS(z);
        }
        Logging.m494e(TAG, "Noise suppressor is not supported.");
        return false;
    }

    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("setPreferredDevice ");
        Logging.m493d(TAG, AnonymousClass001.A0b(audioDeviceInfo != null ? Integer.valueOf(audioDeviceInfo.getId()) : null, sbA0k));
        this.preferredDevice = audioDeviceInfo;
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord == null || audioRecord.setPreferredDevice(audioDeviceInfo)) {
            return;
        }
        Logging.m494e(TAG, "setPreferredDevice failed");
    }

    public WebRtcAudioRecord(Context context, AudioManager audioManager) {
        this(context, newDefaultScheduler(), audioManager, 7, 2, null, null, null, WebRtcAudioEffects.isAcousticEchoCancelerSupported(), WebRtcAudioEffects.isNoiseSuppressorSupported());
    }
}
