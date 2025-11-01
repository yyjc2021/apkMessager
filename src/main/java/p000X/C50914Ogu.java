package p000X;

import android.os.SystemClock;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ogu */
/* loaded from: classes10.dex */
public final class C50914Ogu implements InterfaceC56032Rue {
    public long A00;
    public long A01;
    public C50974Ohu A02;
    public InterfaceC55968RtR A03;
    public C6PD A04;
    public C6PD A05;
    public String A06;
    public String A07;
    public long A08;
    public InterfaceC56046Ruu A09;
    public final C50935OhH A0A;
    public final InterfaceC22337Ajy A0B;
    public final C6JS A0C;
    public final C50915Ogv A0D;
    public final C115415bo A0E;
    public final InterfaceC12540aG A0I;
    public final C50992OiC A0J;
    public final InterfaceC90244Iz A0L;
    public final C0K4 A0H = AnonymousClass016.A00(C0RG.A0C, new C50888OgQ(this, 33));
    public final C50965Ohl A0K = new C50965Ohl();
    public final AtomicBoolean A0M = AbstractC36435HSq.A1K(false);
    public final AtomicLong A0O = new AtomicLong(0);
    public final AtomicBoolean A0G = AbstractC36435HSq.A1K(false);
    public final ConcurrentLinkedQueue A0F = new ConcurrentLinkedQueue();
    public final AtomicBoolean A0N = AbstractC36435HSq.A1K(false);

    public C50914Ogu(InterfaceC12540aG interfaceC12540aG, C50935OhH c50935OhH, InterfaceC22337Ajy interfaceC22337Ajy, C6JS c6js, C50992OiC c50992OiC, C115415bo c115415bo, InterfaceC90244Iz interfaceC90244Iz) {
        this.A0I = interfaceC12540aG;
        this.A0J = c50992OiC;
        this.A0E = c115415bo;
        this.A0A = c50935OhH;
        this.A0B = interfaceC22337Ajy;
        this.A0C = c6js;
        this.A0L = interfaceC90244Iz;
        this.A0D = new C50915Ogv(c50992OiC, c115415bo);
    }

    public static final C51611OwH A00(C50914Ogu c50914Ogu) {
        C51611OwH c51611OwHBAY;
        InterfaceC55968RtR interfaceC55968RtR = c50914Ogu.A03;
        if (interfaceC55968RtR != null && (c51611OwHBAY = interfaceC55968RtR.BAY()) != null) {
            return c51611OwHBAY;
        }
        long j = c50914Ogu.A00;
        C51611OwH c51611OwH = new C51611OwH();
        c51611OwH.A07("current_watching_module", "video");
        c51611OwH.A06("media_id", Long.valueOf(j));
        c51611OwH.A01(EnumC50964Ohk.ORGANIC, "tracking_type");
        return c51611OwH;
    }

    public static final Double A01(String str) {
        List listA0w;
        String str2;
        List listA0w2;
        String str3;
        if (str == null || (listA0w = C18O.A0w(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) == null || (str2 = (String) AbstractC12100Xa.A0X(listA0w)) == null || (listA0w2 = C18O.A0w(str2, ":", 0)) == null || (str3 = (String) AbstractC12100Xa.A0X(listA0w2)) == null) {
            return null;
        }
        return Double.valueOf(Double.parseDouble(str3));
    }

    public static final String A02(C50914Ogu c50914Ogu) {
        C6JT c6jtAx6;
        String str;
        InterfaceC55968RtR interfaceC55968RtR = c50914Ogu.A03;
        if (interfaceC55968RtR == null || (c6jtAx6 = interfaceC55968RtR.Ax6()) == null) {
            return "DEFAULT_TOKEN";
        }
        synchronized (c6jtAx6) {
            str = c6jtAx6.A00;
            if (str == null) {
                str = "";
            }
        }
        return str;
    }

    public static final C0GK A03(C6Jh c6Jh) {
        C0GK c0gk = new C0GK();
        int i = 0;
        String[] strArr = {"autoplay_eligible", "autoplay_failure_reasons", "autoplay_setting_value", "data_connection_quality", "debug_reason", "mute_context", "video_play_reason", "audio_derived_content_id", "player_sound_on", "audio_key_source", "playback_speed", "video_width", "video_height", "view_width", "video_type"};
        do {
            String str = strArr[i];
            Object obj = c6Jh.A00.get(str);
            if (obj != null) {
                c0gk.put(str, obj.toString());
            }
            i++;
        } while (i < 15);
        return c0gk.A06();
    }

    public static void A04(Pie pie, C9ZU c9zu, C50914Ogu c50914Ogu, C53860QhX c53860QhX, String str, String str2) {
        String strA02 = str;
        if (str == null) {
            strA02 = A02(c50914Ogu);
        }
        C50974Ohu c50974OhuA00 = c50914Ogu.A0C.A00(c50914Ogu.A02, strA02);
        if (c50974OhuA00 != null) {
            long jAhp = c50914Ogu.A0B.Ahp();
            C51608OwE c51608OwE = new C51608OwE();
            c51608OwE.A07("name", "error_recovery_attempt");
            c51608OwE.A07("type", "error_recovery_attempt");
            c51608OwE.A01(pie, AbstractC165597oP.A00(707));
            c51608OwE.A01(c9zu, AbstractC165597oP.A00(708));
            if (str2 != null) {
                c51608OwE.A07(AbstractC165597oP.A00(460), str2);
            }
            if (c53860QhX != null) {
                EnumC51000OiK enumC51000OiK = c53860QhX.A00;
                c51608OwE.A07("code", enumC51000OiK.toString());
                c51608OwE.A07("error", enumC51000OiK.name());
                c51608OwE.A07("description", c53860QhX.A02);
                c51608OwE.A07("domain", c53860QhX.A01.toString());
                c51608OwE.A07("last_encoding_tag", c50914Ogu.A06);
            }
            C50974Ohu.A02(c51608OwE, c50974OhuA00, "error", strA02, jAhp, c50914Ogu.A01, SystemClock.elapsedRealtime());
        }
    }

    public static final void A05(C50914Ogu c50914Ogu) {
        ConcurrentLinkedQueue concurrentLinkedQueue = c50914Ogu.A0F;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        String strA00 = AbstractC53225Q7y.A00(System.currentTimeMillis(), AnonymousClass001.A0v(concurrentLinkedQueue));
        concurrentLinkedQueue.clear();
        if (strA00 == null || strA00.length() == 0) {
            return;
        }
        C6Jh c6Jh = new C6Jh();
        c6Jh.A07("live_latency_frames", strA00);
        c50914Ogu.A0K(c6Jh);
    }

    public static final void A06(C50914Ogu c50914Ogu) {
        C115415bo c115415bo = c50914Ogu.A0E;
        if (c115415bo.mEnableHeartbeat) {
            long j = c50914Ogu.A0M.get() ? c115415bo.mHeartbeatDelayMsForAds : c115415bo.mHeartbeatDelayMsForOrganic;
            if (j != -1) {
                C6JS c6js = c50914Ogu.A0C;
                c6js.A01();
                InterfaceC22337Ajy interfaceC22337Ajy = c50914Ogu.A0B;
                if (interfaceC22337Ajy.isPlaying() && interfaceC22337Ajy.Bbl()) {
                    String strA02 = A02(c50914Ogu);
                    C50974Ohu c50974OhuA00 = c6js.A00(c50914Ogu.A02, strA02);
                    long jAhp = interfaceC22337Ajy.Ahp();
                    if (c50974OhuA00 != null) {
                        C50974Ohu.A03(c50974OhuA00, "heartbeat", strA02, jAhp, c50914Ogu.A01, SystemClock.elapsedRealtime(), false);
                        c50974OhuA00.A04();
                    }
                    Runnable runnableC50973Oht = c115415bo.mEnableWeakReferenceInHeartbeatRunnable ? (Runnable) c50914Ogu.A0H.getValue() : new RunnableC50973Oht(c50914Ogu);
                    C50935OhH c50935OhH = c50914Ogu.A0A;
                    if (c50935OhH != null) {
                        c50935OhH.A00(runnableC50973Oht, j);
                    }
                }
            }
        }
    }

    public static final void A07(C50914Ogu c50914Ogu, C53860QhX c53860QhX) {
        EnumC51121OkR enumC51121OkR = c53860QhX.A01;
        if (enumC51121OkR == null || enumC51121OkR != EnumC51121OkR.A04) {
            C50974Ohu c50974OhuA00 = c50914Ogu.A0C.A00(c50914Ogu.A02, A02(c50914Ogu));
            if (c50974OhuA00 != null) {
                InterfaceC22337Ajy interfaceC22337Ajy = c50914Ogu.A0B;
                long jAhp = interfaceC22337Ajy.Ahp();
                C51608OwE c51608OwE = new C51608OwE();
                c51608OwE.A07("name", "player_warning");
                c51608OwE.A07("type", "player_warning");
                EnumC51000OiK enumC51000OiK = c53860QhX.A00;
                c51608OwE.A07("code", enumC51000OiK.toString());
                c51608OwE.A07("error", enumC51000OiK.name());
                c51608OwE.A07("description", c53860QhX.A02);
                c51608OwE.A07("domain", enumC51121OkR.toString());
                C50974Ohu.A01(c51608OwE, c50974OhuA00, null, AbstractC50864Ofz.A0s(interfaceC22337Ajy), null, "error", A02(c50914Ogu), null, jAhp, c50914Ogu.A01, SystemClock.elapsedRealtime(), false);
            }
        }
    }

    public static final void A08(C50914Ogu c50914Ogu, C6JQ c6jq, C6JP c6jp) {
        Long lA0b;
        String strA02 = A02(c50914Ogu);
        C50974Ohu c50974OhuA00 = c50914Ogu.A0C.A00(c50914Ogu.A02, strA02);
        if (c50974OhuA00 != null) {
            long j = c6jq.A02;
            if (j > 0) {
                c50914Ogu.A01 = j;
            }
            Long lA0b2 = null;
            if (c50914Ogu.A0E.gen.enable_induced_in_play_stall_config_logging) {
                Integer num = c6jp.A0Y;
                lA0b = num != null ? C18O.A0b(num) : null;
                Integer num2 = c6jp.A0Z;
                if (num2 != null) {
                    lA0b2 = C18O.A0b(num2);
                }
            } else {
                lA0b = null;
            }
            C50974Ohu.A00(null, c50974OhuA00, null, null, null, c6jp.A0X, null, null, null, lA0b, lA0b2, "started_buffering", strA02, null, null, null, null, c6jp.A00(), c6jp.A0p, SystemClock.elapsedRealtime(), false);
            C50915Ogv c50915Ogv = c50914Ogu.A0D;
            boolean zIsPlaying = c50914Ogu.A0B.isPlaying();
            Map map = c50915Ogv.A02;
            QKX qkx = (QKX) map.get(strA02);
            if (qkx == null) {
                qkx = new QKX();
                map.put(strA02, qkx);
            }
            if (qkx.A06.A00 == C0RG.A00 || !zIsPlaying) {
                return;
            }
            C50915Ogv.A00(EnumC51012OiW.A0O, c50915Ogv, strA02);
        }
    }

    public static final void A09(C50914Ogu c50914Ogu, C6JQ c6jq, C6JP c6jp, String str) {
        Long lValueOf;
        C6JS c6js = c50914Ogu.A0C;
        C50974Ohu c50974OhuA00 = c50914Ogu.A02;
        if (c6js.A01.mEnableSendingEventsBasedOnSessionId) {
            c50974OhuA00 = c6js.A00(c50974OhuA00, str);
        }
        if (c50974OhuA00 != null) {
            long j = c6jq.A02;
            if (j > 0) {
                c50914Ogu.A01 = j;
            }
            long jA00 = c6jp.A00();
            long j2 = c50914Ogu.A01;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String strA02 = A02(c50914Ogu);
            if (j > 0) {
                long j3 = j - c6jp.A0F;
                if (j3 < 0) {
                    j3 = 0;
                }
                lValueOf = Long.valueOf(j3);
            } else {
                lValueOf = null;
            }
            C50974Ohu.A01(null, c50974OhuA00, c6jp.A0X, null, lValueOf, "cancelled", strA02, null, jA00, j2, jElapsedRealtime, false);
            c50974OhuA00.A04();
            C50915Ogv c50915Ogv = c50914Ogu.A0D;
            String strA022 = A02(c50914Ogu);
            EnumC51012OiW enumC51012OiW = EnumC51012OiW.A04;
            if (c50915Ogv.A01.mEnablePlaybackStateQplLogger) {
                C50915Ogv.A00(enumC51012OiW, c50915Ogv, strA022);
            }
            C50915Ogv.A01(c50915Ogv, strA022);
        }
    }

    public static final void A0A(C50914Ogu c50914Ogu, C6JQ c6jq, C6JP c6jp, String str) {
        String str2 = str;
        InterfaceC12540aG interfaceC12540aG = c50914Ogu.A0I;
        C115415bo c115415bo = c50914Ogu.A0E;
        C50965Ohl.A00(interfaceC12540aG, A00(c50914Ogu), c115415bo, "client_video_started_playing", null);
        String strA02 = A02(c50914Ogu);
        C6JS c6js = c50914Ogu.A0C;
        C50974Ohu c50974OhuA00 = c6js.A00(c50914Ogu.A02, strA02);
        if (c50974OhuA00 != null) {
            ((C50975Ohv) c50974OhuA00.videoLoggerHandler).A00.A00 = A00(c50914Ogu);
            String str3 = c115415bo.mEnableStartState ? c6js.A02(c50914Ogu.A00, true) ? "started" : "unpaused" : null;
            c50914Ogu.A08 = SystemClock.elapsedRealtime();
            long j = c6jq.A02;
            if (j <= 0) {
                j = c6jp.A0p;
            }
            c50914Ogu.A01 = j;
            long jA00 = c6jp.A00();
            long j2 = c50914Ogu.A01;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            InterfaceC22337Ajy interfaceC22337Ajy = c50914Ogu.A0B;
            C50974Ohu.A00(null, c50974OhuA00, null, null, null, null, AbstractC50864Ofz.A0s(interfaceC22337Ajy), null, null, null, null, "started_playing", strA02, str3, null, null, String.valueOf(interfaceC22337Ajy.B6I()), jA00, j2, jElapsedRealtime, false);
            if (c50914Ogu.A0O.getAndSet(interfaceC22337Ajy.B6I()) != interfaceC22337Ajy.B6I()) {
                InterfaceC55968RtR interfaceC55968RtR = c50914Ogu.A03;
                if ((interfaceC55968RtR != null ? interfaceC55968RtR.B0J() : null) == C0RG.A05) {
                    str2 = null;
                }
                C6Jh c6Jh = new C6Jh();
                if (str2 != null) {
                    c6Jh.A07("fb_manifest_identifier", str2);
                    c6Jh.A07("dash_manifest_identifier", str2);
                }
                c6Jh.A03("is_predictive_playback", Boolean.valueOf(c6jq.A0B));
                String str4 = c6jp.A0q;
                if (str4 != null) {
                    c6Jh.A07("client_latency_setting", str4);
                }
                c6Jh.A03("is_mixed_codec_manifest", Boolean.valueOf(c6jp.A0j));
                int i = c6jp.A07;
                c6Jh.A06("available_qualities_count", C18N.A0l(i));
                c6Jh.A03("is_abr_enabled", Boolean.valueOf(i > 1));
                c50914Ogu.A0K(c6Jh);
                Ok5 ok5 = new Ok5(c50914Ogu);
                C50935OhH c50935OhH = c50914Ogu.A0A;
                if (c50935OhH != null) {
                    c50935OhH.A00(ok5, 0L);
                }
            }
            c50914Ogu.A07 = strA02;
            C50915Ogv c50915Ogv = c50914Ogu.A0D;
            EnumC51012OiW enumC51012OiW = EnumC51012OiW.A0P;
            if (c50915Ogv.A01.mEnablePlaybackStateQplLogger) {
                C50915Ogv.A00(enumC51012OiW, c50915Ogv, strA02);
            }
            c50914Ogu.A0N.set(false);
        }
    }

    public static final void A0B(C50914Ogu c50914Ogu, C6JQ c6jq, C6JP c6jp, String str, long j) {
        C50974Ohu c50974OhuA00;
        Long lValueOf;
        C115415bo c115415bo = c50914Ogu.A0E;
        if ((c115415bo.gen.enable_early_pause_event_to_close_session && c50914Ogu.A0N.get()) || (c50974OhuA00 = c50914Ogu.A0C.A00(c50914Ogu.A02, str)) == null) {
            return;
        }
        long j2 = c6jq.A02;
        if (j2 > 0) {
            c50914Ogu.A01 = j2;
        }
        A05(c50914Ogu);
        if (c115415bo.gen.enable_dropped_frames_metadata) {
            c50914Ogu.A0K(C7V9.A00(c6jp));
        }
        long j3 = c50914Ogu.A01;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InterfaceC22337Ajy interfaceC22337Ajy = c50914Ogu.A0B;
        Long lA0s = AbstractC50864Ofz.A0s(interfaceC22337Ajy);
        Boolean boolValueOf = Boolean.valueOf(c6jp.A01());
        if (j2 > 0) {
            long j4 = j2 - c6jp.A0F;
            if (j4 < 0) {
                j4 = 0;
            }
            lValueOf = Long.valueOf(j4);
        } else {
            lValueOf = null;
        }
        C50974Ohu.A00(null, c50974OhuA00, null, boolValueOf, null, c6jp.A0X, lA0s, lValueOf, null, null, null, "paused", str, null, null, null, String.valueOf(interfaceC22337Ajy.B6I()), j, j3, jElapsedRealtime, false);
        c50974OhuA00.A04();
        C50915Ogv c50915Ogv = c50914Ogu.A0D;
        String strA02 = A02(c50914Ogu);
        C50915Ogv.A00(EnumC51012OiW.A0A, c50915Ogv, strA02);
        C50915Ogv.A01(c50915Ogv, strA02);
        c50914Ogu.A0N.set(true);
    }

    public static final void A0C(C50914Ogu c50914Ogu, C6JQ c6jq, C6JP c6jp, String str, boolean z) {
        C50974Ohu c50974OhuA00 = c50914Ogu.A0C.A00(c50914Ogu.A02, str);
        if (c50974OhuA00 != null) {
            long j = c6jq.A02;
            if (j > 0) {
                c50914Ogu.A01 = j;
            }
            A05(c50914Ogu);
            if (c50914Ogu.A0E.gen.enable_dropped_frames_metadata) {
                c50914Ogu.A0K(C7V9.A00(c6jp));
            }
            C50974Ohu.A03(c50974OhuA00, "completed", str, c6jp.A00(), c50914Ogu.A01, SystemClock.elapsedRealtime(), z);
            c50974OhuA00.A04();
            if (z) {
                c50914Ogu.A08 = SystemClock.elapsedRealtime();
                long j2 = c50914Ogu.A01;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                InterfaceC22337Ajy interfaceC22337Ajy = c50914Ogu.A0B;
                C50974Ohu.A01(null, c50974OhuA00, null, AbstractC50864Ofz.A0s(interfaceC22337Ajy), null, "started_playing", str, String.valueOf(interfaceC22337Ajy.B6I()), 0L, j2, jElapsedRealtime, true);
            }
            C50915Ogv.A00(EnumC51012OiW.A06, c50914Ogu.A0D, A02(c50914Ogu));
            c50914Ogu.A0N.set(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0D(C50914Ogu c50914Ogu, C6PD c6pd, String str) {
        boolean z;
        String strBNV;
        Float fBLp;
        C18510mM c18510mM;
        C18610mX c18610mXA09;
        String str2 = c6pd.mimeType;
        if (str2 != null) {
            z = C24750yX.A0W("video", 1, str2);
        }
        String str3 = c6pd.mimeType;
        boolean z2 = str3 != null && C24750yX.A0W("audio", 1, str3);
        c50914Ogu.A06 = c6pd.fbEncodingTag;
        C6PD c6pd2 = c50914Ogu.A04;
        String str4 = c6pd2 != null ? c6pd2.f385id : null;
        String str5 = c6pd.f385id;
        if (AbstractC18140lj.A0c(str4, str5, false)) {
            return;
        }
        C6PD c6pd3 = c50914Ogu.A05;
        if (AbstractC18140lj.A0c(c6pd3 != null ? c6pd3.f385id : null, str5, false)) {
            return;
        }
        if ((z || z2) && (!str5.equals(ConstantsKt.CAMERA_ID_FRONT))) {
            if (z2) {
                c50914Ogu.A04 = c6pd;
            }
            if (z) {
                c50914Ogu.A05 = c6pd;
            }
            InterfaceC55968RtR interfaceC55968RtR = c50914Ogu.A03;
            String str6 = null;
            String str7 = str5;
            if ((interfaceC55968RtR != null ? interfaceC55968RtR.B0J() : null) == C0RG.A05) {
                str7 = null;
            }
            C10610Qo c10610QoA00 = C03L.A00(str5, AbstractC22352AkD.A0y("mpd_qe=(.*?)\\)"));
            if (c10610QoA00 != null && (c18510mM = c10610QoA00.A02) != null && (c18610mXA09 = c18510mM.A09(1)) != null) {
                str6 = c18610mXA09.A00;
            }
            if (z) {
                C6Jh c6Jh = new C6Jh();
                if (str7 != null) {
                    c6Jh.A07("representation_id", str7);
                    c6Jh.A07("video_representation_id", str7);
                }
                int i = c6pd.bitrate;
                if (i > 0) {
                    c6Jh.A06("encoded_bitrate_client_side", C18N.A0l(i));
                }
                Double dA01 = A01(c6pd.fbUnifiedUploadResolutionMos);
                if (dA01 != null || ((fBLp = c50914Ogu.A0B.BLp()) != null && (dA01 = Double.valueOf(fBLp.floatValue())) != null)) {
                    c6Jh.A04("unified_upload_mos_client_side", Double.valueOf(dA01.doubleValue()));
                }
                Double dA012 = A01(c6pd.fbPlaybackResolutionMos);
                if (dA012 != null) {
                    c6Jh.A04("playback_resolution_mos", Double.valueOf(dA012.doubleValue()));
                }
                String str8 = c50914Ogu.A06;
                if (str8 != null) {
                    c6Jh.A07("encoding_tag_video", str8);
                }
                if (str6 != null) {
                    c6Jh.A07("mpd_qe_experiment", str6);
                }
                InterfaceC55968RtR interfaceC55968RtR2 = c50914Ogu.A03;
                if (interfaceC55968RtR2 != null && (strBNV = interfaceC55968RtR2.BNV(str)) != null) {
                    c6Jh.A07("resource_url", strBNV);
                }
                c50914Ogu.A0K(c6Jh);
            }
            if (z2) {
                C6Jh c6Jh2 = new C6Jh();
                if (str7 != null) {
                    c6Jh2.A07("audio_representation_id", str7);
                }
                int i2 = c6pd.bitrate;
                if (i2 > 0) {
                    c6Jh2.A06("encoded_bitrate_client_side", C18N.A0l(i2));
                }
                String str9 = c50914Ogu.A06;
                if (str9 != null) {
                    c6Jh2.A07("encoding_tag_audio", str9);
                }
                c50914Ogu.A0K(c6Jh2);
            }
        }
    }

    public static final void A0E(C50914Ogu c50914Ogu, C6JP c6jp) {
        Integer num;
        InterfaceC12540aG interfaceC12540aG = c50914Ogu.A0I;
        C115415bo c115415bo = c50914Ogu.A0E;
        C50965Ohl.A00(interfaceC12540aG, A00(c50914Ogu), c115415bo, "client_video_requested_playing", null);
        String strA02 = A02(c50914Ogu);
        C6JS c6js = c50914Ogu.A0C;
        C50974Ohu c50974OhuA00 = c6js.A00(c50914Ogu.A02, strA02);
        if (c50974OhuA00 != null) {
            String str = c115415bo.mEnableStartState ? c6js.A02(c50914Ogu.A00, false) ? "started" : "unpaused" : null;
            Boolean bool = (!c115415bo.gen.enable_is_preloaded_logging || c6jp == null) ? null : c6jp.A0W;
            long j = c50914Ogu.A01;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            InterfaceC22337Ajy interfaceC22337Ajy = c50914Ogu.A0B;
            C50974Ohu.A00(null, c50974OhuA00, null, null, bool, null, AbstractC50864Ofz.A0s(interfaceC22337Ajy), null, (c6jp == null || (num = c6jp.A0a) == null) ? null : C18O.A0b(num), null, null, "requested_playing", strA02, str, null, null, String.valueOf(interfaceC22337Ajy.B6I()), 0L, j, jElapsedRealtime, false);
            C50915Ogv c50915Ogv = c50914Ogu.A0D;
            EnumC51012OiW enumC51012OiW = EnumC51012OiW.A0K;
            if (c50915Ogv.A01.mEnablePlaybackStateQplLogger) {
                C50915Ogv.A00(enumC51012OiW, c50915Ogv, strA02);
            }
            c50914Ogu.A0N.set(false);
        }
    }

    public static final void A0F(C50914Ogu c50914Ogu, C6JP c6jp, long j, boolean z) {
        Long lA0b;
        String strA02 = A02(c50914Ogu);
        Long lA0b2 = null;
        C50974Ohu c50974OhuA00 = c50914Ogu.A0C.A00(c50914Ogu.A02, strA02);
        if (c50974OhuA00 != null) {
            if (c50914Ogu.A0E.gen.enable_induced_in_play_stall_config_logging) {
                Integer num = c6jp.A0Y;
                lA0b = num != null ? C18O.A0b(num) : null;
                Integer num2 = c6jp.A0Z;
                if (num2 != null) {
                    lA0b2 = C18O.A0b(num2);
                }
            } else {
                lA0b = null;
            }
            C50974Ohu.A00(null, c50974OhuA00, Boolean.valueOf(z), null, null, null, null, null, null, lA0b, lA0b2, "stopped_buffering", strA02, null, null, null, null, j, c50914Ogu.A01, SystemClock.elapsedRealtime(), false);
            C50915Ogv c50915Ogv = c50914Ogu.A0D;
            boolean zIsPlaying = c50914Ogu.A0B.isPlaying();
            Map map = c50915Ogv.A02;
            QKX qkx = (QKX) map.get(strA02);
            if (qkx == null) {
                qkx = new QKX();
                map.put(strA02, qkx);
            }
            if (qkx.A06.A00 == C0RG.A01 || !zIsPlaying) {
                return;
            }
            C50915Ogv.A00(EnumC51012OiW.A0N, c50915Ogv, strA02);
        }
    }

    public static final void A0G(C50914Ogu c50914Ogu, String str) {
        String strA02 = A02(c50914Ogu);
        C50974Ohu c50974OhuA00 = c50914Ogu.A0C.A00(c50914Ogu.A02, strA02);
        if (c50974OhuA00 != null) {
            InterfaceC22337Ajy interfaceC22337Ajy = c50914Ogu.A0B;
            C50974Ohu.A00(null, c50974OhuA00, null, null, null, null, AbstractC50864Ofz.A0s(interfaceC22337Ajy), null, null, null, null, "requested_seek", strA02, null, str, null, String.valueOf(interfaceC22337Ajy.B6I()), interfaceC22337Ajy.Ahp(), c50914Ogu.A01, SystemClock.elapsedRealtime(), false);
        }
    }

    private final void A0H(C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str) {
        C50974Ohu c50974OhuA00;
        Long lValueOf;
        if ((this.A0E.mEnableSuppressingError && this.A0G.getAndSet(false)) || (c50974OhuA00 = this.A0C.A00(this.A02, str)) == null) {
            return;
        }
        long jAhp = this.A0B.Ahp();
        C51608OwE c51608OwE = new C51608OwE();
        String strA00 = C18M.A00(411);
        c51608OwE.A07("name", strA00);
        c51608OwE.A07("type", strA00);
        EnumC51000OiK enumC51000OiK = c53860QhX.A00;
        String string = enumC51000OiK.toString();
        c51608OwE.A07("code", string);
        c51608OwE.A07("error", enumC51000OiK.name());
        String str2 = c53860QhX.A02;
        c51608OwE.A07("description", str2);
        String string2 = c53860QhX.A01.toString();
        c51608OwE.A07("domain", string2);
        c51608OwE.A07("last_encoding_tag", this.A06);
        long j = c6jq.A02;
        if (j > 0) {
            this.A01 = j;
        }
        long j2 = this.A01;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (j > 0) {
            long j3 = j - c6jp.A0F;
            if (j3 < 0) {
                j3 = 0;
            }
            lValueOf = Long.valueOf(j3);
        } else {
            lValueOf = null;
        }
        C50974Ohu.A01(c51608OwE, c50974OhuA00, null, null, lValueOf, "error", str, null, jAhp, j2, jElapsedRealtime, false);
        c50974OhuA00.A04();
        C50915Ogv c50915Ogv = this.A0D;
        String strA02 = A02(this);
        C24750yX.A0B(str2);
        C18P.A1J(string, string2);
        C50915Ogv.A00(EnumC51012OiW.A0B, c50915Ogv, strA02);
        C50992OiC c50992OiC = c50915Ogv.A00;
        if (c50992OiC != null) {
            int iHashCode = strA02.hashCode();
            c50992OiC.A00(iHashCode, AbstractC93724aA.A00(245), string);
            c50992OiC.A00(iHashCode, AbstractC44809L6o.A00(222), str2);
            c50992OiC.A00(iHashCode, "ERROR_DOMAIN", string2);
        }
        C50915Ogv.A01(c50915Ogv, strA02);
    }

    public static boolean A0I(C50914Ogu c50914Ogu, Object obj, int i) {
        C24750yX.A0G(obj, i);
        return c50914Ogu.A0E.mEnableMoveOffListenerDispatcher;
    }

    public void A0J(long j, String str, String str2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.A08;
        C115415bo c115415bo = this.A0E;
        boolean zA1T = C18O.A1T((jElapsedRealtime > c115415bo.mRequestedPauseThresholdMs ? 1 : (jElapsedRealtime == c115415bo.mRequestedPauseThresholdMs ? 0 : -1)));
        if (!c115415bo.mEnableMoveOffListenerDispatcher || zA1T) {
            InterfaceC22337Ajy interfaceC22337Ajy = this.A0B;
            C6JP c6jpBDK = interfaceC22337Ajy.BDK();
            if (c115415bo.gen.enable_dropped_frames_metadata && c6jpBDK != null) {
                A05(this);
                A0K(C7V9.A00(c6jpBDK));
            }
            String strA02 = this.A07;
            if (strA02 == null) {
                strA02 = A02(this);
            }
            C50915Ogv c50915Ogv = this.A0D;
            EnumC51012OiW enumC51012OiW = EnumC51012OiW.A0J;
            if (c50915Ogv.A01.mEnablePlaybackStateQplLogger) {
                C50915Ogv.A00(enumC51012OiW, c50915Ogv, strA02);
            }
            C50915Ogv.A01(c50915Ogv, strA02);
            C50974Ohu c50974OhuA00 = this.A0C.A00(this.A02, strA02);
            if (c50974OhuA00 != null) {
                C50974Ohu.A00(null, c50974OhuA00, null, null, null, null, AbstractC50864Ofz.A0s(interfaceC22337Ajy), null, null, null, null, "requested_pause", strA02, null, str, str, null, j, this.A01, SystemClock.elapsedRealtime(), false);
                if (c115415bo.mEnableReportEventsOnRequestedPause) {
                    c50974OhuA00.A04();
                }
                if (!c115415bo.gen.enable_early_pause_event_to_close_session || c6jpBDK == null || str2 == null) {
                    return;
                }
                C6JQ c6jq = C6JQ.A0D;
                C24750yX.A0D(c6jq);
                A0B(this, c6jq, c6jpBDK, str2, j);
            }
        }
    }

    public final void A0K(C6Jh c6Jh) {
        if (c6Jh != null) {
            String strA02 = A02(this);
            C50974Ohu c50974OhuA00 = this.A0C.A00(this.A02, strA02);
            long jAhp = this.A0B.Ahp();
            this.A0D.A02(strA02, A03(c6Jh));
            if (c50974OhuA00 != null) {
                long j = this.A01;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                c50974OhuA00.A01.offer(new QLD(c6Jh, strA02, jElapsedRealtime, jElapsedRealtime + c50974OhuA00.A02.getAndIncrement(), jAhp, j));
            }
        }
    }

    public final void A0L(InterfaceC56046Ruu interfaceC56046Ruu, InterfaceC55968RtR interfaceC55968RtR, long j, boolean z) {
        String str;
        String string;
        C50992OiC c50992OiC;
        C51611OwH c51611OwHBAY;
        Object obj;
        if (interfaceC55968RtR != null) {
            C115415bo c115415bo = this.A0E;
            C24750yX.A0C(c115415bo.mNotAllowedProviders);
            switch (interfaceC55968RtR.B0J().intValue()) {
                case 1:
                    str = "IG_FEED_PROVIDER";
                    break;
                case 2:
                    str = "IG_STORY_PROVIDER";
                    break;
                case 3:
                    str = "IG_STORY_DPA_SHOWCASE_PROVIDER";
                    break;
                case 4:
                    str = "IG_REELS_CLIP_PROVIDER";
                    break;
                case 5:
                    str = "IG_BROADCAST_PROVIDER";
                    break;
                case 6:
                    str = "IG_IGTV_PROVIDER";
                    break;
                case 7:
                    str = "IG_BK_PROVIDER";
                    break;
                case 8:
                    str = "IG_DISCOVERY_PROVIDER";
                    break;
                case 9:
                    str = "IG_CLIPS_MIDCARD_PROVIDER";
                    break;
                case 10:
                    str = "IG_CLIPS_MULTIADS_PROVIDER";
                    break;
                case 11:
                    str = "LITE_PROVIDER";
                    break;
                case 12:
                    str = "FB_PROVIDER";
                    break;
                case 13:
                    str = "IG_DIRECT_PRIVACY_AWARE_PROVIDER";
                    break;
                case 14:
                    str = "IG_MEDIA_METADATA_PROVIDER";
                    break;
                case 15:
                    str = "IG_MUSIC_PROVIDER";
                    break;
                case 16:
                    str = "IG_COWATCH";
                    break;
                case 17:
                    str = "VIDEO_PRIMITIVE_COMPONENT";
                    break;
                case 18:
                    str = "OC_HERO_PROVIDER";
                    break;
                case 19:
                    str = "IG_WEARABLES_PROVIDER";
                    break;
                case 20:
                    str = "IG_HIGHLIGHT_IN_FEED_DATA_PROVIDER";
                    break;
                default:
                    str = "NO_OP_PROVIDER";
                    break;
            }
            if (!AbstractC18130li.A0V(r2, str, false)) {
                this.A00 = j;
                this.A0M.set(z);
                this.A0N.set(false);
                if (c115415bo.mDebugEventEnabled) {
                    this.A09 = interfaceC56046Ruu;
                }
                this.A03 = interfaceC55968RtR;
                C6Jh c6JhAt4 = null;
                C51611OwH c51611OwHBAY2 = interfaceC55968RtR.BAY();
                String strA01 = this.A0K.A01(c51611OwHBAY2, this.A00);
                InterfaceC12540aG interfaceC12540aG = this.A0I;
                C50965Ohl.A00(interfaceC12540aG, c51611OwHBAY2, c115415bo, "client_metadata_provider_setup", strA01);
                long j2 = this.A00;
                C50935OhH c50935OhH = this.A0A;
                InterfaceC90244Iz interfaceC90244Iz = this.A0L;
                C52598Pq5 c52598Pq5 = new C52598Pq5();
                c52598Pq5.A00 = c51611OwHBAY2;
                c52598Pq5.A01 = new C50965Ohl();
                c52598Pq5.A02 = c115415bo;
                c52598Pq5.A03 = interfaceC90244Iz;
                this.A02 = new C50974Ohu(c51611OwHBAY2, c50935OhH, interfaceC56046Ruu, new C50975Ohv(interfaceC12540aG, c52598Pq5), c115415bo, j2);
                C6JS c6js = this.A0C;
                String strA02 = A02(this);
                long j3 = this.A00;
                InterfaceC56046Ruu interfaceC56046Ruu2 = this.A09;
                c6js.A04.set(strA02);
                C50935OhH c50935OhH2 = c6js.A00;
                C52598Pq5 c52598Pq52 = new C52598Pq5();
                c52598Pq52.A00 = c51611OwHBAY2;
                c52598Pq52.A01 = new C50965Ohl();
                c52598Pq52.A02 = c115415bo;
                c52598Pq52.A03 = interfaceC90244Iz;
                c6js.A02.put(strA02, new C50974Ohu(c51611OwHBAY2, c50935OhH2, interfaceC56046Ruu2, new C50975Ohv(interfaceC12540aG, c52598Pq52), c115415bo, j3));
                long j4 = z ? c115415bo.mHeartbeatDelayMsForAds : c115415bo.mHeartbeatDelayMsForOrganic;
                if (!c115415bo.mEnableHeartbeat || j4 == -1) {
                    c6js.A01();
                } else {
                    Runnable runnableC50973Oht = c115415bo.mEnableWeakReferenceInHeartbeatRunnable ? (Runnable) this.A0H.getValue() : new RunnableC50973Oht(this);
                    if (c50935OhH != null) {
                        c50935OhH.A00(runnableC50973Oht, j4);
                    }
                }
                this.A01 = 0L;
                this.A05 = null;
                InterfaceC55968RtR interfaceC55968RtR2 = this.A03;
                if (interfaceC55968RtR2 != null) {
                    A02(this);
                    c6JhAt4 = interfaceC55968RtR2.At4();
                    if (c6JhAt4 != null) {
                        c6JhAt4.A03("playback_is_first_video", Boolean.valueOf(c6js.A03.compareAndSet(false, true)));
                        c6JhAt4.A03("is_initial_tag_metadata", true);
                    }
                }
                A0K(c6JhAt4);
                String strA022 = A02(this);
                C50974Ohu c50974OhuA00 = c6js.A00(this.A02, strA022);
                if (c50974OhuA00 != null) {
                    String str2 = c115415bo.mEnableStartState ? c6js.A02(this.A00, false) ? "started" : "unpaused" : null;
                    long j5 = this.A01;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    InterfaceC22337Ajy interfaceC22337Ajy = this.A0B;
                    C50974Ohu.A00(null, c50974OhuA00, null, null, null, null, AbstractC50864Ofz.A0s(interfaceC22337Ajy), null, null, null, null, "prepare_started", strA022, str2, null, null, String.valueOf(interfaceC22337Ajy.B6I()), 0L, j5, jElapsedRealtime, false);
                    C50915Ogv c50915Ogv = this.A0D;
                    EnumC51012OiW enumC51012OiW = EnumC51012OiW.A0F;
                    if (c50915Ogv.A01.mEnablePlaybackStateQplLogger) {
                        C50915Ogv.A00(enumC51012OiW, c50915Ogv, strA022);
                    }
                }
                C50915Ogv c50915Ogv2 = this.A0D;
                String strA023 = A02(this);
                InterfaceC55968RtR interfaceC55968RtR3 = this.A03;
                if (interfaceC55968RtR3 == null || (c51611OwHBAY = interfaceC55968RtR3.BAY()) == null || (obj = c51611OwHBAY.A00.get("pre_processing_media_id")) == null || (string = obj.toString()) == null) {
                    string = "DEFAULT";
                }
                if (c50915Ogv2.A01.mEnablePlaybackStateQplLogger && (c50992OiC = c50915Ogv2.A00) != null) {
                    int iHashCode = strA023.hashCode();
                    QuickPerformanceLogger quickPerformanceLogger = c50992OiC.A00;
                    if (quickPerformanceLogger != null) {
                        quickPerformanceLogger.markerStart(409476402, iHashCode);
                    }
                    c50992OiC.A00(iHashCode, "MEDIA_ID", string);
                }
                if (c6JhAt4 != null) {
                    c50915Ogv2.A02(A02(this), A03(c6JhAt4));
                }
            }
        }
    }

    public void A0M(C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str) {
        C24750yX.A0I(c6jp, c6jq);
        if (A0I(this, str, 3)) {
            A0H(c53860QhX, c6jq, c6jp, str);
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bq5(int i) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void BqF(C6PD c6pd) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void Bw5(String str, boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bz2(List list) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bzc(long j, String str, boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void C1s(C6PD c6pd, String str, List list, long j, boolean z) {
        AbstractC93754aD.A1K(c6pd, str);
        if (this.A0E.mEnableMoveOffListenerDispatcher) {
            return;
        }
        A0D(this, c6pd, str);
    }

    @Override // p000X.InterfaceC56032Rue
    public void C29() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void C3Z(C53860QhX c53860QhX, String str, String str2, String str3, long j) {
        if (A0I(this, str3, 4)) {
            return;
        }
        Pie pie = Pie.UNKNOWN;
        C9ZU c9zu = C9ZU.UNKNOWN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04(pie, c9zu, this, c53860QhX, str3, null);
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C6f() {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C6v(String str, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void C93(String str, byte[] bArr, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C99(C53407QFy c53407QFy) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CAC(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBO(String str, long j, long j2, long j3, long j4) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBn(boolean z) {
        if (this.A0E.mEnableMoveOffListenerDispatcher) {
            return;
        }
        C6Jh c6Jh = new C6Jh();
        c6Jh.A03(AbstractC93724aA.A00(369), Boolean.valueOf(z));
        A0K(c6Jh);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBo(String str, byte[] bArr, long j, long j2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBt(C52648Pqw c52648Pqw) {
        if (A0I(this, c52648Pqw, 0)) {
            return;
        }
        this.A0F.offer(c52648Pqw);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CFU(Object obj) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CHB(byte[] bArr, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CHI(byte[] bArr) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CJb(String str, String str2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CKU() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKY(QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str) {
        C24750yX.A0G(c6jp, 0);
        AbstractC93764aE.A0k(1, c6jq, c53860QhX, str);
        if (this.A0E.mEnableMoveOffListenerDispatcher) {
            return;
        }
        A0H(c53860QhX, c6jq, c6jp, str);
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CKg(EnumC116725e8 enumC116725e8) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKn(C6JP c6jp, float f, long j) {
        if (this.A0E.mEnableMoveOffListenerDispatcher) {
            return;
        }
        C6Jh c6Jh = new C6Jh();
        c6Jh.A04("playback_speed", Double.valueOf(f));
        A0K(c6Jh);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CLy(long j, String str) {
        C50915Ogv c50915Ogv = this.A0D;
        String strA02 = A02(this);
        EnumC51012OiW enumC51012OiW = EnumC51012OiW.A0E;
        if (c50915Ogv.A01.mEnablePlaybackStateQplLogger) {
            C50915Ogv.A00(enumC51012OiW, c50915Ogv, strA02);
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CM7() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CSj(long j, String str) {
        if (A0I(this, str, 1)) {
            return;
        }
        A0G(this, str);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CVq(C6JQ c6jq, C6JP c6jp, String str, long j, boolean z, boolean z2) {
        C24750yX.A0I(c6jp, c6jq);
        if (this.A0E.mEnableMoveOffListenerDispatcher) {
            return;
        }
        A08(this, c6jq, c6jp);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CWy(C6JP c6jp, long j, long j2, boolean z, boolean z2, boolean z3) {
        if (A0I(this, c6jp, 0)) {
            return;
        }
        A0F(this, c6jp, j, z3);
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CX8(QXJ qxj) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CXM(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CaF(List list) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cb2(C53860QhX c53860QhX, C6PD c6pd, C6PD c6pd2, String str, String str2, List list, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdM(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, long j, boolean z) {
        C24750yX.A0I(c6jp, c6jq);
        if (A0I(this, str4, 7)) {
            return;
        }
        A09(this, c6jq, c6jp, str4);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdT(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, boolean z, boolean z2) {
        AbstractC93754aD.A1L(c6jp, c6jq);
        if (A0I(this, str3, 8)) {
            return;
        }
        A0C(this, c6jq, c6jp, str3, z2);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdY(String str, String str2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdf(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z) {
        AbstractC93754aD.A1L(c6jp, c6jq);
        if (A0I(this, str5, 11)) {
            return;
        }
        A0B(this, c6jq, c6jp, str5, j);
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdm(C6JP c6jp) {
        C115415bo c115415bo = this.A0E;
        if (!c115415bo.mEnableMoveRequestedPlayingCallback || c115415bo.mEnableMoveRequestCloseToFbLegacy) {
            return;
        }
        A0E(this, c6jp);
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdn() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdo(int i, int i2, float f) {
        if (this.A0E.mEnableMoveOffListenerDispatcher) {
            return;
        }
        C6Jh c6Jh = new C6Jh();
        c6Jh.A06("video_width", C18N.A0l(i));
        c6Jh.A06("video_height", C18N.A0l(i2));
        A0K(c6Jh);
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdw(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, boolean z2) {
        AbstractC93754aD.A1L(c6jp, c6jq);
        if (this.A0E.mEnableMoveOffListenerDispatcher) {
            return;
        }
        A0A(this, c6jq, c6jp, str4);
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void Cdy(C6JP c6jp) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CeX(boolean z, boolean z2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cei(C53860QhX c53860QhX) {
        C24750yX.A0G(c53860QhX, 0);
        C115415bo c115415bo = this.A0E;
        if (c115415bo.mEnableWarningLogging || c115415bo.gen.enable_player_on_warn_events) {
            A07(this, c53860QhX);
        }
        EnumC51121OkR enumC51121OkR = c53860QhX.A01;
        if (enumC51121OkR == null || !AbstractC18130li.A0V(enumC51121OkR.toString(), "AV1", false)) {
            C50915Ogv c50915Ogv = this.A0D;
            String strA02 = A02(this);
            String string = c53860QhX.A00.toString();
            String str = c53860QhX.A02;
            C24750yX.A0B(str);
            String string2 = enumC51121OkR.toString();
            C18P.A1J(string, string2);
            String strA00 = C50915Ogv.A00(EnumC51012OiW.A0D, c50915Ogv, strA02);
            C50992OiC c50992OiC = c50915Ogv.A00;
            if (c50992OiC != null) {
                int iHashCode = strA02.hashCode();
                c50992OiC.A00(iHashCode, AbstractC10760Rg.A0Z(strA00, "_ERROR_CODE"), string);
                c50992OiC.A00(iHashCode, AbstractC10760Rg.A0Z(strA00, "_ERROR_DESCRIPTION"), str);
                c50992OiC.A00(iHashCode, AbstractC10760Rg.A0Z(strA00, "_ERROR_DOMAIN"), string2);
            }
        }
    }
}
