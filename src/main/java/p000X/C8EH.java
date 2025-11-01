package p000X;

import android.media.AudioRecord;
import android.os.Handler;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.8EH */
/* loaded from: classes5.dex */
public final class C8EH implements InterfaceC22248AiS {
    public static final InterfaceC22086AfT A0L = new InterfaceC22086AfT() { // from class: X.8EI
        @Override // p000X.InterfaceC22086AfT
        public void onError(Throwable th) {
        }

        @Override // p000X.InterfaceC22086AfT
        public void onSuccess() {
        }
    };
    public Handler A00;
    public C209519xh A01;
    public C207829td A02;
    public InterfaceC22332Ajt A03;
    public A98 A04;
    public C21272AFb A05;
    public InterfaceC22202Aha A06;
    public C8EC A07;
    public boolean A08;
    public boolean A09;
    public final Handler A0A;
    public final InterfaceC22210Ahn A0B;
    public final C8EJ A0C;
    public final InterfaceC22331Ajs A0D;
    public final C8EK A0E;
    public final InterfaceC22229Ai7 A0F;
    public final C8E3 A0G;
    public final Runnable A0H;
    public volatile int A0I;
    public volatile boolean A0J;
    public volatile boolean A0K;

    public C8EH(Handler handler, InterfaceC22210Ahn interfaceC22210Ahn, InterfaceC22331Ajs interfaceC22331Ajs, C8E3 c8e3, InterfaceC22229Ai7 interfaceC22229Ai7) {
        C8EJ c8ej = new C8EJ();
        this.A0C = c8ej;
        this.A0E = new C8EK(this);
        this.A0H = new Runnable() { // from class: X.8EL
            public static final String __redex_internal_original_name = "AudioRecordingTrack$8";

            @Override // java.lang.Runnable
            public void run() {
                this.A00.release();
            }
        };
        this.A0A = handler;
        this.A0B = interfaceC22210Ahn;
        this.A0F = interfaceC22229Ai7;
        this.A0D = interfaceC22331Ajs;
        this.A0G = c8e3;
        this.A09 = true;
        c8ej.A01("c");
    }

    @Override // p000X.InterfaceC22248AiS
    public Map Afm() {
        return null;
    }

    @Override // p000X.InterfaceC22248AiS
    public Map Ail() {
        Map mapAio = this.A0B.Aio();
        if (mapAio == null) {
            mapAio = new HashMap(4);
        }
        mapAio.put("recording_audio_received_data", this.A06 == null ? "True" : "False");
        mapAio.put("recording_audio_encoding_enabled", this.A0K ? "True" : "False");
        String strA00 = this.A0C.A00();
        if (strA00 != null) {
            mapAio.put("recording_audio_encoding_calls", strA00);
        }
        mapAio.put("recording_audio_stop_progress", String.valueOf(this.A0I));
        InterfaceC22332Ajt interfaceC22332Ajt = this.A03;
        if (interfaceC22332Ajt != null) {
            interfaceC22332Ajt.Ain(mapAio);
        }
        C209519xh c209519xh = this.A01;
        if (c209519xh != null) {
            mapAio.put("recording_audio_fallback_to_system_time_enabled", String.valueOf(c209519xh.A0J));
            mapAio.put("recording_audio_system_audio_buffer_size_ms", String.valueOf(this.A01.A0C));
        }
        return mapAio;
    }

    @Override // p000X.InterfaceC22248AiS
    public InterfaceC22012AeA B3n() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22248AiS
    public HashMap B8M() {
        HashMap map = new HashMap(5);
        C209519xh c209519xh = this.A01;
        if (c209519xh != null) {
            if (c209519xh.A0E > 10) {
                map.put("recording_audio_avg_processing_time_ms", String.valueOf(c209519xh.A00()));
                map.put("recording_audio_num_deadline_missed", String.valueOf(this.A01.A05));
            }
            long j = this.A01.A0B;
            if (j >= 0) {
                map.put("recording_audio_avg_ts_diff_ms", String.valueOf(j != 0 ? r1.A0G / j : 0.0f));
                map.put("recording_audio_num_desynced_ts_detected", String.valueOf(this.A01.A06));
                map.put("recording_audio_first_frame_ts_diff_ms", String.valueOf(this.A01.A03));
                map.put("recording_audio_first_frame_interpolated_ts_diff_ms", String.valueOf(this.A01.A02));
                map.put("recording_audio_first_frame_ts_frame_position", String.valueOf(this.A01.A0H));
                map.put("recording_audio_max_ts_dff_ms", String.valueOf(this.A01.A04));
                map.put("recording_audio_num_negative_frame_position", String.valueOf(this.A01.A08));
            }
            map.put("recording_audio_fallback_to_system_time_enabled", String.valueOf(this.A01.A0J));
            map.put("recording_audio_system_audio_buffer_size_ms", String.valueOf(this.A01.A0C));
            map.put("recording_audio_was_effect_on", String.valueOf(this.A01.A0K));
            map.put("recording_audio_frame_size_ms", String.valueOf(Math.round(this.A01.A0N / 1000000.0f)));
            map.put("recording_audio_num_frames", String.valueOf(this.A01.A0E));
            map.put("recording_audio_samples_per_frame", String.valueOf(this.A01.A0M));
            map.put("recording_audio_num_empty_reads", String.valueOf(this.A01.A07));
            map.put("recording_audio_num_nonempty_reads", String.valueOf(this.A01.A09));
            map.put("recording_audio_num_read_errors", String.valueOf(this.A01.A0A));
            map.put("recording_audio_total_bytes_read", String.valueOf(this.A01.A0D));
            map.put("recording_audio_bitrate", String.valueOf(this.A01.A00));
        }
        C207829td c207829td = this.A02;
        if (c207829td != null) {
            map.put("recording_audio_zero_frames", String.valueOf(c207829td.A04));
            map.put("recording_audio_quiet_frames", String.valueOf(this.A02.A02));
            map.put("recording_audio_saturated_samples", String.valueOf(this.A02.A03));
            map.put("recording_audio_num_clicks", String.valueOf(this.A02.A00));
        }
        this.A01 = null;
        this.A02 = null;
        return map;
    }

    @Override // p000X.InterfaceC22248AiS
    public C8EM BLP() {
        return C8EM.AUDIO;
    }

    @Override // p000X.InterfaceC22248AiS
    public boolean BW2() {
        return this.A08;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [X.Ox4, X.R1p, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6, types: [X.R1p, java.lang.Object] */
    @Override // p000X.InterfaceC22248AiS
    public void CiX(InterfaceC22086AfT interfaceC22086AfT, InterfaceC22014AeC interfaceC22014AeC) {
        C54343R1q c54343R1q;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("recording_prepare_with_same_config", interfaceC22014AeC.equals(this.A05) ? "true" : "false");
        InterfaceC22229Ai7 interfaceC22229Ai7 = this.A0F;
        interfaceC22229Ai7.Bgm(null, "prepare_recording_audio_started", "AudioRecordingTrack", "", null, mapA0w, AbstractC165607oQ.A06(this));
        if (interfaceC22014AeC.equals(this.A05)) {
            QSe.A00(this.A0A, interfaceC22086AfT);
            return;
        }
        interfaceC22229Ai7.Bgh("recording_prepare_audio_started");
        release();
        this.A09 = false;
        C21272AFb c21272AFb = (C21272AFb) interfaceC22014AeC;
        this.A05 = c21272AFb;
        mapA0w.put("profile_supports_48khz", c21272AFb.A02 ? "true" : "false");
        try {
            mapA0w.put("min_buffer_available_for_48khz_float", AudioRecord.getMinBufferSize(48000, 12, 4) <= 0 ? "false" : "true");
        } catch (Exception unused) {
        }
        C21272AFb c21272AFb2 = this.A05;
        A54 a54 = c21272AFb2.A00;
        long j = a54.A04;
        int i = a54.A02;
        C201689hd c201689hd = c21272AFb2.A01;
        A54 a542 = c21272AFb2.A00;
        C209519xh c209519xh = new C209519xh(((((j / A5R.A00(i)) / c201689hd.A01) * 1000000) / c201689hd.A05) * 1000, (a542.A04 / A5R.A00(a542.A02)) / Integer.bitCount(a542.A01));
        this.A01 = c209519xh;
        c209519xh.A00 = 64000L;
        c209519xh.A0L = true;
        this.A02 = new C207829td();
        this.A00 = C8E9.A00(null, C8E9.A02, "AudioRecordingThread", -10);
        C8EJ c8ej = this.A0C;
        c8ej.A01("pAT");
        C21121A9d c21121A9d = new C21121A9d(0, interfaceC22086AfT, this, mapA0w);
        Handler handler = this.A0A;
        QQ4 qq4 = new QQ4(handler, c21121A9d);
        C21272AFb c21272AFb3 = this.A05;
        Runnable runnable = this.A0H;
        R2C r2cA00 = qq4.A00(runnable);
        if (c21272AFb3 != null) {
            c8ej.A01("pAP");
            this.A0B.CiV(this.A00, handler, c21272AFb3.A00, new AFN(r2cA00, this, 0));
        }
        C21272AFb c21272AFb4 = this.A05;
        R2C r2cA002 = qq4.A00(runnable);
        if (c21272AFb4 != null) {
            A98 a98 = new A98(this);
            this.A04 = a98;
            C201689hd c201689hd2 = c21272AFb4.A01;
            Handler handler2 = this.A00;
            InterfaceC22331Ajs interfaceC22331Ajs = this.A0D;
            boolean zBXW = interfaceC22331Ajs.BXW(65);
            boolean zBXU = interfaceC22331Ajs.BXU(67);
            QFR qfr = new QFR(this.A0E);
            boolean zBXU2 = interfaceC22331Ajs.BXU(148);
            if (!zBXW) {
                C54343R1q c54343R1q2 = new C54343R1q();
                C8EJ c8ej2 = new C8EJ();
                c54343R1q2.A04 = c8ej2;
                c54343R1q2.A09 = new RLX(c54343R1q2);
                c54343R1q2.A06 = c201689hd2;
                c54343R1q2.A05 = a98;
                c54343R1q2.A03 = handler2;
                c54343R1q2.A07 = interfaceC22331Ajs;
                c54343R1q2.A0B = C0RG.A00;
                c54343R1q2.A08 = qfr;
                c54343R1q2.A0A = zBXU2;
                c8ej2.A01("c");
                c54343R1q = c54343R1q2;
            } else if (zBXU) {
                ?? c51652Ox3 = new C51652Ox3();
                c51652Ox3.A05 = c201689hd2;
                c51652Ox3.A04 = a98;
                c51652Ox3.A03 = handler2;
                c51652Ox3.A06 = interfaceC22331Ajs;
                c51652Ox3.A08 = C0RG.A00;
                c51652Ox3.A07 = qfr;
                c54343R1q = c51652Ox3;
            } else {
                ?? c51653Ox4 = new C51653Ox4();
                c51653Ox4.A05 = c201689hd2;
                c51653Ox4.A04 = a98;
                c51653Ox4.A03 = handler2;
                c51653Ox4.A06 = interfaceC22331Ajs;
                c51653Ox4.A08 = C0RG.A00;
                c51653Ox4.A07 = qfr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51653Ox4.A01 = new RLY(c51653Ox4);
                c51653Ox4.A00 = (((((c201689hd2.A00 / A5R.A00(c201689hd2.A04)) / c201689hd2.A01) * 1000000) / c201689hd2.A05) / 1000) / 2;
                c54343R1q = c51653Ox4;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A03 = c54343R1q;
            c8ej.A01("pAE");
            this.A03.CiW(handler, new C21118A9a(r2cA002, this, 1));
        }
        qq4.A01();
        this.A0K = false;
    }

    @Override // p000X.InterfaceC22248AiS
    public synchronized void D5h(C8EC c8ec) {
        this.A07 = c8ec;
    }

    @Override // p000X.InterfaceC22248AiS
    public void DBe(InterfaceC55800Rpu interfaceC55800Rpu, InterfaceC22202Aha interfaceC22202Aha) {
        C8EJ c8ej = this.A0C;
        c8ej.A01("stAT");
        InterfaceC22229Ai7 interfaceC22229Ai7 = this.A0F;
        interfaceC22229Ai7.Bgh("recording_start_audio_started");
        interfaceC22229Ai7.Bgm(null, "start_recording_audio_started", "AudioRecordingTrack", "", null, null, AbstractC165607oQ.A06(this));
        this.A06 = interfaceC22202Aha;
        this.A0K = false;
        if (this.A03 != null) {
            c8ej.A01("stAE");
            this.A03.DBj(this.A0A, new C21121A9d(1, interfaceC22202Aha, this, interfaceC55800Rpu));
            return;
        }
        c8ej.A01("stAEn");
        release();
        C9TU c9tu = new C9TU(22000, "mAudioEncoder is null while starting");
        interfaceC22229Ai7.Bgm(c9tu, "start_recording_audio_failed", "AudioRecordingTrack", "", "start", null, AbstractC165607oQ.A06(this));
        interfaceC55800Rpu.C3H(c9tu);
    }

    @Override // p000X.InterfaceC22248AiS
    public void DC5(InterfaceC22011Ae9 interfaceC22011Ae9) {
        A98 a98 = this.A04;
        if (a98 != null) {
            a98.A00 = interfaceC22011Ae9;
        }
        this.A0K = true;
        this.A0J = false;
    }

    @Override // p000X.InterfaceC22248AiS
    public void DD9(InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A0I = 0;
        if (!this.A09) {
            InterfaceC22229Ai7 interfaceC22229Ai7 = this.A0F;
            interfaceC22229Ai7.Bgh("recording_stop_audio_started");
            interfaceC22229Ai7.Bgm(null, "stop_recording_audio_started", "AudioRecordingTrack", "", null, null, AbstractC165607oQ.A06(this));
        }
        this.A0K = false;
        this.A0J = false;
        this.A06 = null;
        C8EJ c8ej = this.A0C;
        c8ej.A01("sAT");
        AFN afn = new AFN(interfaceC55800Rpu, this, 1);
        R5Z r5z = new R5Z(this.A0A, new C9TU(20000, "Timeout while removeOutput from AudioPipelineRecorder"), afn, this.A0D.Agb(1008));
        c8ej.A01("roAP");
        this.A0B.CpM(r5z, r5z.A00());
    }

    @Override // p000X.InterfaceC22248AiS
    public void release() {
        C8EJ c8ej = this.A0C;
        c8ej.A01("rAT");
        this.A05 = null;
        this.A08 = false;
        c8ej.A01("rAP");
        this.A0B.release();
        this.A0I = 3;
        if (this.A04 != null) {
            this.A04 = null;
        }
        if (this.A03 != null) {
            c8ej.A01("rAE");
            this.A03.DDC(this.A0A, A0L);
            this.A03 = null;
        }
        this.A0I = 4;
        C8E9.A01(this.A00, true, false);
        this.A00 = null;
        this.A09 = true;
        this.A0I = 5;
    }
}
