package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.8EK */
/* loaded from: classes5.dex */
public final class C8EK {
    public InterfaceC55621Rlj A00;
    public AtomicBoolean A01 = new AtomicBoolean(false);
    public final /* synthetic */ C8EH A02;

    public C8EK(C8EH c8eh) {
        this.A02 = c8eh;
    }

    public static void A00(C8EH c8eh, long j) {
        if (c8eh.A0J) {
            return;
        }
        c8eh.A0J = true;
        InterfaceC22229Ai7 interfaceC22229Ai7 = c8eh.A0F;
        interfaceC22229Ai7.Bgh("recording_start_audio_first_to_encode");
        interfaceC22229Ai7.A8h("first_encoded_audio_ts_us", String.valueOf(j));
        C209519xh c209519xh = c8eh.A01;
        if (c209519xh != null) {
            interfaceC22229Ai7.A8h("first_encoded_audio_lag_ms", String.valueOf(c209519xh.A01));
        }
    }

    public void A01(C51782P2n c51782P2n) {
        boolean zCompareAndSet = this.A01.compareAndSet(false, true);
        C8EH c8eh = this.A02;
        if (!zCompareAndSet) {
            c8eh.A0C.A01("idAPe");
            c8eh.A0F.Bgo(c51782P2n, "inprogress_recording_audio_failure", "AudioRecordingTrack", "", "low", "AudioPipelineRecorder.Output", AbstractC165607oQ.A06(c8eh));
        } else {
            if (c8eh.A06 == null || c51782P2n.mErrorCode != 22004) {
                return;
            }
            c8eh.A0C.A01("idAPEn");
            c8eh.A06.Caz(new C9TU(c51782P2n));
        }
    }

    public void A02(RJS rjs, int i, long j, long j2) {
        A54 a54;
        long j3 = j;
        EnumC198159Xu.A00.A00(C9YJ.ENCODER_AUDIO_START_DELAY);
        C8EH c8eh = this.A02;
        InterfaceC22202Aha interfaceC22202Aha = c8eh.A06;
        C21272AFb c21272AFb = c8eh.A05;
        if (c21272AFb != null && (a54 = c21272AFb.A00) != null && a54.A06 == C9Y0.REAL_TIME_BASED_AUDIO_RECORD_TIMESTAMP && j2 > 0) {
            j3 = j2;
        }
        if (interfaceC22202Aha == null) {
            C18960nH.A0N("AudioRecordingTrack", "[DROP] Audio sample dropped at %d us, null synchronizer callback", C18N.A1a(j3));
            return;
        }
        C8EM c8em = C8EM.AUDIO;
        if (interfaceC22202Aha.ADq(c8em, j3 * 1000, j2 * 1000)) {
            if (this.A01.compareAndSet(false, true)) {
                c8eh.A0C.A01("idAP");
                C209519xh c209519xh = c8eh.A01;
                if (c209519xh != null) {
                    c8eh.A0F.A8h("isEffectOnDuringRecording", String.valueOf(c209519xh.A0K));
                    interfaceC22202Aha.Cay(c8em);
                }
            }
            if (c8eh.A0K) {
                A00(c8eh, j2);
                InterfaceC22332Ajt interfaceC22332Ajt = c8eh.A03;
                if (interfaceC22332Ajt != null) {
                    interfaceC22332Ajt.BUB(rjs, i, j3);
                }
            }
        }
    }

    public void A03(byte[] bArr, int i, long j, long j2) {
        A54 a54;
        long j3 = j;
        C8EH c8eh = this.A02;
        InterfaceC22202Aha interfaceC22202Aha = c8eh.A06;
        C21272AFb c21272AFb = c8eh.A05;
        if (c21272AFb != null && (a54 = c21272AFb.A00) != null && a54.A06 == C9Y0.REAL_TIME_BASED_AUDIO_RECORD_TIMESTAMP && j2 > 0) {
            j3 = j2;
        }
        if (interfaceC22202Aha == null) {
            C18960nH.A0N("AudioRecordingTrack", "[DROP] Audio sample dropped at %d us, null synchronizer callback", C18N.A1a(j3));
            return;
        }
        C8EM c8em = C8EM.AUDIO;
        if (interfaceC22202Aha.ADq(c8em, j3 * 1000, j2 * 1000)) {
            if (this.A01.compareAndSet(false, true)) {
                c8eh.A0C.A01("idAP");
                C209519xh c209519xh = c8eh.A01;
                if (c209519xh != null) {
                    c8eh.A0F.A8h("isEffectOnDuringRecording", String.valueOf(c209519xh.A0K));
                }
                interfaceC22202Aha.Cay(c8em);
            }
            if (c8eh.A0K) {
                A00(c8eh, j2);
                InterfaceC22332Ajt interfaceC22332Ajt = c8eh.A03;
                if (interfaceC22332Ajt != null) {
                    interfaceC22332Ajt.BUC(j3, i, bArr);
                }
            }
        }
    }
}
