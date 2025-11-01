package p000X;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.52R */
/* loaded from: classes4.dex */
public final class C52R {
    public long A00;
    public Context A01;
    public String A02;
    public ScheduledFuture A03;
    public ScheduledFuture A04;
    public final long A05;
    public final Handler A06;
    public final C49Y A07;
    public final C1GO A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final QuickPerformanceLogger A0F;
    public final C52T A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final long A0K;
    public final long A0L;
    public volatile C152407Ax A0M;
    public volatile String A0N;
    public volatile boolean A0O;
    public volatile boolean A0P;

    public C52R() {
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        this.A0F = quickPerformanceLogger;
        this.A08 = (C1GO) C272118f.A01(65725);
        this.A0B = C273518x.A00(65750);
        this.A0C = C273518x.A00(16426);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = contextA00;
        C24750yX.A0B(contextA00);
        this.A07 = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A06 = (Handler) C272118f.A01(65617);
        this.A0A = C273518x.A00(131091);
        this.A09 = C273518x.A00(16831);
        this.A0E = C273518x.A00(148193);
        this.A0D = C273518x.A00(49510);
        this.A05 = C1Vd.A00(C52S.A00, (InterfaceC88924Cq) r1.A00.get(), 1200000);
        this.A0K = C1Vd.A00(C52S.A01, (InterfaceC88924Cq) this.A0A.A00.get(), HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
        this.A0L = C1Vd.A00(C52S.A02, (InterfaceC88924Cq) this.A0A.A00.get(), 120000);
        this.A0I = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0A.A00.get())).Ac4(36310847522866762L);
        this.A0J = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0A.A00.get())).Ac4(36314274905792750L);
        this.A0H = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0A.A00.get())).Ac4(36316675792121144L);
        this.A0G = new C52T(quickPerformanceLogger);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C1Dq c1Dq = new C1Dq((C4DX) this.A07);
        c1Dq.A05(new C187628sF(this, 18), "com.facebook.common.appstate.AppStateManager.USER_LEFT_APP");
        c1Dq.A04(this.A06);
        c1Dq.A02().Cm1();
    }

    public static final void A00(C6I3 c6i3, C4DM c4dm, C52R c52r, EnumC105054wK enumC105054wK, EnumC105054wK enumC105054wK2, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j, long j2, long j3, long j4, long j5) {
        String str18;
        String str19;
        if (A06(c52r) || AbstractC131976Ja.A00()) {
            Integer num3 = C0RG.A0C;
            int iHashCode = 0;
            if (num == num3 || num == C0RG.A0N || num == C0RG.A0Y) {
                c52r.A0N = null;
                c52r.A0P = false;
                c52r.A0O = false;
                if (str != null) {
                    iHashCode = str.hashCode();
                }
            } else if (str != null) {
                if (!str.equals(c52r.A0N)) {
                    c52r.A0N = str;
                    c52r.A0P = false;
                    c52r.A0O = false;
                }
                iHashCode = str.hashCode();
            }
            EventBuilder eventBuilderMarkEventBuilder = c52r.A0F.markEventBuilder(1900578, "logVideoPlaybackState");
            eventBuilderMarkEventBuilder.annotate("id", iHashCode);
            Boolean boolValueOf = videoPlayerParams == null ? null : Boolean.valueOf(videoPlayerParams.A1a);
            String string = playerOrigin.toString();
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("time_ms", Long.toString(System.currentTimeMillis()));
            mapA0w.put("player_id", str2);
            mapA0w.put("vp_session_id", str17);
            mapA0w.put("state", AbstractC53221Q7u.A00(num));
            AbstractC93744aC.A1O("video_position_ms", mapA0w, i2);
            mapA0w.put("video_absolute_position_ms", Long.toString(j));
            mapA0w.put("video_blackscreen_duration_ms", Long.toString(j2));
            mapA0w.put("video_buffered_position_ms", Long.toString(j4));
            mapA0w.put("live_head_position_ms", Long.toString(j5));
            if (str != null) {
                mapA0w.put(TraceFieldType.VideoId, str);
            }
            if (num2 != null) {
                mapA0w.put("streaming_format", AbstractC132046Ji.A01(num2));
            }
            if (str11 != null) {
                mapA0w.put("format_codec", str11);
            }
            if (str12 != null) {
                mapA0w.put("representation_id", str12);
            }
            if (str13 != null) {
                mapA0w.put("audio_representation_id", str13);
            }
            if (i > 0) {
                AbstractC93744aC.A1O(AbstractC76793hO.A00(233), mapA0w, i);
            }
            if (i5 > 0) {
                AbstractC93744aC.A1O("stale_manifest_count", mapA0w, i5);
            }
            if (boolValueOf != null) {
                AbstractC93744aC.A1M(boolValueOf, "is_live", mapA0w);
            }
            if (i3 > 0) {
                AbstractC93744aC.A1O(TraceFieldType.Bitrate, mapA0w, i3);
            }
            if (str4 != null) {
                mapA0w.put("quality_label", str4);
            }
            if (i4 > 0) {
                AbstractC93744aC.A1O("next_bitrate", mapA0w, i4);
            }
            if (str5 != null) {
                mapA0w.put("next_quality_label", str5);
            }
            if (string != null) {
                mapA0w.put("player_origin", string);
            }
            if (i6 > 0) {
                AbstractC93744aC.A1O("viewport_width", mapA0w, i6);
            }
            if (i7 > 0) {
                AbstractC93744aC.A1O("viewport_height", mapA0w, i7);
            }
            if (i8 > 0) {
                AbstractC93744aC.A1O("format_width", mapA0w, i8);
            }
            if (i9 > 0) {
                AbstractC93744aC.A1O("format_height", mapA0w, i9);
            }
            if (f >= 0.0f) {
                mapA0w.put("mosScore", String.valueOf(f));
            }
            AbstractC93744aC.A1M(c6i3, "player_type", mapA0w);
            if (enumC105054wK != null && (str18 = enumC105054wK.value) != null && ((C24750yX.areEqual(EnumC105054wK.A09.value, str18) || C24750yX.areEqual(EnumC105054wK.A2g.value, enumC105054wK.value)) && (str19 = enumC105054wK.value) != null)) {
                mapA0w.put("play_reason", str19);
            }
            if (enumC105054wK2 != null) {
                mapA0w.put("debug_reason", enumC105054wK2.value);
            }
            if (str3 != null) {
                mapA0w.put("play_version", str3);
            }
            if (str6 != null) {
                mapA0w.put(AbstractC165597oP.A00(738), str6);
            }
            if (str7 != null) {
                mapA0w.put("surface_id", str7);
            }
            if (c4dm != null) {
                mapA0w.put(TraceFieldType.StreamType, c4dm.value);
            }
            if (str8 != null) {
                mapA0w.put("is_gaming_video", str8);
            }
            if (str9 != null) {
                mapA0w.put("is_ad", str9);
            }
            if (str10 != null) {
                mapA0w.put("connection_quality", str10);
            }
            if (!C24750yX.areEqual(AbstractC51081Oji.A00(C0RG.A00), str14)) {
                mapA0w.put("start_stall_reason", str14);
                mapA0w.put("stall_time", String.valueOf(j3));
            }
            if (str15 != null) {
                mapA0w.put("last_error", str15);
            }
            if (str16 != null) {
                mapA0w.put("last_retry", str16);
            }
            String str20 = c52r.A08.A01;
            if (str20 != null) {
                mapA0w.put("app_session_id", str20);
            }
            if (str17 != null) {
                mapA0w.put("vp_session_id", str17);
            }
            if (num2 != null) {
                mapA0w.put("is_live", String.valueOf(C18O.A1W(num2, num3)));
            }
            Iterator itA10 = AnonymousClass001.A10(mapA0w);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                eventBuilderMarkEventBuilder.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
            eventBuilderMarkEventBuilder.report();
        }
    }

    public static final void A01(C6I3 c6i3, C52R c52r, PlayerOrigin playerOrigin, Integer num, String str, String str2, String str3, String str4, String str5) {
        A00(c6i3, null, c52r, null, null, playerOrigin, null, num, null, str, str2, null, null, null, XplatRemoteAsset.UNKNOWN, str3, null, null, null, null, null, null, str4, null, null, str5, -1.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, -1L);
    }

    public static final void A02(C52R c52r, Map map, int i, int i2) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c52r.A0F.markerAnnotate(i, i2, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
    }

    public static final void A03(C52R c52r, short s) {
        c52r.A02 = null;
        ScheduledFuture scheduledFuture = c52r.A03;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            c52r.A03 = null;
        }
        ScheduledFuture scheduledFuture2 = c52r.A04;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(false);
            c52r.A04 = null;
        }
        if (AbstractC055801y.A01(11862019)) {
            if (C273418w.A01(c52r.A0B) - c52r.A00 < c52r.A0L) {
                c52r.A0F.markerDrop(11862019);
            } else {
                c52r.A0F.markerEnd(11862019, s);
            }
        }
    }

    public static final void A04(ImmutableMap.Builder builder, int i, int i2, long j, long j2, long j3, long j4, long j5, long j6) {
        AbstractC93734aB.A1Q(builder, "stall_time", i2);
        AbstractC93734aB.A1Q(builder, "stall_count", i);
        if (j >= 0) {
            builder.put("first_stall", StringFormatUtil.formatStrLocaleSafe("position=%d;start_time=%d;end_time=%d", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)));
        }
        if (j4 >= 0) {
            builder.put("last_stall", StringFormatUtil.formatStrLocaleSafe("position=%d;start_time=%d;end_time=%d", Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)));
        }
    }

    public static final boolean A05() {
        if (AbstractC055801y.A01(1900557) || AbstractC055801y.A02("transient_network_data") || AbstractC055901z.A09(30539787)) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
    }

    public static final boolean A06(C52R c52r) {
        return A05() || ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c52r.A0A.A00.get())).Ac4(36314274905399532L) || (c52r.A0M != null && C152407Ax.A00());
    }

    public final void A07(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, String str, int i, int i2, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if ((A06(this) || AbstractC131976Ja.A00()) && str != null) {
            int iHashCode = str.hashCode();
            QuickPerformanceLogger quickPerformanceLogger = this.A0F;
            quickPerformanceLogger.markerStart(1900578, iHashCode);
            ImmutableMap.Builder builderA0O = C18O.A0O();
            builderA0O.put("state", "SEEK");
            builderA0O.put("time_ms", String.valueOf(System.currentTimeMillis()));
            builderA0O.put(TraceFieldType.VideoId, str);
            AbstractC93734aB.A1Q(builderA0O, "before_seek_video_position_ms", i);
            AbstractC93734aB.A1Q(builderA0O, "video_position_ms", i2);
            builderA0O.put("player_id", ConstantsKt.CAMERA_ID_FRONT);
            AbstractC93734aB.A1R(builderA0O, "from_user", z);
            if (playerOrigin != null) {
                builderA0O.put("player_origin", playerOrigin.toString());
            }
            if (c6i3 != null) {
                builderA0O.put("player_type", c6i3.toString());
            }
            String str2 = this.A08.A01;
            if (str2 != null) {
                builderA0O.put("app_session_id", str2);
            }
            A02(this, AbstractC93744aC.A0R(builderA0O), 1900578, iHashCode);
            quickPerformanceLogger.markerEnd(1900578, iHashCode, (short) 2);
        }
    }

    public final void A08(C50966Ohm c50966Ohm, C6I3 c6i3, C4DM c4dm, EnumC105054wK enumC105054wK, PlayerOrigin playerOrigin, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, float f, int i, int i2, long j, long j2, long j3, boolean z, boolean z2) {
        String str11;
        C24750yX.A0G(str2, 1);
        C24750yX.A0G(playerOrigin, 2);
        C24750yX.A0G(c6i3, 3);
        C24750yX.A0G(enumC105054wK, 11);
        int iA00 = AbstractC152417Ay.A00(c6i3, playerOrigin, str, str2);
        if (iA00 != 0) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (A05()) {
                ImmutableMap.Builder builderA0O = C18O.A0O();
                AbstractC93734aB.A1Q(builderA0O, "start_bitrate", i);
                AbstractC93734aB.A1Q(builderA0O, "start_video_time_position_ms", i2);
                builderA0O.put("start_event_trigger_type", enumC105054wK.value);
                builderA0O.put("video_start_absolute_position_ms", String.valueOf(j));
                AbstractC93734aB.A1R(builderA0O, "was_warmed_up", z2);
                if (c4dm != null && (str11 = c4dm.value) != null) {
                    builderA0O.put(TraceFieldType.StreamType, str11);
                }
                if (num != null) {
                    builderA0O.put("streaming_format", AbstractC132046Ji.A01(num));
                }
                AbstractC152417Ay.A02(c50966Ohm, builderA0O);
                builderA0O.put("connection_quality", ((FbDataConnectionManager) C273418w.A0D(this.A09)).A06().toString());
                A02(this, AbstractC93744aC.A0R(builderA0O), 1900557, iA00);
            }
            A00(c6i3, c4dm, this, enumC105054wK, enumC105054wK, playerOrigin, null, C0RG.A01, num, str, str2, null, str3, null, XplatRemoteAsset.UNKNOWN, null, null, String.valueOf(z), ((FbDataConnectionManager) this.A09.A00.get()).A06().toString(), str4, str5, str6, str7, str8, str9, str10, f, 0, i2, i, 0, 0, 0, 0, 0, 0, j, 0L, (long) (c50966Ohm.A01().A02 * 1000.0f), j2, j3);
        }
    }

    public final void A09(C50966Ohm c50966Ohm, C6I3 c6i3, EnumC105054wK enumC105054wK, PlayerOrigin playerOrigin, Integer num, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z) {
        C24750yX.A0G(str2, 1);
        C24750yX.A0G(playerOrigin, 2);
        C24750yX.A0G(c6i3, 3);
        C24750yX.A0G(enumC105054wK, 9);
        int iA00 = AbstractC152417Ay.A00(c6i3, playerOrigin, str, str2);
        if (iA00 != 0) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (A05()) {
                ImmutableMap.Builder builderA0O = C18O.A0O();
                AbstractC152417Ay.A02(c50966Ohm, builderA0O);
                A02(this, AbstractC93744aC.A0R(builderA0O), 1900557, iA00);
            }
            this.A0F.markerEnd(1900557, iA00, (short) 247);
            A00(c6i3, null, this, null, enumC105054wK, playerOrigin, null, C0RG.A0C, num, str, str2, null, null, null, XplatRemoteAsset.UNKNOWN, null, null, String.valueOf(z), null, null, null, null, AbstractC51081Oji.A00(C0RG.A00), str3, str4, str5, -1.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, j, j2);
            A03(this, (short) 247);
        }
    }

    public final void A0A(C6I3 c6i3, EnumC105054wK enumC105054wK, EnumC105054wK enumC105054wK2, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, Integer num, String str, String str2, String str3, String str4, String str5, String str6, int i, long j, long j2, boolean z, boolean z2) {
        ScheduledFuture scheduledFuture;
        String str7;
        C6I3 c6i32;
        C24750yX.A0G(str2, 1);
        C24750yX.A0G(playerOrigin, 2);
        C24750yX.A0G(c6i3, 3);
        C24750yX.A0G(enumC105054wK2, 12);
        int iA00 = AbstractC152417Ay.A00(c6i3, playerOrigin, str, str2);
        if (iA00 != 0) {
            final C152407Ax c152407Ax = this.A0M;
            if (c152407Ax != null) {
                final int i2 = C24750yX.areEqual(EnumC131616Hn.A0d.toString(), playerOrigin.A00) ? 1900598 : 1900596;
                if (!C152407Ax.A00()) {
                    QuickPerformanceLogger quickPerformanceLogger = c152407Ax.A01;
                    quickPerformanceLogger.markerStart(i2, false);
                    if (C152407Ax.A00()) {
                        c152407Ax.A00.postDelayed(new Runnable() { // from class: X.3YY
                            public static final String __redex_internal_original_name = "VideoPlaybackQPLMarkerLogger$VideoProfilerController$startVideoProfilerIfNeeded$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C152407Ax c152407Ax2 = c152407Ax;
                                int i3 = i2;
                                if (AbstractC055801y.A01(i3)) {
                                    c152407Ax2.A01.markerEnd(i3, (short) 2);
                                }
                            }
                        }, 120000L);
                    } else {
                        quickPerformanceLogger.markerEnd(i2, (short) 2);
                    }
                }
            }
            if (A05() && (c6i32 = C6I3.A09) != c6i3) {
                this.A0F.markerEnd(1900557, AbstractC152417Ay.A00(c6i32, playerOrigin, str, str2), (short) 171);
            }
            QuickPerformanceLogger quickPerformanceLogger2 = this.A0F;
            quickPerformanceLogger2.markerStart(1900557, iA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            if (A05()) {
                ImmutableMap.Builder builderA0O = C18O.A0O();
                builderA0O.put("player_version", str3);
                builderA0O.put("player_type", c6i3.toString());
                builderA0O.put("player_origin", playerOrigin.toString());
                AbstractC93734aB.A1Q(builderA0O, "requested_playing_start_video_time_position_ms", i);
                builderA0O.put("start_event_trigger_type", enumC105054wK2.value);
                AbstractC93734aB.A1R(builderA0O, "is_gaming_video", z);
                AbstractC93734aB.A1R(builderA0O, "is_ad", z2);
                if (str != null) {
                    builderA0O.put(TraceFieldType.VideoId, str);
                }
                if (enumC105054wK != null && (str7 = enumC105054wK.value) != null) {
                    builderA0O.put("original_play_reason", str7);
                }
                builderA0O.put("is_live_streaming", videoPlayerParams.A1a ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                builderA0O.put("connection_quality", ((FbDataConnectionManager) C273418w.A0D(this.A09)).A06().toString());
                A02(this, AbstractC93744aC.A0R(builderA0O), 1900557, iA00);
            }
            Integer num2 = C0RG.A00;
            A00(c6i3, null, this, enumC105054wK, enumC105054wK2, playerOrigin, videoPlayerParams, num2, num, str, str2, str3, null, null, XplatRemoteAsset.UNKNOWN, null, String.valueOf(z), String.valueOf(z2), ((FbDataConnectionManager) this.A09.A00.get()).A06().toString(), null, null, null, AbstractC51081Oji.A00(num2), str4, str5, str6, -1.0f, 0, i, 0, 0, 0, 0, 0, 0, 0, i, 0L, 0L, j, j2);
            if (videoPlayerParams.A1a) {
                String str8 = this.A02;
                if (str8 != null && str8.equals(str) && (scheduledFuture = this.A04) != null) {
                    scheduledFuture.cancel(false);
                    this.A04 = null;
                    return;
                }
                A03(this, (short) 2);
                if (!AbstractC055801y.A02("transient_network_data")) {
                    quickPerformanceLogger2.markerStart(11862019, false);
                }
                if (AbstractC055801y.A01(11862019)) {
                    this.A02 = str;
                    this.A00 = C273418w.A01(this.A0B);
                    this.A03 = AbstractC93754aD.A0z(this.A0C).schedule(new RunnableC21601ASz(fbUserSessionA06, this), this.A05, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    public final void A0B(C6I3 c6i3, EnumC105054wK enumC105054wK, PlayerOrigin playerOrigin, Integer num, String str, String str2, String str3, String str4, String str5, String str6, float f, int i, int i2, int i3, long j, long j2, boolean z) {
        AbstractC93764aE.A0k(2, str2, playerOrigin, c6i3);
        if (AbstractC152417Ay.A00(c6i3, playerOrigin, str, str2) != 0) {
            A00(c6i3, null, this, null, enumC105054wK, playerOrigin, null, C0RG.A0u, num, str, str2, null, null, null, null, null, null, String.valueOf(z), null, str3, str4, str5, AbstractC51081Oji.A00(C0RG.A00), null, null, str6, f, 0, i, i2, 0, i3, 0, 0, 0, 0, i, 0L, 0L, j, j2);
        }
    }

    public final void A0C(C6I3 c6i3, EnumC105054wK enumC105054wK, PlayerOrigin playerOrigin, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, boolean z, boolean z2) {
        int i11;
        C18Q.A0W(str2, playerOrigin, c6i3);
        C24750yX.A0G(enumC105054wK, 12);
        int iA00 = AbstractC152417Ay.A00(c6i3, playerOrigin, str, str2);
        if (iA00 != 0) {
            C1BN.A09();
            if (A05()) {
                ImmutableMap.Builder builderA0O = C18O.A0O();
                A04(builderA0O, i5, i6, j2, j3, j4, j5, j6, j7);
                AbstractC93734aB.A1Q(builderA0O, "last_bitrate", i);
                builderA0O.put(TraceFieldType.Duration, String.valueOf((int) (i2 / 1000.0f)));
                AbstractC93734aB.A1Q(builderA0O, "last_start_video_time_position_ms", i4);
                AbstractC93734aB.A1Q(builderA0O, "end_video_time_position_ms", i3);
                builderA0O.put("pause_event_trigger_type", enumC105054wK.value);
                builderA0O.put("video_pause_absolute_position_ms", String.valueOf(j));
                AbstractC93734aB.A1R(builderA0O, "is_gaming_video", z);
                AbstractC93734aB.A1R(builderA0O, "is_ad", z2);
                i11 = 1900557;
                A02(this, AbstractC93744aC.A0R(builderA0O), 1900557, iA00);
            } else {
                i11 = 1900557;
            }
            this.A0F.markerEnd(i11, iA00, (short) 237);
            A00(c6i3, null, this, enumC105054wK, enumC105054wK, playerOrigin, null, C0RG.A0N, num, str, str2, str3, str4, null, str5, str6, String.valueOf(z), String.valueOf(z2), null, str7, str8, str9, AbstractC51081Oji.A00(C0RG.A00), str10, str11, str12, f, i2, i3, i, 0, 0, i7, i8, i9, i10, j, j8, 0L, j9, j10);
            if (AbstractC055801y.A01(11862019)) {
                this.A04 = AbstractC93754aD.A0z(this.A0C).schedule(new RunnableC21544AQu(this), this.A0K, TimeUnit.MILLISECONDS);
            }
        }
    }

    public final void A0D(C6I3 c6i3, PlayerOrigin playerOrigin, Integer num, String str, String str2, String str3, String str4, String str5, String str6, float f, int i, int i2, long j, long j2, boolean z) {
        C18Q.A0W(str2, playerOrigin, c6i3);
        if (AbstractC152417Ay.A00(c6i3, playerOrigin, str, str2) != 0) {
            C1BN.A09();
            A00(c6i3, null, this, null, null, playerOrigin, null, C0RG.A15, num, str, str2, null, null, null, XplatRemoteAsset.UNKNOWN, null, null, String.valueOf(z), null, str3, str4, str5, AbstractC51081Oji.A00(C0RG.A00), null, null, str6, f, 0, i, i2, 0, 0, 0, 0, 0, 0, i, 0L, 0L, j, j2);
        }
    }

    public final void A0E(C6I3 c6i3, PlayerOrigin playerOrigin, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2) {
        int i9;
        C24750yX.A0J(str2, playerOrigin);
        C24750yX.A0G(c6i3, 4);
        int iA00 = AbstractC152417Ay.A00(c6i3, playerOrigin, str, str2);
        if (iA00 != 0) {
            if (A05()) {
                ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                A04(builder, i3, i4, j, j2, j3, j4, j5, j6);
                AbstractC93734aB.A1Q(builder, "last_bitrate", i);
                builder.put(TraceFieldType.Duration, String.valueOf((int) (i2 / 1000.0f)));
                AbstractC93734aB.A1R(builder, "is_gaming_video", z);
                i9 = 1900557;
                A02(this, AbstractC93744aC.A0R(builder), 1900557, iA00);
            } else {
                i9 = 1900557;
            }
            this.A0F.markerEnd(i9, iA00, (short) 238);
            long j7 = i2;
            A00(c6i3, null, this, null, null, playerOrigin, null, C0RG.A0Y, num, str, str2, str3, str4, null, XplatRemoteAsset.UNKNOWN, null, null, String.valueOf(z2), null, str5, str6, str7, AbstractC51081Oji.A00(C0RG.A00), null, null, str8, f, i2, i2, i, 0, 0, i5, i6, i7, i8, j7, 0L, 0L, j7, j7);
            A03(this, (short) 238);
        }
    }

    public final void A0F(C6I3 c6i3, PlayerOrigin playerOrigin, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, long j2, boolean z, boolean z2) {
        AbstractC93764aE.A0k(2, str2, playerOrigin, c6i3);
        int iA00 = AbstractC152417Ay.A00(c6i3, playerOrigin, str, str2);
        if (iA00 != 0) {
            if (A05()) {
                this.A0F.markerAnnotate(1900557, iA00, "is_gaming_video", String.valueOf(z));
            }
            A00(c6i3, null, this, null, null, playerOrigin, null, C0RG.A0j, null, str, str2, str3, str4, str5, null, null, String.valueOf(z), String.valueOf(z2), null, str6, str7, str8, AbstractC51081Oji.A00(C0RG.A00), null, null, str9, f, 0, i3, i, i2, 0, i4, i5, i6, i7, i3, 0L, 0L, j, j2);
        }
    }

    public final void A0G(Supplier supplier) {
        if (A05()) {
            EventBuilder eventBuilderMarkEventBuilder = this.A0F.markEventBuilder(1914800, "logVideoSoundButtonState");
            eventBuilderMarkEventBuilder.annotate("volume", supplier.get().toString());
            eventBuilderMarkEventBuilder.report();
        }
    }

    public final void A0H(Supplier supplier, String str) {
        if (A05()) {
            if (str == null) {
                A0G(supplier);
                return;
            }
            int iHashCode = str.hashCode();
            EventBuilder eventBuilderMarkEventBuilder = this.A0F.markEventBuilder(1914800, "logVideoSoundButtonState");
            ImmutableMap.Builder builderA0O = C18O.A0O();
            builderA0O.put(TraceFieldType.VideoId, str);
            builderA0O.put("volume", supplier.get().toString());
            C1BN.A09();
            A02(this, AbstractC93744aC.A0R(builderA0O), 1914800, iHashCode);
            eventBuilderMarkEventBuilder.report();
        }
    }
}
