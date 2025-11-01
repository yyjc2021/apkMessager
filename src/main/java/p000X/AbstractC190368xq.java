package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;

/* renamed from: X.8xq */
/* loaded from: classes5.dex */
public abstract class AbstractC190368xq implements InterfaceC186898qn {
    public BroadcastReceiver A00;
    public C8C9 A01;
    public InterfaceC22018AeG A02;
    public final Context A03;
    public final AudioManager A04;
    public final C174278Bu A05;
    public final AbstractC201729hk A06;
    public final InterfaceC22218Ahv A07;
    public final C174328Bz A08;
    public final C174248Br A09;
    public final ExecutorService A0A;
    public final C0SN A0B = new C0SN(0);
    public final C8C4 A0C = new C8C4(this);
    public final C8C5 A0D;
    public C8CA aomAudioModeState;
    public volatile C8C9 aomCurrentAudioOutput;
    public boolean aomDisableEarpieceMode;
    public volatile boolean aomIsHeadsetAttached;
    public int aomSavedAudioMode;
    public volatile boolean aomShouldSpeakerOnHeadsetUnplug;
    public final C174318By audioManagerQplLogger;
    public final C8C6 audioRecordMonitor;

    public AbstractC190368xq(Context context, AudioManager audioManager, C174278Bu c174278Bu, AbstractC201729hk abstractC201729hk, InterfaceC22175Ah3 interfaceC22175Ah3, InterfaceC22218Ahv interfaceC22218Ahv, C174328Bz c174328Bz, C174248Br c174248Br, ExecutorService executorService) {
        this.A03 = context;
        this.A09 = c174248Br;
        this.A04 = audioManager;
        this.A07 = interfaceC22218Ahv;
        this.A05 = c174278Bu;
        this.A0A = executorService;
        this.A06 = abstractC201729hk;
        this.A08 = c174328Bz;
        C174318By c174318By = new C174318By(interfaceC22175Ah3);
        this.audioManagerQplLogger = c174318By;
        this.A0D = new C8C5(context, audioManager, abstractC201729hk, interfaceC22218Ahv, executorService);
        this.audioRecordMonitor = new C8C6(context, audioManager, c174318By, interfaceC22218Ahv, executorService);
        this.aomSavedAudioMode = -2;
        this.aomCurrentAudioOutput = C8C9.A03;
        this.aomAudioModeState = C8CA.A04;
    }

    public void A04() {
        Iterator it = AnonymousClass001.A0v(this.A0B).iterator();
        while (it.hasNext()) {
            ((InterfaceC22017AeF) it.next()).AAc();
        }
    }

    public final void A05() throws JSONException {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.HEADSET_PLUG");
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: X.8M3
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x008f A[PHI: r3
              0x008f: PHI (r3v3 X.8CL) = (r3v5 X.8CL), (r3v6 X.8CL) binds: [B:41:0x00ed, B:23:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
            @Override // android.content.BroadcastReceiver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onReceive(Context context, Intent intent) {
                C8C9 c8c9;
                C8C9 c8c92;
                C8CL c8cl;
                C8CL c8cl2;
                C8C9 c8c93;
                C176488Lz c176488LzA01;
                int iA01 = C0DX.A01(898106240);
                C24750yX.A0G(context, 0);
                C24750yX.A0G(intent, 1);
                boolean z = intent.getIntExtra("state", 0) > 0;
                boolean z2 = intent.getIntExtra("microphone", 0) > 0;
                String stringExtra = intent.getStringExtra("name");
                AbstractC190368xq abstractC190368xq = this.A00;
                if (abstractC190368xq instanceof C8C3) {
                    C8C3 c8c3 = (C8C3) abstractC190368xq;
                    ((AbstractC190368xq) c8c3).A07.AMZ("RtcAudioOutputManager", "onHeadsetPlugged, isHeadsetAttached=%b", AbstractC93744aC.A1a(z));
                    C174318By c174318By = c8c3.audioManagerQplLogger;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("is_headset_attached: ");
                    sbA0k.append(z);
                    sbA0k.append(", with_microphone: ");
                    sbA0k.append(z2);
                    c174318By.Bin("on_headset_plugged", C18P.A0n(", headset_type: ", stringExtra, sbA0k));
                    C174278Bu c174278Bu = ((AbstractC190368xq) c8c3).A05;
                    if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
                        c176488LzA01.A00(AbstractC10760Rg.A1D("on_headset_plugged: ", z));
                    }
                    c8c3.aomIsHeadsetAttached = z;
                    if (z) {
                        c8c3.aomShouldSpeakerOnHeadsetUnplug = c8c3.A0B;
                        c8c93 = c8c3.A08 instanceof C174238Bq ? C8C9.A04 : C8C9.A03;
                        c8c3.AES(c8c93);
                        c8c92 = c8c3.aomCurrentAudioOutput;
                        c8cl = c8c3;
                        if (c8c92 == C8C9.A03) {
                            boolean z3 = c8c3.aomIsHeadsetAttached;
                            c8cl2 = c8c3;
                            c8cl = c8c3;
                            if (z3) {
                                c8c92 = C8C9.A04;
                                c8cl = c8cl2;
                            }
                        }
                    } else {
                        if (c8c3.BVh()) {
                            c8c93 = C8C9.A02;
                        } else if (c8c3.aomShouldSpeakerOnHeadsetUnplug || c8c3.aomDisableEarpieceMode) {
                            c8c93 = C8C9.A05;
                        }
                        c8c3.AES(c8c93);
                        c8c92 = c8c3.aomCurrentAudioOutput;
                        c8cl = c8c3;
                        if (c8c92 == C8C9.A03) {
                        }
                    }
                } else {
                    C8CL c8cl3 = (C8CL) abstractC190368xq;
                    InterfaceC22218Ahv interfaceC22218Ahv = c8cl3.A07;
                    Boolean boolValueOf = Boolean.valueOf(z);
                    interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", "onHeadsetPlugged, isHeadsetAttached=%b", boolValueOf);
                    c8cl3.audioManagerQplLogger.Bin("on_headset_plugged", StringFormatUtil.formatStrLocaleSafe("is_headset_attached: %b, with_microphone: %b, headset_type: %s", boolValueOf, Boolean.valueOf(z2), stringExtra));
                    c8cl3.aomIsHeadsetAttached = z;
                    if (z) {
                        c8cl3.aomShouldSpeakerOnHeadsetUnplug = c8cl3.BWE();
                        c8c9 = C8C9.A04;
                    } else {
                        c8c9 = c8cl3.BVh() ? C8C9.A02 : (c8cl3.aomShouldSpeakerOnHeadsetUnplug || c8cl3.aomDisableEarpieceMode) ? C8C9.A05 : C8C9.A03;
                    }
                    c8cl3.AES(c8c9);
                    c8c92 = c8cl3.aomCurrentAudioOutput;
                    boolean zBWD = c8cl3.BWD();
                    c8cl2 = c8cl3;
                    c8cl = c8cl3;
                    c8cl = c8cl3;
                    if (zBWD && z) {
                    }
                }
                c8cl.A07(c8c92);
                C0DX.A0D(811385891, iA01, intent);
            }
        };
        this.A00 = broadcastReceiver;
        C03Z.A00(broadcastReceiver, this.A03, intentFilter);
        C8C6 c8c6 = this.audioRecordMonitor;
        if (c8c6.A04.A00 != null) {
            C8C6.A01(c8c6, "system_info_on_init_call");
            C8C6.A03(c8c6, "recording_configs_on_init", null);
            AudioManager.AudioRecordingCallback audioRecordingCallback = c8c6.A00;
            if (audioRecordingCallback != null) {
                c8c6.A02.registerAudioRecordingCallback(audioRecordingCallback, null);
            }
        }
    }

    public final void A06() {
        C8C5 c8c5 = this.A0D;
        C8C4 c8c4 = this.A0C;
        C24750yX.A0G(c8c4, 0);
        AbstractC12320Yq.A01("VolumeChangeAnnouncer::registerVolumeObserver");
        try {
            if (c8c5.A00 != null) {
                c8c5.A05.DLT("VolumeChangeAnnouncer", "Observer already registered", new Object[0]);
            } else {
                C8M2 c8m2 = new C8M2(AnonymousClass001.A09(), c8c4, c8c5);
                c8c5.A03.registerContentObserver(Settings.System.CONTENT_URI, true, c8m2);
                c8c5.A00 = c8m2;
            }
        } finally {
            AbstractC12330Yr.A00();
        }
    }

    public final void A07(C8C9 c8c9) {
        this.A01 = c8c9;
        InterfaceC22018AeG interfaceC22018AeG = this.A02;
        if (interfaceC22018AeG != null) {
            interfaceC22018AeG.CwT(c8c9);
        }
    }

    @Override // p000X.InterfaceC186898qn
    public void A5L(InterfaceC22017AeF interfaceC22017AeF) {
        C24750yX.A0G(interfaceC22017AeF, 0);
        this.A0B.add(interfaceC22017AeF);
    }

    @Override // p000X.InterfaceC186898qn
    public boolean ADn() {
        return this.aomIsHeadsetAttached || !this.aomDisableEarpieceMode;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x002f  */
    @Override // p000X.InterfaceC186898qn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void AEo(boolean z) {
        boolean z2;
        Boolean bool;
        C176488Lz c176488LzA01;
        C176488Lz c176488LzA012;
        if (this instanceof C8C3) {
            C8C3 c8c3 = (C8C3) this;
            boolean zBWE = c8c3.BWE();
            c8c3.A0B = ((AbstractC190368xq) c8c3).A08.A03();
            c8c3.aomIsHeadsetAttached = ((AbstractC190368xq) c8c3).A04.isWiredHeadsetOn();
            C8C3.A00(c8c3);
            C174298Bw c174298Bw = c8c3.A07.A06;
            if (!c174298Bw.A05()) {
                z2 = C174298Bw.A01(c174298Bw);
            }
            if (z || zBWE) {
                if (c8c3.A0B || c8c3.aomIsHeadsetAttached || z2) {
                    return;
                }
                ((AbstractC190368xq) c8c3).A07.DLT("RtcAudioOutputManager", "audio route heal enabling speakerphone: isVideoCall=%b expectedSP=%b headset=%b bt=%b", Boolean.valueOf(z), Boolean.valueOf(zBWE), Boolean.valueOf(c8c3.aomIsHeadsetAttached), Boolean.valueOf(z2));
                C174278Bu c174278Bu = ((AbstractC190368xq) c8c3).A05;
                if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
                    c176488LzA01.A00("audio_route_healer_set_speakerphone_true");
                }
                bool = true;
            } else {
                if (!c8c3.A0B) {
                    return;
                }
                if (!c8c3.aomIsHeadsetAttached && z2) {
                    return;
                }
                ((AbstractC190368xq) c8c3).A07.DLT("RtcAudioOutputManager", "audio route heal disabling speakerphone: isVideoCall=%b expectedSP=%b headset=%b bt=%b", Boolean.valueOf(z), Boolean.valueOf(zBWE), Boolean.valueOf(c8c3.aomIsHeadsetAttached), Boolean.valueOf(z2));
                C174278Bu c174278Bu2 = ((AbstractC190368xq) c8c3).A05;
                if (c174278Bu2 != null && (c176488LzA012 = c174278Bu2.A01()) != null) {
                    c176488LzA012.A00("audio_route_healer_set_speakerphone_false");
                }
                bool = false;
            }
            boolean zBooleanValue = bool.booleanValue();
            AbstractC78323kT.A02("audio_route_healer_route_change", AbstractC16250gj.A1D("audio_routing"), C05A.A0D(C18N.A17("speakerphone_enable", String.valueOf(zBooleanValue)), C18N.A17("is_video", String.valueOf(z)), C18N.A17("speakerphone_expected", String.valueOf(zBWE)), C18N.A17("bluetooth_available", String.valueOf(z2)), C18N.A17("headset_available", String.valueOf(c8c3.aomIsHeadsetAttached))));
            c8c3.D4q(zBooleanValue);
        }
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BWb() {
        return !this.aomDisableEarpieceMode;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BY6() {
        return this.aomIsHeadsetAttached;
    }

    @Override // p000X.InterfaceC186898qn
    public void BsZ() throws JSONException {
        C8C6 c8c6 = this.audioRecordMonitor;
        if (c8c6.A04.A00 != null) {
            C8C6.A01(c8c6, "system_info_on_call_end");
            c8c6.A03.removeCallbacks(c8c6.A05);
            AudioManager.AudioRecordingCallback audioRecordingCallback = c8c6.A00;
            if (audioRecordingCallback != null) {
                c8c6.A02.unregisterAudioRecordingCallback(audioRecordingCallback);
            }
        }
        this.audioManagerQplLogger.AV1();
        if (this.A06 instanceof C174238Bq) {
            AbstractC165637oT.A12(C18P.A0H());
            if (C18N.A1X(C1CO.A08(), 36320807550862179L)) {
                this.A0D.A00();
            }
        }
        C174328Bz c174328Bz = this.A08;
        AudioDeviceCallback audioDeviceCallback = c174328Bz.A00;
        if (audioDeviceCallback != null) {
            this.A04.unregisterAudioDeviceCallback(audioDeviceCallback);
        }
        c174328Bz.A00 = null;
    }

    @Override // p000X.InterfaceC186898qn
    public void C9E(boolean z) {
        setMicrophoneMute(z);
        this.audioManagerQplLogger.AV6();
        AudioDeviceInfo[] devices = ((AudioManager) AbstractC93744aC.A0c(this.A09.A00, 1, 131211)).getDevices(2);
        C24750yX.A0C(devices);
        int length = devices.length;
        boolean z2 = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                z2 = true;
                break;
            } else if (devices[i].getType() == 1) {
                break;
            } else {
                i++;
            }
        }
        this.aomDisableEarpieceMode = z2;
        if (this.A06 instanceof C174238Bq) {
            AbstractC165637oT.A12(C18P.A0H());
            if (C18N.A1X(C1CO.A08(), 36320807550468957L)) {
                C174328Bz c174328Bz = this.A08;
                AudioManager audioManager = this.A04;
                if (c174328Bz.A00 == null) {
                    C8Qc c8Qc = new C8Qc(c174328Bz);
                    c174328Bz.A00 = c8Qc;
                    audioManager.registerAudioDeviceCallback(c8Qc, AnonymousClass001.A09());
                }
            }
        }
        this.aomIsHeadsetAttached = this.A04.isWiredHeadsetOn();
    }

    @Override // p000X.InterfaceC186898qn
    public void CoK(InterfaceC22017AeF interfaceC22017AeF) {
        C24750yX.A0G(interfaceC22017AeF, 0);
        this.A0B.remove(interfaceC22017AeF);
    }

    @Override // p000X.InterfaceC186898qn
    public /* synthetic */ void D0P(boolean z) {
        if (this instanceof C8C3) {
            C8C3 c8c3 = (C8C3) this;
            boolean z2 = c8c3.A05 ^ z;
            c8c3.A05 = z;
            if (z2 && z && (c8c3.A08 instanceof C174238Bq)) {
                C1BN.A0A();
                c8c3.DGC();
            }
        }
    }

    @Override // p000X.InterfaceC186898qn
    public void D4q(boolean z) {
        C176488Lz c176488LzA01;
        this.A07.AMZ("RtcAudioOutputManagerBase", "setSpeakerphone: %s", AbstractC93744aC.A1a(z));
        this.audioManagerQplLogger.Bin("set_speakerphone", String.valueOf(z));
        C174278Bu c174278Bu = this.A05;
        if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
            c176488LzA01.A00(AbstractC10760Rg.A1D("set_speakerphone ", z));
        }
        AES(z ? C8C9.A05 : this.aomIsHeadsetAttached ? C8C9.A04 : C8C9.A03);
        this.aomShouldSpeakerOnHeadsetUnplug = z;
    }

    @Override // p000X.InterfaceC186898qn
    public void D75() {
        C176488Lz c176488LzA01;
        C174278Bu c174278Bu = this.A05;
        if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
            c176488LzA01.A00("setup_audio_output_for_audio_only_call");
        }
        if (BWE()) {
            AES(C8C9.A03);
        }
        this.aomShouldSpeakerOnHeadsetUnplug = false;
    }

    @Override // p000X.InterfaceC186898qn
    public void DFL() {
        boolean z = !BWE();
        this.A07.AMZ("RtcAudioOutputManagerBase", "toggle speaker state to %b", AbstractC93744aC.A1a(z));
        D4q(z);
    }

    @Override // p000X.InterfaceC186898qn
    public /* synthetic */ void DHc(C8CA c8ca) {
        if (this instanceof C8C3) {
            C8C3 c8c3 = (C8C3) this;
            C24750yX.A0G(c8ca, 0);
            c8c3.aomAudioModeState = c8ca;
            C8C3.A01(c8c3, c8ca.ordinal() != 1 ? 3 : 1, false);
            C8C6 c8c6 = c8c3.audioRecordMonitor;
            if (c8c6.A04.A00 == null || c8ca != C8CA.A03) {
                return;
            }
            Handler handler = c8c6.A03;
            Runnable runnable = c8c6.A05;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        }
    }

    @Override // p000X.InterfaceC186898qn
    public void reset() {
        this.aomShouldSpeakerOnHeadsetUnplug = false;
        this.aomIsHeadsetAttached = false;
        this.aomAudioModeState = C8CA.A04;
        this.A0D.A00();
        C174328Bz c174328Bz = this.A08;
        AudioDeviceCallback audioDeviceCallback = c174328Bz.A00;
        if (audioDeviceCallback != null) {
            this.A04.unregisterAudioDeviceCallback(audioDeviceCallback);
        }
        c174328Bz.A00 = null;
    }

    @Override // p000X.InterfaceC186898qn
    public void setMicrophoneMute(final boolean z) {
        Runnable runnable = new Runnable() { // from class: X.8M0
            public static final String __redex_internal_original_name = "RtcAudioOutputManagerBase$setAudioManagerMicrophoneMute$runnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C176488Lz c176488LzA01;
                AbstractC190368xq abstractC190368xq = this.A00;
                C174278Bu c174278Bu = abstractC190368xq.A05;
                if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
                    c176488LzA01.A00(AbstractC10760Rg.A1D("set_microphone_mute ", z));
                }
                AudioManager audioManager = abstractC190368xq.A04;
                boolean zIsMicrophoneMute = audioManager.isMicrophoneMute();
                boolean z2 = z;
                if (z2 != zIsMicrophoneMute) {
                    try {
                        audioManager.setMicrophoneMute(z2);
                        abstractC190368xq.audioManagerQplLogger.Bin("set_microphone_mute", String.valueOf(z2));
                    } catch (SecurityException e) {
                        abstractC190368xq.A07.AS7("RtcAudioOutputManagerBase", "Exception when calling AudioManager#setMicrophoneMute", e, C18N.A1Z());
                    }
                }
            }
        };
        ExecutorService executorService = this.A0A;
        if (executorService != null && (this.A06 instanceof C174238Bq)) {
            AbstractC165637oT.A12(C18P.A0H());
            if (C18N.A1X(C1CO.A08(), 36315949942843877L)) {
                executorService.execute(runnable);
                return;
            }
        }
        runnable.run();
    }
}
