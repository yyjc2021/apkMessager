package p000X;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import java.io.File;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import redex.C$StoreFenceHelper;

/* renamed from: X.8E4 */
/* loaded from: classes5.dex */
public final class C8E4 {
    public int A00;
    public Handler A02;
    public InterfaceC22174Ah2 A03;
    public C8EC A04;
    public final Handler A07;
    public final InterfaceC22331Ajs A08;
    public final InterfaceC22229Ai7 A09;
    public volatile InterfaceC22228Ai6 A0C;
    public Integer A05 = C0RG.A0u;
    public long A01 = 0;
    public final C8E5 A0B = new C8E5();
    public final C8E6 A0A = new C8E6(this);
    public Map A06 = new HashMap();

    public C8E4(Handler handler, InterfaceC22331Ajs interfaceC22331Ajs, InterfaceC22229Ai7 interfaceC22229Ai7) {
        this.A07 = handler;
        this.A09 = interfaceC22229Ai7;
        this.A08 = interfaceC22331Ajs;
        this.A03 = new C8E7(interfaceC22229Ai7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A00(InterfaceC22086AfT interfaceC22086AfT, C8E4 c8e4, List list) throws InterruptedException {
        C8E7 c8e7;
        Integer num = c8e4.A05;
        Integer num2 = C0RG.A0u;
        if (num != num2 && num != C0RG.A01) {
            c8e4.A07(new AFY(interfaceC22086AfT, c8e4, 2));
            return;
        }
        if (num == num2) {
            Iterator itA0u = C18O.A0u(c8e4.A06);
            while (itA0u.hasNext()) {
                ((InterfaceC22248AiS) itA0u.next()).release();
            }
        }
        A03(c8e4, C0RG.A00);
        InterfaceC22331Ajs interfaceC22331Ajs = c8e4.A08;
        if (interfaceC22331Ajs.BXU(137) && interfaceC22331Ajs.BXU(139)) {
            InterfaceC22229Ai7 interfaceC22229Ai7 = c8e4.A09;
            long jAoS = interfaceC22331Ajs.AoS(30) * 1000000;
            C24750yX.A0G(interfaceC22229Ai7, 1);
            C21275AFe c21275AFe = new C21275AFe();
            c21275AFe.A01 = interfaceC22229Ai7;
            c21275AFe.A00 = jAoS;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c8e7 = c21275AFe;
        } else {
            c8e7 = new C8E7(c8e4.A09);
        }
        c8e4.A03 = c8e7;
        QQ4 qq4 = new QQ4(c8e4.A02, new C21120A9c(new C21118A9a(interfaceC22086AfT, c8e4, 2), interfaceC22086AfT, c8e4, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC22014AeC interfaceC22014AeC = (InterfaceC22014AeC) it.next();
            InterfaceC22248AiS interfaceC22248AiS = (InterfaceC22248AiS) c8e4.A06.get(interfaceC22014AeC.BLP());
            if (interfaceC22248AiS != null) {
                interfaceC22248AiS.D5h(c8e4.A04);
                interfaceC22248AiS.CiX(qq4.A00(new RunnableC21576ASa(interfaceC22248AiS, c8e4)), interfaceC22014AeC);
            }
        }
        qq4.A01();
    }

    public static void A01(InterfaceC22229Ai7 interfaceC22229Ai7, String str, Map map) {
        interfaceC22229Ai7.A8h(str, String.valueOf(map.get(str)));
    }

    public static void A02(C8E4 c8e4, long j, long j2, long j3, long j4, long j5, long j6) {
        InterfaceC22229Ai7 interfaceC22229Ai7 = c8e4.A09;
        interfaceC22229Ai7.A8h("audio_timestamps_enabled", String.valueOf(c8e4.A08.BXU(137)));
        interfaceC22229Ai7.A8h("muxer_video_duration", String.valueOf(j5));
        interfaceC22229Ai7.A8h("muxer_audio_duration", String.valueOf(j));
        interfaceC22229Ai7.A8h("muxer_video_frame_count", String.valueOf(j6));
        interfaceC22229Ai7.A8h("muxer_audio_frame_count", String.valueOf(j2));
        interfaceC22229Ai7.A8h("muxer_audio_start_after_video_ms", String.valueOf(j4));
        interfaceC22229Ai7.A8h("muxer_audio_end_after_video_ms", String.valueOf(j3));
    }

    public static void A03(C8E4 c8e4, Integer num) {
        c8e4.A05 = num;
        c8e4.A09.D3s(AbstractC52934Pvw.A00(num));
    }

    public String A04() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator itA0v = C18O.A0v(this.A06);
        while (itA0v.hasNext()) {
            sbA0k.append(itA0v.next());
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        }
        return sbA0k.toString();
    }

    public HashMap A05() {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA0u = C18O.A0u(this.A06);
        while (itA0u.hasNext()) {
            mapA0w.putAll(((InterfaceC22248AiS) itA0u.next()).Ail());
        }
        C8EC c8ec = this.A04;
        HashMap map = new HashMap(1);
        map.put("recording_muxer_stop_progress", String.valueOf(c8ec.A0N[0]));
        mapA0w.putAll(map);
        mapA0w.put("recording_contrl_stop_progress", String.valueOf(this.A00));
        this.A03.ATv(mapA0w);
        return mapA0w;
    }

    public void A06(AbstractC52316PkX abstractC52316PkX) {
        InterfaceC22228Ai6 interfaceC22228Ai6 = this.A0C;
        if (interfaceC22228Ai6 == null) {
            this.A09.Bgm(abstractC52316PkX, "recording_controller_error", "RecordingThreadController", A04(), "notifyOnDifferentThreadCaptureFailed", null, AbstractC165607oQ.A06(this));
            return;
        }
        this.A0C = null;
        abstractC52316PkX.A05(A05());
        abstractC52316PkX.A04("audio_timestamps_enabled", String.valueOf(this.A08.BXU(137)));
        C8EC c8ec = this.A04;
        long j = (c8ec.A0H - c8ec.A0F) / 1000;
        long j2 = (c8ec.A0I - c8ec.A0G) / 1000;
        long j3 = c8ec.A0C;
        long j4 = c8ec.A0E;
        long j5 = (c8ec.A0F - c8ec.A0G) / 1000;
        long j6 = (c8ec.A0H - c8ec.A0I) / 1000;
        Map map = abstractC52316PkX.mExtras;
        if (map != null) {
            map.put("muxer_video_duration", String.valueOf(j2));
            map.put("muxer_audio_duration", String.valueOf(j));
            map.put("muxer_video_frame_count", String.valueOf(j4));
            map.put("muxer_audio_frame_count", String.valueOf(j3));
            map.put("muxer_audio_start_after_video_ms", String.valueOf(j5));
            map.put("muxer_audio_end_after_video_ms", String.valueOf(j6));
        }
        C8EC c8ec2 = this.A04;
        long j7 = (c8ec2.A0H - c8ec2.A0F) / 1000;
        long j8 = (c8ec2.A0I - c8ec2.A0G) / 1000;
        A02(this, j7, c8ec2.A0C, (c8ec2.A0H - c8ec2.A0I) / 1000, (c8ec2.A0F - c8ec2.A0G) / 1000, j8, c8ec2.A0E);
        Map map2 = abstractC52316PkX.mExtras;
        if (map2 != null) {
            InterfaceC22229Ai7 interfaceC22229Ai7 = this.A09;
            A01(interfaceC22229Ai7, "synchronizer_tthd", map2);
            A01(interfaceC22229Ai7, "synchronizer_have_data_ts_diff_ms", map2);
            A01(interfaceC22229Ai7, "synchronizer_audio_catchup_amount_ms", map2);
            A01(interfaceC22229Ai7, "synchronizer_video_catchup_amount_ms", map2);
            A01(interfaceC22229Ai7, "recording_sync_num_processed_audio", map2);
            A01(interfaceC22229Ai7, "recording_sync_num_processed_video", map2);
            A01(interfaceC22229Ai7, "recording_sync_time_since_audio_heartbeat", map2);
            A01(interfaceC22229Ai7, "recording_sync_time_since_video_heartbeat", map2);
        }
        this.A07.post(new AU6(abstractC52316PkX, interfaceC22228Ai6, this));
    }

    public void A07(InterfaceC22013AeB interfaceC22013AeB) throws InterruptedException {
        A08(new AFY(interfaceC22013AeB, this, 1));
    }

    public void A08(final InterfaceC22013AeB interfaceC22013AeB) throws InterruptedException {
        Integer num;
        Integer num2 = this.A05;
        if (num2 == C0RG.A0u || num2 == (num = C0RG.A0j)) {
            interfaceC22013AeB.C61();
            return;
        }
        if (num2 == C0RG.A01) {
            A03(this, num);
            A07(new InterfaceC22013AeB() { // from class: X.AFV
                @Override // p000X.InterfaceC22013AeB
                public final void C61() {
                    interfaceC22013AeB.C61();
                }
            });
            return;
        }
        C8E5 c8e5 = this.A0B;
        c8e5.A00 = this.A04;
        Thread threadCurrentThread = Thread.currentThread();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
        if (!c8e5.equals(uncaughtExceptionHandler)) {
            c8e5.A01 = uncaughtExceptionHandler;
            threadCurrentThread.setUncaughtExceptionHandler(c8e5);
        }
        if (this.A09.Any().B7f().equals("instagram_note")) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.A01;
            InterfaceC22331Ajs interfaceC22331Ajs = this.A08;
            long jAoS = ((C90R) interfaceC22331Ajs).AoS(14);
            if (this.A01 > 0 && jElapsedRealtime > 0 && jElapsedRealtime < jAoS && interfaceC22331Ajs.BXU(115) && jAoS > 0) {
                if (jAoS > 86400000) {
                    throw AnonymousClass001.A0T("VideoRecording_Min_Duration_Ms > 86400000");
                }
                try {
                    Thread.sleep(jAoS - jElapsedRealtime);
                } catch (InterruptedException unused) {
                }
            }
        }
        this.A00 = 0;
        A03(this, num);
        if (this.A08.BXU(113)) {
            C8EC c8ec = this.A04;
            c8ec.A0N[0] = -1;
            c8ec.A08.removeCallbacks(c8ec.A0B);
        }
        C209439xZ c209439xZ = new C209439xZ(new AFN(interfaceC22013AeB, this, 2), this.A02);
        Iterator itA0u = C18O.A0u(this.A06);
        while (itA0u.hasNext()) {
            InterfaceC22248AiS interfaceC22248AiS = (InterfaceC22248AiS) itA0u.next();
            if (interfaceC22248AiS.BW2()) {
                interfaceC22248AiS.DD9(c209439xZ.A00());
            }
        }
        this.A00 = 1;
        c209439xZ.A01();
    }

    public void A09(InterfaceC22013AeB interfaceC22013AeB, C52667PrK c52667PrK, InterfaceC22228Ai6 interfaceC22228Ai6) throws InterruptedException {
        this.A09.Bgh("recording_start_requested");
        Integer num = this.A05;
        if (num == C0RG.A0Y) {
            A06(new C9TU(20000, AbstractC50862Ofx.A00(169)));
            interfaceC22013AeB.C61();
            return;
        }
        if (num != C0RG.A01) {
            A07(new AFX(interfaceC22013AeB, this, num));
            return;
        }
        A03(this, C0RG.A0C);
        this.A01 = 0L;
        this.A0C = interfaceC22228Ai6;
        C209439xZ c209439xZ = new C209439xZ(new AFN(interfaceC22013AeB, this, 3), this.A02);
        C8EC c8ec = this.A04;
        AFM afmA00 = c209439xZ.A00();
        C207149sB c207149sB = new C207149sB(interfaceC22013AeB, this);
        c8ec.A00 = afmA00;
        c8ec.A02 = c207149sB;
        c8ec.A01 = c52667PrK;
        HashMap map = c8ec.A04;
        Preconditions.checkNotNull(map);
        C8EM c8em = C8EM.AUDIO;
        InterfaceC22244AiO r78 = map.get(c8em) != null ? new R78() : new R77();
        c8ec.A06 = false;
        if (!c8ec.A09.AoU(3).isEmpty()) {
            File parentFile = c52667PrK.A02.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            } else {
                C8EC.A00(afmA00, c8ec, null, "Muxer has video output file directory null", 21004);
            }
        }
        InterfaceC22229Ai7 interfaceC22229Ai7 = c8ec.A0A;
        File file = c52667PrK.A02;
        String absolutePath = file.getAbsolutePath();
        HashMap map2 = c8ec.A04;
        Preconditions.checkNotNull(map2);
        InterfaceC22012AeA interfaceC22012AeA = (InterfaceC22012AeA) map2.get(c8em);
        HashMap map3 = c8ec.A04;
        Preconditions.checkNotNull(map3);
        InterfaceC22012AeA interfaceC22012AeA2 = (InterfaceC22012AeA) map3.get(C8EM.VIDEO);
        Integer num2 = c52667PrK.A03;
        A1H a1h = new A1H();
        a1h.A03 = interfaceC22229Ai7;
        a1h.A02 = c52667PrK;
        a1h.A04 = r78;
        a1h.A06 = absolutePath;
        a1h.A00 = interfaceC22012AeA;
        a1h.A01 = interfaceC22012AeA2;
        if (interfaceC22012AeA != null && interfaceC22012AeA2 != null) {
            a1h.A07 = new CountDownLatch(2);
        }
        a1h.A09 = false;
        a1h.A0C = false;
        a1h.A0D = false;
        a1h.A05 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c8ec.A03 = new C209449xa(c52667PrK, a1h);
        c8ec.A0K = false;
        c8ec.A0L = false;
        c8ec.A0J = false;
        c8ec.A0F = 0L;
        c8ec.A05.set(false);
        interfaceC22229Ai7.Bgm(null, "start_recording_muxer_prepared", "AvRecordingTrackMuxer", "", null, null, AbstractC165607oQ.A06(c8ec));
        interfaceC22229Ai7.Bgh("recording_prepare_muxer_finished");
        file.getAbsolutePath();
        c8ec.A00.onSuccess();
        this.A03.DCp(c209439xZ, interfaceC22013AeB);
        c209439xZ.A01();
    }
}
