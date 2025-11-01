package com.facebook.cameracore.audiograph;

import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import com.facebook.jni.HybridData;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.A16;
import p000X.A54;
import p000X.A5R;
import p000X.A5g;
import p000X.AbstractC165597oP;
import p000X.AbstractC165607oQ;
import p000X.AbstractC36435HSq;
import p000X.AbstractC52362Pm0;
import p000X.AbstractC52931Pvt;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C174818Dz;
import p000X.C18N;
import p000X.C209519xh;
import p000X.C51654Ox6;
import p000X.C51782P2n;
import p000X.C53577QOz;
import p000X.C53937QjI;
import p000X.C54338R1l;
import p000X.C54346R1t;
import p000X.C8CZ;
import p000X.C8E3;
import p000X.C8E9;
import p000X.C9Y0;
import p000X.InterfaceC21926Ack;
import p000X.InterfaceC22331Ajs;
import p000X.InterfaceC55528Rjt;
import p000X.InterfaceC55800Rpu;
import p000X.InterfaceC56158Rwx;
import p000X.Ox5;
import p000X.QE8;
import p000X.QEB;
import p000X.QMK;
import p000X.QPF;
import p000X.R5W;
import p000X.R5X;
import p000X.RunnableC54841RPs;
import p000X.RunnableC54847RPy;

/* loaded from: classes10.dex */
public class AudioPipelineImpl {
    public static boolean sIsNativeLibLoaded;
    public final C53577QOz mAudioDebugCallback;
    public final QE8 mAudioMixingCallback;
    public QPF mAudioOutputCallback;
    public final Handler mAudioPipelineHandler;
    public volatile Handler mAudioPlayerThread;
    public A5g mAudioRecorder;
    public C54346R1t mAudioRecorderCallback;
    public volatile Handler mAudioRecorderThread;
    public C209519xh mAudioRenderPerfStats;
    public volatile AudioTrack mAudioTrack;
    public final int mBufferSizeInSamples;
    public HybridData mHybridData;
    public boolean mIsManuallyProcessingGraph;
    public final InterfaceC22331Ajs mMobileConfigComponent;
    public int mPlatformNumChannels;
    public final QMK mPlatformOutputErrorCallback;
    public int mPlatformSampleType;
    public volatile InterfaceC55800Rpu mStartInputCallback;
    public volatile Handler mStartInputHandler;
    public volatile InterfaceC55800Rpu mStopInputCallback;
    public volatile Handler mStopInputHandler;
    public final C8E3 mThreadPool;
    public final boolean mXplatControlsStartInput;
    public static final boolean IS_UNIT_TEST = "robolectric".equals(Build.FINGERPRINT);
    public static final R5W sEmptyStateCallback = new R5W();
    public static final InterfaceC21926Ack sEmptyAudioPerfStatsProvider = new C54338R1l();
    public final Object mAudioTrackLock = AnonymousClass001.A0S();
    public long mLastAudioRecordTimestampNs = 0;
    public final AtomicBoolean mDestructed = AbstractC93744aC.A10();
    public final AtomicBoolean mStopped = AbstractC36435HSq.A1K(true);
    public final int mGraphSampleRate = 44100;

    public AudioPipelineImpl(int i, int i2, InterfaceC22331Ajs interfaceC22331Ajs, int i3, QE8 qe8, C53577QOz c53577QOz, QMK qmk, InterfaceC55528Rjt interfaceC55528Rjt, Handler handler, C8E3 c8e3) {
        this.mBufferSizeInSamples = i;
        this.mThreadPool = c8e3;
        this.mAudioPipelineHandler = handler;
        this.mAudioMixingCallback = qe8;
        this.mAudioDebugCallback = c53577QOz;
        this.mMobileConfigComponent = interfaceC22331Ajs;
        this.mPlatformOutputErrorCallback = qmk;
        this.mXplatControlsStartInput = interfaceC22331Ajs.BXU(69);
        if (IS_UNIT_TEST) {
            return;
        }
        if (interfaceC22331Ajs instanceof C8CZ) {
            AbstractC93764aE.A0i();
        }
        this.mHybridData = initHybrid(i, 44100.0f, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, true);
    }

    private void createAudioTrack(int i) {
        if (this.mAudioTrack != null) {
            this.mAudioTrack.release();
        }
        int i2 = this.mGraphSampleRate;
        if (this.mPlatformNumChannels != 1) {
            throw AnonymousClass001.A0T("Out channel count not supported");
        }
        this.mAudioTrack = new AudioTrack(3, i2, 4, this.mPlatformSampleType, i, 1);
        if (this.mMobileConfigComponent instanceof C8CZ) {
            AbstractC93764aE.A0i();
        }
        this.mMobileConfigComponent.BXU(62);
    }

    private native int createFbaProcessingGraphInternal(int i, int i2, boolean z);

    private native int createManualProcessingGraphInternal(int i, int i2);

    private native HybridData initHybrid(int i, float f, int i2, boolean z);

    public static void reportException(int i, String str, InterfaceC55800Rpu interfaceC55800Rpu) {
        C51782P2n c51782P2n = new C51782P2n(str);
        c51782P2n.A04("fba_error_code", AbstractC52931Pvt.A00(i));
        interfaceC55800Rpu.C3H(c51782P2n);
    }

    private native int startInputInternal();

    public native int stopInputInternal();

    public int createFbaProcessingGraph(int i, int i2, QPF qpf) {
        this.mPlatformSampleType = 2;
        this.mPlatformNumChannels = 1;
        this.mIsManuallyProcessingGraph = false;
        this.mAudioOutputCallback = qpf;
        if (IS_UNIT_TEST) {
            return 0;
        }
        return createFbaProcessingGraphInternal(3, 1, this.mMobileConfigComponent.BXW(65));
    }

    public int createManualProcessingGraph(int i, int i2, QPF qpf) {
        this.mPlatformSampleType = 2;
        this.mPlatformNumChannels = 1;
        this.mIsManuallyProcessingGraph = true;
        this.mAudioOutputCallback = qpf;
        if (IS_UNIT_TEST) {
            return 0;
        }
        return createManualProcessingGraphInternal(3, 1);
    }

    public native AudioGraphClientProvider getAudioGraphClientProvider();

    public native String getDebugInfo();

    public native String getFBAProfileInfo(int i);

    public void handleAudioCallback(byte[] bArr, long j, long j2) {
        QPF qpf = this.mAudioOutputCallback;
        if (qpf != null) {
            qpf.A01(bArr, this.mGraphSampleRate, this.mPlatformSampleType, this.mPlatformNumChannels, j, j2, this.mLastAudioRecordTimestampNs);
        }
    }

    public void handleDebugEvent(String str) {
        C53937QjI c53937QjI = this.mAudioDebugCallback.A00;
        HashMap mapA00 = A16.A00(c53937QjI.A08, c53937QjI.A0G, null);
        mapA00.put(AbstractC165597oP.A00(277), str);
        c53937QjI.A0J.BfD("audio_pipeline_method_exceeded_time", "AudioPipelineController", mapA00, AbstractC165607oQ.A06(c53937QjI));
    }

    public native boolean isSubgraphInserted();

    public native void onReceivedAudioMixingMode(int i);

    public void onSubgraphInserted() {
        C174818Dz c174818Dz = this.mAudioDebugCallback.A00.A0I;
        if (c174818Dz != null) {
            InterfaceC56158Rwx interfaceC56158Rwx = c174818Dz.A00;
            List listAly = interfaceC56158Rwx.Adl().Aly();
            interfaceC56158Rwx.B3I().updateAnnotation(!listAly.isEmpty() ? (String) C18N.A0p(listAly) : "", "subgraph_inserted", String.valueOf(listAly.size()));
        }
    }

    public native int pause();

    /* JADX WARN: Removed duplicated region for block: B:98:0x009a A[Catch: all -> 0x009f, TRY_LEAVE, TryCatch #0 {, blocks: (B:73:0x0001, B:75:0x0008, B:76:0x0011, B:77:0x0016, B:79:0x001c, B:80:0x0026, B:82:0x0030, B:83:0x003a, B:85:0x0046, B:86:0x0050, B:88:0x0054, B:90:0x0058, B:92:0x0080, B:93:0x0083, B:94:0x0088, B:96:0x0090, B:97:0x0096, B:98:0x009a), top: B:104:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void prepareRecorder(A54 a54, InterfaceC21926Ack interfaceC21926Ack, Handler handler, InterfaceC55800Rpu interfaceC55800Rpu, Handler handler2) {
        C51782P2n c51782P2n;
        if (a54.A05 != this.mGraphSampleRate) {
            c51782P2n = new C51782P2n(22002, "Requested sample rate does not match graph");
        } else {
            int i = a54.A02;
            int i2 = this.mPlatformSampleType;
            if (i != i2) {
                c51782P2n = new C51782P2n(22002, "Requested PCM encoding does not match graph callback");
            } else {
                int iBitCount = Integer.bitCount(a54.A01);
                int i3 = this.mPlatformNumChannels;
                if (iBitCount != i3) {
                    c51782P2n = new C51782P2n(22002, "Requested number of channels does not match graph callback");
                } else if (a54.A04 != this.mBufferSizeInSamples * i3 * A5R.A00(i2)) {
                    c51782P2n = new C51782P2n(22002, "Requested samples per frame does not match graph");
                } else if (this.mIsManuallyProcessingGraph) {
                    if (this.mAudioRecorder == null) {
                        C54346R1t c54346R1t = new C54346R1t(this);
                        this.mAudioRecorderCallback = c54346R1t;
                        this.mAudioRecorder = new A5g(handler, interfaceC21926Ack, a54, c54346R1t, this.mMobileConfigComponent.Agb(1004), this.mMobileConfigComponent.BXW(65));
                        if (this.mMobileConfigComponent instanceof C8CZ) {
                            AbstractC93764aE.A0i();
                        }
                        this.mMobileConfigComponent.BXU(62);
                    } else {
                        a54.toString();
                    }
                    if (this.mAudioRecorder.A0F == C0RG.A00) {
                        this.mAudioRecorder.A04(interfaceC55800Rpu, handler2);
                    }
                } else {
                    interfaceC55800Rpu.onSuccess();
                }
            }
        }
        interfaceC55800Rpu.C3H(c51782P2n);
    }

    public native int processAndPullSpeaker(byte[] bArr, int i);

    public native int processAndPullSpeakerWithByteBuffer(ByteBuffer byteBuffer, int i);

    public native int processByteBuffer(ByteBuffer byteBuffer, int i);

    public native int processData(byte[] bArr, int i);

    public native int pullCaptureSinkQueue(ByteBuffer byteBuffer, int i);

    public native int resume();

    public boolean setAudioMixing(int i) {
        QE8 qe8 = this.mAudioMixingCallback;
        qe8.A00.A09.postDelayed(new RunnableC54841RPs(qe8, i), 500L);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:168:0x0076, code lost:
    
        if (r0 != 12) goto L193;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void startInput(InterfaceC55800Rpu interfaceC55800Rpu, Handler handler) {
        int iStartInputInternal;
        C209519xh c209519xh;
        C209519xh c209519xh2 = this.mAudioRenderPerfStats;
        if (c209519xh2 != null) {
            c209519xh2.A0I = getFBAProfileInfo(5);
            C209519xh c209519xh3 = this.mAudioRenderPerfStats;
            C53577QOz c53577QOz = this.mAudioDebugCallback;
            if (c53577QOz != null) {
                c53577QOz.A01(c209519xh3, true);
            }
            C209519xh c209519xh4 = this.mAudioRenderPerfStats;
            c209519xh4.A01();
            c209519xh4.A0L = true;
        }
        if (!this.mXplatControlsStartInput) {
            if (this.mIsManuallyProcessingGraph) {
                if (this.mAudioRecorder == null || this.mAudioRecorderCallback == null) {
                    interfaceC55800Rpu.C3H(new C51782P2n("AudioRecorder not created. Cannot start input."));
                    return;
                }
                QPF qpf = this.mAudioOutputCallback;
                if (qpf != null) {
                    boolean zIsSubgraphInserted = IS_UNIT_TEST ? false : isSubgraphInserted();
                    QEB qeb = qpf.A00;
                    if (qeb != null && (c209519xh = qeb.A00.A0H) != null) {
                        c209519xh.A0K = zIsSubgraphInserted;
                    }
                }
                this.mAudioRecorderCallback.A00();
                this.mStopped.set(false);
                if (IS_UNIT_TEST || (iStartInputInternal = startInputInternal()) == 0 || iStartInputInternal == 12) {
                    this.mAudioRecorder.A05(interfaceC55800Rpu, handler);
                    return;
                }
            } else if (!IS_UNIT_TEST) {
                iStartInputInternal = startInputInternal();
                if (iStartInputInternal != 0) {
                }
            }
            reportException(iStartInputInternal, "startInputInternal failed", interfaceC55800Rpu);
            return;
        }
        this.mStartInputCallback = interfaceC55800Rpu;
        this.mStartInputHandler = handler;
        if (this.mMobileConfigComponent instanceof C8CZ) {
            AbstractC93764aE.A0i();
        }
        this.mMobileConfigComponent.BXU(62);
        if (this.mMobileConfigComponent instanceof C8CZ) {
            AbstractC93764aE.A0i();
        }
        int iStartInputInternal2 = IS_UNIT_TEST ? 0 : startInputInternal();
        if (!this.mIsManuallyProcessingGraph) {
            this.mStartInputCallback = null;
            this.mStartInputHandler = null;
            if (iStartInputInternal2 != 0) {
            }
        } else {
            if (iStartInputInternal2 == 0) {
                return;
            }
            this.mStartInputCallback = null;
            this.mStartInputHandler = null;
        }
        if (iStartInputInternal2 != 12) {
            reportException(iStartInputInternal2, "startInputInternal failed", interfaceC55800Rpu);
            return;
        }
        interfaceC55800Rpu.onSuccess();
    }

    public int startPlatformInput() {
        C209519xh c209519xh;
        if (!this.mXplatControlsStartInput) {
            return 0;
        }
        InterfaceC55800Rpu interfaceC55800Rpu = this.mStartInputCallback;
        Handler handler = this.mStartInputHandler;
        this.mStartInputCallback = null;
        this.mStartInputHandler = null;
        if (interfaceC55800Rpu == null || handler == null) {
            C9Y0 c9y0 = A54.A09;
            int i = this.mGraphSampleRate;
            int i2 = this.mPlatformSampleType;
            int i3 = this.mPlatformNumChannels;
            if (i3 != 1) {
                throw AnonymousClass001.A0T(AbstractC165597oP.A00(301));
            }
            A54 a54 = new A54(c9y0, 500, 16, i2, 3, this.mBufferSizeInSamples * i3 * A5R.A00(i2), i, false, false);
            Handler handlerA00 = C8E9.A00(null, C8E9.A02, "audio_recorder", -19);
            prepareRecorder(a54, sEmptyAudioPerfStatsProvider, handlerA00, sEmptyStateCallback, this.mAudioPipelineHandler);
            this.mAudioRecorderThread = handlerA00;
        }
        if (this.mAudioRecorder == null || this.mAudioRecorderCallback == null) {
            if (interfaceC55800Rpu == null) {
                return 34;
            }
            interfaceC55800Rpu.C3H(new C51782P2n("AudioRecorder not created. Cannot start input."));
            return 0;
        }
        QPF qpf = this.mAudioOutputCallback;
        if (qpf != null) {
            boolean zIsSubgraphInserted = IS_UNIT_TEST ? false : isSubgraphInserted();
            QEB qeb = qpf.A00;
            if (qeb != null && (c209519xh = qeb.A00.A0H) != null) {
                c209519xh.A0K = zIsSubgraphInserted;
            }
        }
        this.mAudioRecorderCallback.A00();
        this.mStopped.set(false);
        A5g a5g = this.mAudioRecorder;
        R5X r5x = new R5X(this, interfaceC55800Rpu, 1);
        if (handler == null) {
            handler = this.mAudioPipelineHandler;
        }
        a5g.A05(r5x, handler);
        return 0;
    }

    public int startPlatformOutput() {
        int iA00 = this.mBufferSizeInSamples * this.mPlatformNumChannels * A5R.A00(this.mPlatformSampleType);
        if (this.mMobileConfigComponent instanceof C8CZ) {
            AbstractC93764aE.A0i();
        }
        AbstractC52362Pm0 c51654Ox6 = this.mMobileConfigComponent.BXW(65) ? new C51654Ox6(this, iA00) : new Ox5(this, iA00);
        this.mAudioPlayerThread = C8E9.A00(null, C8E9.A02, "audio_player_thread", -19);
        int i = c51654Ox6.A00;
        C209519xh c209519xh = new C209519xh(((((i / A5R.A00(this.mPlatformSampleType)) / this.mPlatformNumChannels) * 1000000) / this.mGraphSampleRate) * 1000, this.mBufferSizeInSamples);
        this.mAudioRenderPerfStats = c209519xh;
        c209519xh.A0K = true;
        synchronized (this.mAudioTrackLock) {
            createAudioTrack(i);
            try {
                this.mAudioTrack.play();
            } catch (IllegalStateException unused) {
                createAudioTrack(i);
                try {
                    try {
                        this.mAudioTrack.play();
                    } catch (Throwable th) {
                        this.mAudioTrack = null;
                        throw th;
                    }
                } catch (IllegalStateException unused2) {
                    if (this.mAudioTrack != null) {
                        this.mAudioTrack.release();
                    }
                    this.mAudioTrack = null;
                    this.mPlatformOutputErrorCallback.A00(new C51782P2n("Error with AudioTrack constructor or play()"));
                    return 34;
                }
            }
        }
        this.mAudioPlayerThread.post(new RunnableC54847RPy(c51654Ox6, this));
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x001c, code lost:
    
        if (r4 == 13) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void stopInput(InterfaceC55800Rpu interfaceC55800Rpu, Handler handler) {
        int iStopInputInternal;
        String str;
        if (!this.mXplatControlsStartInput) {
            if (!this.mIsManuallyProcessingGraph) {
                if (!IS_UNIT_TEST && (iStopInputInternal = stopInputInternal()) != 0 && iStopInputInternal != 13) {
                    str = "stopInputInternal failed";
                    reportException(iStopInputInternal, str, interfaceC55800Rpu);
                    return;
                }
                interfaceC55800Rpu.onSuccess();
                return;
            }
            if (this.mAudioRecorder == null) {
                interfaceC55800Rpu.C3H(new C51782P2n("AudioRecorder not created. Cannot stop input."));
                return;
            }
            this.mStopped.set(true);
            this.mAudioRecorder.A06(new R5X(this, interfaceC55800Rpu, 0), handler);
            C54346R1t c54346R1t = this.mAudioRecorderCallback;
            if (c54346R1t != null) {
                this.mAudioDebugCallback.A00(c54346R1t.A00, c54346R1t.A01);
                this.mAudioRecorderCallback.A00();
                return;
            }
            return;
        }
        this.mStopInputCallback = interfaceC55800Rpu;
        this.mStopInputHandler = handler;
        iStopInputInternal = IS_UNIT_TEST ? 0 : stopInputInternal();
        str = "stopInputInternal failed";
        if (!this.mIsManuallyProcessingGraph) {
            this.mStopInputCallback = null;
            this.mStopInputHandler = null;
            if (iStopInputInternal != 0) {
            }
            interfaceC55800Rpu.onSuccess();
            return;
        }
        if (iStopInputInternal == 0) {
            return;
        }
        this.mStopInputCallback = null;
        this.mStopInputHandler = null;
    }

    public int stopPlatformInput() {
        if (this.mXplatControlsStartInput) {
            InterfaceC55800Rpu interfaceC55800Rpu = this.mStopInputCallback;
            Handler handler = this.mStopInputHandler;
            this.mStopInputCallback = null;
            this.mStopInputHandler = null;
            if (this.mAudioRecorder != null) {
                this.mStopped.set(true);
                A5g a5g = this.mAudioRecorder;
                R5X r5x = new R5X(this, interfaceC55800Rpu, 2);
                if (handler == null) {
                    handler = this.mAudioPipelineHandler;
                }
                a5g.A06(r5x, handler);
                C54346R1t c54346R1t = this.mAudioRecorderCallback;
                if (c54346R1t != null) {
                    this.mAudioDebugCallback.A00(c54346R1t.A00, c54346R1t.A01);
                    this.mAudioRecorderCallback.A00();
                    return 0;
                }
            } else if (interfaceC55800Rpu != null) {
                interfaceC55800Rpu.C3H(new C51782P2n("AudioRecorder not created. Cannot stop input."));
            }
        }
        return 0;
    }

    public int stopPlatformOutput() {
        if (this.mAudioPlayerThread != null) {
            C8E9.A01(this.mAudioPlayerThread, true, true);
            this.mAudioPlayerThread = null;
        }
        synchronized (this.mAudioTrackLock) {
            if (this.mAudioTrack != null) {
                C209519xh c209519xh = this.mAudioRenderPerfStats;
                if (c209519xh != null) {
                    c209519xh.A05 = this.mAudioTrack.getUnderrunCount();
                }
                this.mAudioTrack.release();
                this.mAudioTrack = null;
            }
            C209519xh c209519xh2 = this.mAudioRenderPerfStats;
            if (c209519xh2 != null) {
                c209519xh2.A0I = IS_UNIT_TEST ? "test" : getFBAProfileInfo(5);
                C209519xh c209519xh3 = this.mAudioRenderPerfStats;
                C53577QOz c53577QOz = this.mAudioDebugCallback;
                if (c53577QOz != null) {
                    c53577QOz.A01(c209519xh3, false);
                }
                this.mAudioRenderPerfStats = null;
            }
        }
        return 0;
    }

    public native void updateOutputRouteState(int i);
}
