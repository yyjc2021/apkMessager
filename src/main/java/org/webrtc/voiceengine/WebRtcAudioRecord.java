package org.webrtc.voiceengine;

import android.media.AudioRecord;
import java.nio.ByteBuffer;
import org.webrtc.Logging;
import org.webrtc.ThreadUtils;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC50862Ofx;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C21680AWc;
import p000X.EnumC198189Xy;
import p000X.InterfaceC21915AcZ;
import p000X.InterfaceC21916Aca;

/* loaded from: classes5.dex */
public class WebRtcAudioRecord {
    public static final long AUDIO_RECORD_THREAD_JOIN_TIMEOUT_MS = 2000;
    public static final int BITS_PER_SAMPLE = 16;
    public static final int BUFFERS_PER_SECOND = 100;
    public static final int BUFFER_SIZE_FACTOR = 2;
    public static final int CALLBACK_BUFFER_SIZE_MS = 10;
    public static final boolean DEBUG = false;
    public static final String TAG = "WebRtcAudioRecord";
    public static InterfaceC21916Aca audioSamplesReadyCallback;
    public static InterfaceC21915AcZ errorCallback;
    public static volatile boolean microphoneMute;
    public AudioRecord audioRecord;
    public C21680AWc audioThread;
    public ByteBuffer byteBuffer;
    public WebRtcAudioEffects effects;
    public byte[] emptyBytes;
    public final long nativeAudioRecord;
    public static final int DEFAULT_AUDIO_SOURCE = 7;
    public static int audioSource = 7;

    public WebRtcAudioRecord(long j) {
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("ctor", WebRtcAudioUtils.getThreadInfo()));
        this.nativeAudioRecord = j;
        this.effects = new WebRtcAudioEffects();
    }

    public static /* synthetic */ InterfaceC21916Aca access$700() {
        return null;
    }

    public static void assertTrue(boolean z) {
        if (!z) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    private int channelCountToConfiguration(int i) {
        return i == 1 ? 16 : 12;
    }

    private boolean enableBuiltInAEC(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A0T("enableBuiltInAEC(", ')', z));
        WebRtcAudioEffects webRtcAudioEffects = this.effects;
        if (webRtcAudioEffects != null) {
            return webRtcAudioEffects.setAEC(z);
        }
        Logging.m494e(TAG, "Built-in AEC is not supported on this platform");
        return false;
    }

    private boolean enableBuiltInNS(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A0T("enableBuiltInNS(", ')', z));
        WebRtcAudioEffects webRtcAudioEffects = this.effects;
        if (webRtcAudioEffects != null) {
            return webRtcAudioEffects.setNS(z);
        }
        Logging.m494e(TAG, "Built-in NS is not supported on this platform");
        return false;
    }

    private int getAudioSessionId() {
        return this.audioRecord.getAudioSessionId();
    }

    public static int getDefaultAudioSource() {
        return 7;
    }

    private int initRecording(int i, int i2) {
        String strA0V;
        Logging.m493d(TAG, AbstractC10760Rg.A0q("initRecording(sampleRate=", ", channels=", ")", i, i2));
        if (this.audioRecord != null) {
            strA0V = "InitRecording called twice without StopRecording.";
        } else {
            int i3 = i / 100;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i2 * 2 * i3);
            this.byteBuffer = byteBufferAllocateDirect;
            AbstractC165607oQ.A1V("byteBuffer.capacity: ", byteBufferAllocateDirect.capacity(), TAG);
            this.emptyBytes = new byte[this.byteBuffer.capacity()];
            nativeCacheDirectBufferAddress(this.byteBuffer, this.nativeAudioRecord);
            int iChannelCountToConfiguration = channelCountToConfiguration(i2);
            int minBufferSize = AudioRecord.getMinBufferSize(i, iChannelCountToConfiguration, 2);
            if (minBufferSize != -1 && minBufferSize != -2) {
                AbstractC165607oQ.A1V("AudioRecord.getMinBufferSize: ", minBufferSize, TAG);
                int iMax = Math.max(minBufferSize * 2, this.byteBuffer.capacity());
                AbstractC165607oQ.A1V("bufferSizeInBytes: ", iMax, TAG);
                try {
                    AudioRecord audioRecord = new AudioRecord(audioSource, i, iChannelCountToConfiguration, 2, iMax);
                    this.audioRecord = audioRecord;
                    if (audioRecord.getState() != 1) {
                        reportWebRtcAudioRecordInitError("Failed to create a new AudioRecord instance");
                        releaseAudioResources();
                        return -1;
                    }
                    Logging.m493d(TAG, "finished creating AudioRecord instance");
                    WebRtcAudioEffects webRtcAudioEffects = this.effects;
                    if (webRtcAudioEffects != null) {
                        webRtcAudioEffects.enable(this.audioRecord.getAudioSessionId(), true);
                    }
                    Logging.m493d(TAG, "start logging AudioRecord paramaters");
                    logMainParameters();
                    logMainParametersExtended();
                    Logging.m493d(TAG, "finish logging AudioRecord paramaters");
                    return i3;
                } catch (IllegalArgumentException e) {
                    reportWebRtcAudioRecordInitError(AbstractC10760Rg.A1C("AudioRecord ctor error: ", e));
                    releaseAudioResources();
                    return -1;
                }
            }
            strA0V = AbstractC10760Rg.A0V("AudioRecord.getMinBufferSize failed: ", minBufferSize);
        }
        reportWebRtcAudioRecordInitError(strA0V);
        return -1;
    }

    private void logMainParameters() {
        Logging.m493d(TAG, AbstractC10760Rg.A0s("AudioRecord: session ID: ", ", channels: ", ", sample rate: ", this.audioRecord.getAudioSessionId(), this.audioRecord.getChannelCount(), this.audioRecord.getSampleRate()));
    }

    private void logMainParametersExtended() {
        Logging.m493d(TAG, AbstractC10760Rg.A0V("AudioRecord: buffer size in frames: ", this.audioRecord.getBufferSizeInFrames()));
    }

    private native void nativeCacheDirectBufferAddress(ByteBuffer byteBuffer, long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeDataIsRecorded(int i, long j);

    private native void nativeReportWebRtcAudioRecordError(String str, long j);

    private native void nativeReportWebRtcAudioRecordInitError(String str, long j);

    private native void nativeReportWebRtcAudioRecordStartError(String str, String str2, long j);

    private void releaseAudioResources() {
        Logging.m493d(TAG, "releaseAudioResources");
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord != null) {
            audioRecord.release();
            this.audioRecord = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportWebRtcAudioRecordError(String str) {
        Logging.m494e(TAG, AbstractC10760Rg.A0Z("Run-time recording error: ", str));
        WebRtcAudioUtils.logAudioState(TAG);
        nativeReportWebRtcAudioRecordError(AbstractC10760Rg.A0Z("Run-time recording error: ", str), this.nativeAudioRecord);
    }

    private void reportWebRtcAudioRecordInitError(String str) {
        Logging.m494e(TAG, AbstractC10760Rg.A0Z("Init recording error: ", str));
        WebRtcAudioUtils.logAudioState(TAG);
        nativeReportWebRtcAudioRecordInitError(AbstractC10760Rg.A0Z("Init recording error: ", str), this.nativeAudioRecord);
    }

    private void reportWebRtcAudioRecordStartError(EnumC198189Xy enumC198189Xy, String str) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Start recording error: ");
        sbA0k.append(enumC198189Xy);
        Logging.m494e(TAG, C18P.A0n(". ", str, sbA0k));
        WebRtcAudioUtils.logAudioState(TAG);
        nativeReportWebRtcAudioRecordStartError(enumC198189Xy.toString(), AbstractC10760Rg.A0Z("Start recording error: ", str), this.nativeAudioRecord);
    }

    public static synchronized void setAudioSource(int i) {
        Logging.m497w(TAG, AbstractC10760Rg.A0C(audioSource, i, "Audio source is changed from: ", " to "));
        audioSource = i;
    }

    public static void setErrorCallback(InterfaceC21915AcZ interfaceC21915AcZ) {
        Logging.m493d(TAG, AbstractC50862Ofx.A00(172));
        errorCallback = interfaceC21915AcZ;
    }

    public static void setMicrophoneMute(boolean z) {
        Logging.m497w(TAG, AbstractC10760Rg.A19("setMicrophoneMute(", ")", z));
        microphoneMute = z;
    }

    public static void setOnAudioSamplesReady(InterfaceC21916Aca interfaceC21916Aca) {
        audioSamplesReadyCallback = interfaceC21916Aca;
    }

    private boolean startRecording() throws IllegalStateException {
        Logging.m493d(TAG, "startRecording");
        assertTrue(AnonymousClass001.A1S(this.audioRecord));
        assertTrue(AnonymousClass001.A1T(this.audioThread));
        try {
            this.audioRecord.startRecording();
            Logging.m493d(TAG, "startRecording: finished calling audioRecord.startRecording");
            if (this.audioRecord.getRecordingState() != 3) {
                reportWebRtcAudioRecordStartError(EnumC198189Xy.AUDIO_RECORD_START_STATE_MISMATCH, AbstractC10760Rg.A0V("AudioRecord.startRecording failed - incorrect state :", this.audioRecord.getRecordingState()));
                return false;
            }
            Logging.m493d(TAG, "startRecording: finished checking audioRecord.getRecordingState()");
            C21680AWc c21680AWc = new C21680AWc(this);
            this.audioThread = c21680AWc;
            c21680AWc.start();
            Logging.m493d(TAG, "startRecording: finished starting audio playout thread");
            return true;
        } catch (IllegalStateException e) {
            reportWebRtcAudioRecordStartError(EnumC198189Xy.AUDIO_RECORD_START_EXCEPTION, AbstractC10760Rg.A1C("AudioRecord.startRecording failed: ", e));
            return false;
        }
    }

    private boolean stopRecording() {
        Logging.m493d(TAG, "stopRecording");
        C21680AWc c21680AWc = this.audioThread;
        if (c21680AWc != null) {
            Logging.m493d(TAG, "stopThread");
            c21680AWc.A00 = false;
            if (!ThreadUtils.joinUninterruptibly(this.audioThread, 2000L)) {
                Logging.m494e(TAG, "Join of AudioRecordJavaThread timed out");
                WebRtcAudioUtils.logAudioState(TAG);
            }
            this.audioThread = null;
        }
        WebRtcAudioEffects webRtcAudioEffects = this.effects;
        if (webRtcAudioEffects != null) {
            webRtcAudioEffects.release();
        }
        releaseAudioResources();
        return true;
    }
}
