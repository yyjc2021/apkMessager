package com.facebook.cameracore.mediapipeline.services.audio.implementation;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioRenderCallback;
import com.facebook.jni.HybridData;
import com.google.common.base.Platform;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Semaphore;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC50867Og2;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0MD;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C209519xh;
import p000X.C24750yX;
import p000X.C52373PmB;
import p000X.C52678PrW;
import p000X.C54117Qpd;
import p000X.InterfaceC56158Rwx;
import p000X.P4Y;
import p000X.PdX;
import p000X.QH9;
import p000X.QIf;
import p000X.QKA;
import p000X.QRF;
import p000X.QWV;
import p000X.RLT;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes10.dex */
public class AudioPlatformComponentHostImpl extends AudioPlatformComponentHost {
    public String mAssetsDirectory;
    public QH9 mAudioDecoder;
    public AudioInputPreview mAudioInputPreview;
    public C52373PmB mAudioLogger;
    public final AudioManager mAudioManager;
    public volatile QRF mAudioPlayer;
    public volatile AudioServiceController mAudioServiceController;
    public final int mDefaultSampleRate;
    public short[] mInputSamples;
    public MicrophoneSink mMicrophoneSink;
    public final Semaphore mMicrophoneSinkSemaphore;
    public byte[] mOutputBytes;
    public short[] mOutputSamples;
    public AudioRenderCallback mRenderCallback;
    public PdX mStreamType = PdX.A02;
    public boolean mIsCaptureEnabled = true;
    public boolean mIsRecording = false;
    public boolean mIsEffectLoaded = false;
    public boolean mIsServiceCreated = false;

    public AudioPlatformComponentHostImpl(Context context, QKA qka) {
        HybridData hybridDataInitHybrid = initHybrid();
        this.mHybridData = hybridDataInitHybrid;
        AnonymousClass066.A02(hybridDataInitHybrid, "%s > mHybridData is null", AudioPlatformComponentHostImpl.class);
        this.mAudioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        int defaultSampleRate = (int) getDefaultSampleRate();
        this.mDefaultSampleRate = defaultSampleRate;
        this.mMicrophoneSinkSemaphore = new Semaphore(1, true);
        this.mInputSamples = new short[defaultSampleRate];
        this.mOutputSamples = new short[defaultSampleRate];
        this.mOutputBytes = new byte[defaultSampleRate * 2];
    }

    private native double getDefaultSampleRate();

    private native HybridData initHybrid();

    public native void readAudioFileFinished(String str);

    public native void readAudioFileReady(String str, short[] sArr, int i);

    public native void readAudioFileStarted(String str, double d, boolean z);

    /* JADX WARN: Removed duplicated region for block: B:100:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateAudioPreviewState() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (AnonymousClass001.A1S(this.mMicrophoneSink)) {
            QRF qrf = this.mAudioPlayer;
            if (qrf != null) {
                AudioManager audioManager = qrf.A02;
                if (audioManager.isWiredHeadsetOn() || audioManager.isBluetoothA2dpOn()) {
                }
            }
            z = false;
        } else {
            z = true;
        }
        if (this.mIsEffectLoaded && (!this.mIsRecording || z)) {
            z4 = true;
        }
        QRF qrf2 = this.mAudioPlayer;
        if (!z4 || this.mAudioServiceController == null) {
            z2 = false;
        } else {
            z2 = true;
            if (qrf2 == null) {
            }
        }
        if (this.mAudioServiceController != null) {
            this.mAudioServiceController.setPreviewEnabled(z2);
        }
        if (qrf2 != null) {
            try {
                qrf2.A03.setVolume(z2 ? 1.0f : 0.0f);
            } catch (IllegalStateException e) {
                C18960nH.A0Q("AudioPlayer", e, "Failed to set volume for AudioPlayer");
            }
            if (qrf2.A0A != z2) {
                if (!z2) {
                    qrf2.A01();
                    return;
                }
                try {
                    AudioManager audioManager2 = qrf2.A02;
                    if (!audioManager2.isWiredHeadsetOn()) {
                        z3 = audioManager2.isBluetoothA2dpOn();
                    }
                    qrf2.A03(z3, AnonymousClass001.A1S(this.mMicrophoneSink));
                } catch (IllegalStateException e2) {
                    C18960nH.A05(AudioPlatformComponentHostImpl.class, "Exception", e2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateAudioState() {
        boolean z;
        updateAudioPreviewState();
        if (this.mAudioServiceController != null) {
            if (this.mIsEffectLoaded && this.mIsRecording) {
                z = true;
                if (!this.mIsCaptureEnabled) {
                }
            } else {
                z = false;
            }
            this.mAudioServiceController.setCaptureEnabled(z);
        }
    }

    public AudioServiceController createAudioServiceController() {
        if (this.mAudioServiceController == null) {
            this.mAudioServiceController = new AudioServiceController();
        }
        return this.mAudioServiceController;
    }

    public MicrophoneSink createMicrophoneSink() {
        MicrophoneSink microphoneSink = this.mMicrophoneSink;
        if (microphoneSink != null) {
            return microphoneSink;
        }
        MicrophoneSink microphoneSink2 = new MicrophoneSink();
        this.mMicrophoneSink = microphoneSink2;
        return microphoneSink2;
    }

    public String findAssetPath(String str) {
        AnonymousClass066.A08(!Platform.stringIsNullOrEmpty(str), "%s > findAssetPath() > assetName is null or empty", AudioPlatformComponentHostImpl.class);
        String str2 = this.mAssetsDirectory;
        AnonymousClass066.A02(str2, "%s > findAssetPath() > mAssetsDirectory is null", AudioPlatformComponentHostImpl.class);
        String strA0Z = AbstractC10760Rg.A0Z(str2, str);
        try {
            P4Y p4y = new P4Y(this, AnonymousClass001.A0G(str2).getCanonicalPath());
            try {
                C0MD c0md = new C0MD();
                C24750yX.A0G(strA0Z, 0);
                c0md.A0F(p4y, strA0Z, true);
                c0md.A0A();
                return strA0Z;
            } catch (SecurityException e) {
                C18960nH.A0B(AudioPlatformComponentHostImpl.class, e.getMessage() != null ? e.getMessage() : AbstractC10760Rg.A0Z("Asset path does not exist or is invalid: ", strA0Z), e.getCause(), e);
                return null;
            }
        } catch (IOException unused) {
            C18960nH.A0B(AudioPlatformComponentHostImpl.class, "Assets directory path does not exist or is invalid: %s", this.mAssetsDirectory);
            return null;
        }
    }

    public void onEffectLoaded(String str, boolean z) {
        AnonymousClass066.A08(this.mIsServiceCreated, "%s > onEffectLoaded() > service is not created yet", AudioPlatformComponentHostImpl.class);
        AnonymousClass066.A08(!this.mIsEffectLoaded, "%s > onEffectLoaded() > effect is already loaded", AudioPlatformComponentHostImpl.class);
        this.mAudioDecoder = new QH9();
        AnonymousClass066.A08(!Platform.stringIsNullOrEmpty(str), "%s > isDirectoryPathExistsAndValid() > path is null or empty", AudioPlatformComponentHostImpl.class);
        if (AnonymousClass001.A0G(str).isDirectory()) {
            String str2 = File.separator;
            if (!str.endsWith(str2)) {
                str = AbstractC10760Rg.A0Z(str, str2);
            }
            this.mAssetsDirectory = str;
        } else {
            C18960nH.A0B(AudioPlatformComponentHostImpl.class, "Could not set asset directory, path does not exist or valid: %s", str);
        }
        if (z) {
            AudioServiceController audioServiceController = this.mAudioServiceController;
            int defaultSampleRate = (int) getDefaultSampleRate();
            AudioInputPreview audioInputPreview = new AudioInputPreview();
            audioInputPreview.A01 = audioServiceController;
            audioInputPreview.A00 = defaultSampleRate;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.mAudioInputPreview = audioInputPreview;
            QRF qrf = this.mAudioPlayer;
            this.mAudioPlayer = null;
            if (qrf != null) {
                qrf.A02();
                qrf.A03.release();
            }
            AnonymousClass066.A02(this.mAudioInputPreview, "%s > createPreviewPlayer() > mAudioInputPreview is null", AudioPlatformComponentHostImpl.class);
            AudioManager audioManager = this.mAudioManager;
            PdX pdX = this.mStreamType;
            C52373PmB c52373PmB = this.mAudioLogger;
            QRF qrf2 = new QRF();
            qrf2.A01 = new C54117Qpd(qrf2);
            AnonymousClass066.A00(audioManager);
            qrf2.A02 = audioManager;
            qrf2.A08 = c52373PmB;
            int minBufferSize = AudioTrack.getMinBufferSize(44100, 4, 2);
            if (minBufferSize <= 0) {
                minBufferSize = 4096;
            }
            qrf2.A00 = minBufferSize;
            qrf2.A06 = pdX;
            qrf2.A04 = new QKA();
            QRF.A00(qrf2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AudioInputPreview audioInputPreview2 = this.mAudioInputPreview;
            int i = this.mDefaultSampleRate;
            AnonymousClass066.A00(audioInputPreview2);
            qrf2.A05 = audioInputPreview2;
            try {
                qrf2.A03.setPlaybackRate(i);
            } catch (IllegalStateException e) {
                C18960nH.A0Q("AudioPlayer", e, "Failed to set playback rate for AudioPlayer in load()");
            }
            this.mAudioPlayer = qrf2;
        }
        this.mIsEffectLoaded = true;
        updateAudioState();
    }

    public void onEffectReleased() {
        if (this.mIsEffectLoaded) {
            this.mIsEffectLoaded = false;
            this.mAssetsDirectory = null;
            updateAudioState();
            QRF qrf = this.mAudioPlayer;
            this.mAudioPlayer = null;
            if (qrf != null) {
                qrf.A02();
                qrf.A03.release();
            }
            QH9 qh9 = this.mAudioDecoder;
            if (qh9 != null) {
                synchronized (qh9) {
                    qh9.A01.shutdown();
                }
                this.mAudioDecoder = null;
            }
            AudioInputPreview audioInputPreview = this.mAudioInputPreview;
            if (audioInputPreview != null) {
                audioInputPreview.close();
                this.mAudioInputPreview = null;
            }
            this.mMicrophoneSinkSemaphore.acquireUninterruptibly();
            MicrophoneSink microphoneSink = this.mMicrophoneSink;
            if (microphoneSink != null) {
                microphoneSink.mHybridData.resetNative();
                this.mMicrophoneSink = null;
            }
            this.mMicrophoneSinkSemaphore.release();
        }
    }

    @Override // com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost
    public boolean onInputDataAvailable(byte[] bArr, int i, int i2, int i3, int i4) {
        int captureSamples;
        if (this.mIsRecording) {
            if (this.mAudioServiceController == null) {
                C18960nH.A03(AudioPlatformComponentHostImpl.class, "Service is already destroyed but buffers are still being pumped through");
            } else {
                if (i4 < 0) {
                    C18960nH.A0B(AudioPlatformComponentHostImpl.class, "Negative buffer size for input data: %d", AnonymousClass001.A1Z(i4));
                    return false;
                }
                if (i4 % 2 > 0) {
                    C18960nH.A0B(AudioPlatformComponentHostImpl.class, "Odd buffer size for input data: %d", AnonymousClass001.A1Z(i4));
                }
                int i5 = (i4 / 2) / i3;
                if (this.mMicrophoneSink != null) {
                    short[] sArr = this.mInputSamples;
                    if (sArr.length < i5 * i3) {
                        sArr = new short[i5 * 2];
                        this.mInputSamples = sArr;
                    }
                    int i6 = i5 * 2 * i3;
                    AnonymousClass066.A04(AnonymousClass001.A1O(i6 % 2));
                    int i7 = i6 / 2;
                    AnonymousClass066.A04(sArr.length >= i7);
                    ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder()).asShortBuffer().get(sArr, 0, i7);
                    if (i3 == 2) {
                        short[] sArr2 = this.mInputSamples;
                        for (int i8 = 0; i8 < i7; i8++) {
                            sArr2[i8] = sArr2[i8 * 2];
                        }
                        while (i7 < i6) {
                            sArr2[i7] = 0;
                            i7++;
                        }
                    }
                    if (this.mMicrophoneSinkSemaphore.tryAcquire()) {
                        MicrophoneSink microphoneSink = this.mMicrophoneSink;
                        if (microphoneSink != null) {
                            microphoneSink.write(this.mInputSamples, i5, i);
                        }
                        this.mMicrophoneSinkSemaphore.release();
                    }
                }
                AnonymousClass066.A02(this.mRenderCallback, "%s > renderSamples() > mRenderCallback is null", AudioPlatformComponentHostImpl.class);
                if (this.mOutputSamples.length < i5 * i3) {
                    this.mOutputSamples = new short[i5 * 2 * i3];
                }
                if (this.mAudioServiceController != null && (captureSamples = this.mAudioServiceController.readCaptureSamples(this.mOutputSamples, i5, i)) != 0) {
                    int i9 = captureSamples * 2;
                    int i10 = i9 * i3;
                    byte[] bArr2 = this.mOutputBytes;
                    if (bArr2.length < i10) {
                        bArr2 = new byte[i10 * 2];
                        this.mOutputBytes = bArr2;
                    }
                    if (i3 == 2) {
                        short[] sArr3 = this.mOutputSamples;
                        while (true) {
                            i9--;
                            if (i9 < 0) {
                                break;
                            }
                            sArr3[i9] = sArr3[i9 / 2];
                        }
                    }
                    short[] sArr4 = this.mOutputSamples;
                    int i11 = captureSamples * i3;
                    AnonymousClass066.A04(C18O.A1U(bArr2.length, i11 * 2));
                    ByteBuffer.wrap(bArr2).order(ByteOrder.nativeOrder()).asShortBuffer().put(sArr4, 0, i11);
                    this.mRenderCallback.onSamplesReady(this.mOutputBytes, i, i2, i3, i10);
                    return true;
                }
            }
        }
        return false;
    }

    public void onServiceCreated() {
        AnonymousClass066.A08(!this.mIsServiceCreated, "%s > onServiceCreated() > service is already created", AudioPlatformComponentHostImpl.class);
        AnonymousClass066.A02(this.mAudioServiceController, "%s > onServiceCreated() > mAudioServiceController is null", AudioPlatformComponentHostImpl.class);
        this.mIsServiceCreated = true;
    }

    public void onServiceDestroyed() {
        if (this.mIsServiceCreated) {
            AnonymousClass066.A08(!this.mIsEffectLoaded, "%s > onServiceDestroyed() > effect is not released yet", AudioPlatformComponentHostImpl.class);
            if (this.mAudioServiceController != null) {
                this.mAudioServiceController.mHybridData.resetNative();
            }
            this.mAudioServiceController = null;
            this.mIsServiceCreated = false;
        }
    }

    public void readAudioFile(String str, String str2, String str3) {
        AnonymousClass066.A02(this.mAudioDecoder, "%s > readAudioFile() > mAudioDecoder is null", AudioPlatformComponentHostImpl.class);
        if ((str2 == null || str2.isEmpty()) && (str2 = findAssetPath(str)) == null) {
            C18960nH.A0B(AudioPlatformComponentHostImpl.class, "Failed to read audio file: %s", str);
            return;
        }
        QH9 qh9 = this.mAudioDecoder;
        QIf qIf = new QIf(this, str3);
        synchronized (qh9) {
            ExecutorService executorService = qh9.A01;
            if (executorService.isShutdown()) {
                C18960nH.A0B(AudioPlatformComponentHostImpl.class, "Fail to decode audio file: %s", AbstractC10760Rg.A0k("Cannot decode file ", str2, ": executor shut down"));
            } else {
                QWV qwv = qh9.A00;
                C52678PrW c52678PrW = new C52678PrW();
                c52678PrW.A03 = new MediaExtractor();
                c52678PrW.A01 = new MediaCodec.BufferInfo();
                c52678PrW.A05 = str2;
                c52678PrW.A04 = qIf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (qwv) {
                    qwv.A01.add(c52678PrW);
                }
                executorService.execute(new RLT(qh9));
            }
        }
    }

    public int readExternalAudioStream(String str, short[] sArr, int i) {
        AnonymousClass066.A08(!Platform.stringIsNullOrEmpty(str), "%s > readExternalAudioStream() > identifier is null or empty", AudioPlatformComponentHostImpl.class);
        return 0;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost
    @Deprecated
    public void setMuted(boolean z) {
        updateAudioPreviewState();
    }

    @Override // com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost
    public void startRecording(boolean z) {
        C209519xh c209519xh;
        C52373PmB c52373PmB;
        this.mIsRecording = true;
        QRF qrf = this.mAudioPlayer;
        if (qrf != null && (c209519xh = qrf.A07) != null) {
            float fA00 = c209519xh.A00();
            float f = c209519xh.A0N / 1000000.0f;
            long j = c209519xh.A0M;
            long j2 = c209519xh.A0E;
            HashMap map = new HashMap(6);
            if (j2 > 30 && (c52373PmB = qrf.A08) != null) {
                map.put("render_audio_avg_processing_time_ms", String.valueOf(fA00));
                long j3 = c209519xh.A05;
                if (j3 > -1) {
                    map.put("render_audio_num_deadline_missed", String.valueOf(j3));
                }
                map.put("render_audio_was_recording", String.valueOf(c209519xh.A0L));
                AbstractC50867Og2.A0x(c209519xh, map, f);
                map.put("render_audio_samples_per_frame", String.valueOf(j));
                long jA06 = AbstractC165607oQ.A06(qrf);
                InterfaceC56158Rwx interfaceC56158Rwx = c52373PmB.A00;
                if (interfaceC56158Rwx != null) {
                    interfaceC56158Rwx.BfD("audio_pipeline_recording_started", "AudioPlayer", map, jA06);
                }
            }
            c209519xh.A01();
            c209519xh.A0L = true;
        }
        updateAudioState();
    }

    @Override // com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost
    public void stopRecording() {
        this.mIsRecording = false;
        updateAudioState();
    }
}
