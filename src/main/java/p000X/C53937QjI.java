package p000X;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Handler;
import android.os.SystemClock;
import android.util.SparseIntArray;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesImplApi26;
import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.cameracore.audiograph.AudioPipelineImpl;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.HashMap;
import java.util.WeakHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.QjI */
/* loaded from: classes10.dex */
public final class C53937QjI {
    public C125335vC A00;
    public QE8 A01;
    public C53577QOz A02;
    public AudioPipelineImpl A03;
    public C52783PtJ A04;
    public Object A05;
    public boolean A06;
    public final Context A07;
    public final AudioManager A08;
    public final Handler A09;
    public final Handler A0A;
    public final AudioAttributesCompat A0B;
    public final InterfaceC55621Rlj A0C;
    public final QE9 A0D;
    public final QPF A0E;
    public final C54119Qpg A0F;
    public final A16 A0G;
    public final C82513sD A0H;
    public final C174818Dz A0I;
    public final InterfaceC56158Rwx A0J;
    public final InterfaceC22331Ajs A0K;
    public final C8E3 A0L;
    public final boolean A0M;
    public volatile AudioGraphClientProvider A0N;

    public C53937QjI(Context context, C174818Dz c174818Dz, InterfaceC56158Rwx interfaceC56158Rwx, InterfaceC22331Ajs interfaceC22331Ajs, C8E3 c8e3, boolean z) {
        QE9 qe9 = new QE9(c8e3);
        Handler handlerA00 = C8E9.A00(null, C8E9.A02, "audiopipeline_thread", -10);
        A16 a16 = new A16();
        QPF qpf = new QPF();
        this.A0E = qpf;
        this.A0F = new C54119Qpg();
        this.A0C = new C54337R1k(this);
        Context applicationContext = context.getApplicationContext();
        this.A07 = applicationContext;
        this.A0K = interfaceC22331Ajs;
        this.A0J = interfaceC56158Rwx;
        this.A0L = c8e3;
        this.A0G = a16;
        this.A0D = qe9;
        this.A0A = AnonymousClass001.A09();
        this.A0I = c174818Dz;
        this.A05 = new AudioDeviceCallback() { // from class: X.99U
            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                    audioDeviceInfo.getType();
                    A16 a162 = this.A00.A0G;
                    a162.A02 = Integer.valueOf(audioDeviceInfo.getType());
                    a162.A04 = true;
                    a162.A00 = SystemClock.elapsedRealtime();
                }
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                    audioDeviceInfo.getType();
                    A16 a162 = this.A00.A0G;
                    a162.A02 = Integer.valueOf(audioDeviceInfo.getType());
                    a162.A04 = false;
                    a162.A00 = SystemClock.elapsedRealtime();
                }
            }
        };
        this.A09 = handlerA00;
        AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
        if (audioManager == null) {
            throw AnonymousClass001.A0T("Cannot obtain AUDIO_SERVICE");
        }
        this.A08 = audioManager;
        this.A0H = new C82513sD(audioManager);
        SparseIntArray sparseIntArray = AudioAttributesCompat.A01;
        C5v9 c5v9 = new C5v9();
        AudioAttributes.Builder builder = c5v9.A00;
        builder.setLegacyStreamType(3);
        builder.setUsage(1);
        builder.setContentType(2);
        AudioAttributesImplApi26 audioAttributesImplApi26A00 = c5v9.A00();
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.A00 = audioAttributesImplApi26A00;
        this.A0B = audioAttributesCompat;
        qpf.A01 = interfaceC56158Rwx;
        this.A0M = z;
        AbstractC50863Ofy.A1K(a16, "c");
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r16v0 X.QjI) */
    public static synchronized int A00(C53937QjI c53937QjI) {
        int iCreateManualProcessingGraph;
        synchronized (c53937QjI) {
            if (c53937QjI.A03 != null) {
                return 0;
            }
            InterfaceC56158Rwx interfaceC56158Rwx = c53937QjI.A0J;
            interfaceC56158Rwx.C3h(20);
            interfaceC56158Rwx.BpH(20, "isNativeLibAlreadyLoaded", AudioPipelineImpl.sIsNativeLibLoaded ? "True" : "False");
            c53937QjI.A01 = new QE8(c53937QjI);
            c53937QjI.A02 = new C53577QOz(c53937QjI);
            QMK qmk = new QMK(c53937QjI);
            interfaceC56158Rwx.C3f(20, "audiopipeline_init_native_lib_start");
            synchronized (AudioPipelineImpl.class) {
                if (!AudioPipelineImpl.sIsNativeLibLoaded) {
                    C20050pB.loadLibrary("audiograph-native");
                    AudioPipelineImpl.sIsNativeLibLoaded = true;
                }
            }
            interfaceC56158Rwx.C3f(20, "audiopipeline_init_native_lib_end");
            try {
                QE9 qe9 = c53937QjI.A0D;
                InterfaceC22331Ajs interfaceC22331Ajs = c53937QjI.A0K;
                int iAoS = (int) interfaceC22331Ajs.AoS(23);
                if (iAoS <= 0) {
                    iAoS = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                }
                boolean z = interfaceC22331Ajs instanceof C8CZ;
                if (z) {
                    AbstractC93764aE.A0i();
                }
                QE8 qe8 = c53937QjI.A01;
                C53577QOz c53577QOz = c53937QjI.A02;
                Handler handler = c53937QjI.A09;
                AudioPipelineImpl audioPipelineImpl = new AudioPipelineImpl(iAoS, 44100, interfaceC22331Ajs, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, qe8, c53577QOz, qmk, null, handler, qe9.A00);
                c53937QjI.A03 = audioPipelineImpl;
                C54119Qpg c54119Qpg = c53937QjI.A0F;
                A16 a16 = c53937QjI.A0G;
                c54119Qpg.A00 = handler;
                c54119Qpg.A02 = audioPipelineImpl;
                c54119Qpg.A01 = a16;
                interfaceC56158Rwx.C3f(20, "audiopipeline_init_ctor_end");
                if (c53937QjI.A0M) {
                    AudioPipelineImpl audioPipelineImpl2 = c53937QjI.A03;
                    if (z) {
                        AbstractC93764aE.A0i();
                    }
                    if (z) {
                        AbstractC93764aE.A0i();
                    }
                    iCreateManualProcessingGraph = audioPipelineImpl2.createFbaProcessingGraph(2, 1, c53937QjI.A0E);
                } else {
                    AudioPipelineImpl audioPipelineImpl3 = c53937QjI.A03;
                    if (z) {
                        AbstractC93764aE.A0i();
                    }
                    if (z) {
                        AbstractC93764aE.A0i();
                    }
                    iCreateManualProcessingGraph = audioPipelineImpl3.createManualProcessingGraph(2, 1, c53937QjI.A0E);
                }
                interfaceC56158Rwx.C3f(20, "audiopipeline_init_create_graph_end");
                Context context = c53937QjI.A07;
                AudioManager audioManager = c53937QjI.A08;
                QEA qea = new QEA(c53937QjI);
                C52783PtJ c52783PtJ = new C52783PtJ();
                c52783PtJ.A01 = context.getApplicationContext();
                c52783PtJ.A02 = audioManager;
                c52783PtJ.A04 = qea;
                c52783PtJ.A03 = handler;
                c52783PtJ.A00 = new Oqt(c52783PtJ);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c53937QjI.A04 = c52783PtJ;
                Object obj = c53937QjI.A05;
                if (obj != null) {
                    audioManager.registerAudioDeviceCallback((AudioDeviceCallback) obj, handler);
                }
                interfaceC56158Rwx.C3d(20);
            } catch (Exception e) {
                C18960nH.A0H("AudioPipelineController", "Error creating AudioPipeline", e);
                iCreateManualProcessingGraph = 34;
                interfaceC56158Rwx.BfC(new C51782P2n(40000, e), "audio_pipeline_error", "high", "init", "fba_error", AbstractC165607oQ.A06(c53937QjI));
            }
            return iCreateManualProcessingGraph;
        }
    }

    public static void A01(Handler handler, AbstractC52316PkX abstractC52316PkX, InterfaceC55800Rpu interfaceC55800Rpu, String str) {
        handler.post(new RT3(abstractC52316PkX, interfaceC55800Rpu, String.format(null, "%s error: %s", str, abstractC52316PkX.getMessage())));
    }

    public C54340R1n A02(InterfaceC55641Rm4 interfaceC55641Rm4) {
        InterfaceC55621Rlj interfaceC55621Rlj = this.A0C;
        InterfaceC56158Rwx interfaceC56158Rwx = this.A0J;
        C8E3 c8e3 = this.A0L;
        C54340R1n c54340R1n = new C54340R1n();
        c54340R1n.A0F = new byte[4096];
        c54340R1n.A03 = 0L;
        c54340R1n.A0C = false;
        c54340R1n.A01 = -1L;
        c54340R1n.A02 = -1L;
        c54340R1n.A0D = false;
        c54340R1n.A0E = new byte[4096];
        c54340R1n.A0B = new WeakHashMap();
        c54340R1n.A05 = new C54339R1m(c54340R1n);
        c54340R1n.A07 = new QEB(c54340R1n);
        c54340R1n.A0A = AbstractC93734aB.A1C(interfaceC55641Rm4);
        c54340R1n.A06 = this;
        c54340R1n.A09 = c8e3;
        c54340R1n.A0J = null;
        c54340R1n.A04 = interfaceC55621Rlj;
        c54340R1n.A08 = interfaceC56158Rwx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54340R1n;
    }

    public AudioGraphClientProvider A03() {
        AudioPipelineImpl audioPipelineImpl;
        AbstractC50863Ofy.A1K(this.A0G, "getAGCP");
        int iA00 = A00(this);
        if (iA00 != 0 && iA00 != 4) {
            this.A0J.BfC(new C51782P2n("Failed to init when requesting Audio Graph Client Provider"), "audio_pipeline_error", "debug", "getAudioGraphClientProvider", String.valueOf(iA00), AbstractC165607oQ.A06(this));
        } else if (this.A0N == null && (audioPipelineImpl = this.A03) != null) {
            this.A0N = audioPipelineImpl.getAudioGraphClientProvider();
        }
        return this.A0N;
    }

    public synchronized HashMap A04() {
        return A16.A00(this.A08, this.A0G, this.A03);
    }

    public void A05() {
        AbstractC50863Ofy.A1K(this.A0G, MDo.__redex_internal_original_name);
        this.A09.post(new RunnableC54845RPw(this, new AFM(this, 0)));
    }

    public void A06(InterfaceC55800Rpu interfaceC55800Rpu, Handler handler) {
        AbstractC50863Ofy.A1K(this.A0G, "r");
        if (this.A09.post(new RT4(handler, this, interfaceC55800Rpu)) || interfaceC55800Rpu == null || handler == null) {
            return;
        }
        handler.post(new RunnableC54843RPu(this, interfaceC55800Rpu));
    }
}
