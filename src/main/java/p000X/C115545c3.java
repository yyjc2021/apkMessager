package p000X;

import android.content.Context;
import android.location.Location;
import android.media.AudioManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.spherical.video.model.SphericalVideoParams;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5c3 */
/* loaded from: classes4.dex */
public final class C115545c3 {
    public static Set A15;
    public static C17340kF A16;
    public static final Set A17;
    public static final Set A18;
    public static final Set A19;
    public static final Set A1A;
    public static final Set A1B;
    public Boolean A00;
    public Integer A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final Context A05;
    public final C0NH A06;
    public final C17340kF A07;
    public final C17340kF A08;
    public final C17340kF A09;
    public final C17340kF A0A;
    public final C17340kF A0B;
    public final C273418w A0C;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0O;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0b;
    public final C273418w A0c;
    public final C273418w A0d;
    public final C273418w A0e;
    public final InterfaceC90164Io A0f;
    public final C115585c8 A0g;
    public final Set A0h;
    public final Set A0i;
    public final Set A0j;
    public final AtomicBoolean A0k;
    public final AtomicBoolean A0l;
    public final boolean A0m;
    public final boolean A0n;
    public final boolean A0o;
    public final boolean A0p;
    public final boolean A0q;
    public final boolean A0r;
    public final boolean A0s;
    public final boolean A0t;
    public final boolean A0u;
    public final boolean A0v;
    public final boolean A0w;
    public final boolean A0x;
    public final boolean A0y;
    public final int A0z;
    public final Context A10;
    public final C17340kF A12;
    public final C17340kF A13;
    public final AtomicInteger A14;
    public final C35291fi A11 = (C35291fi) C272118f.A01(65723);
    public final C273418w A0M = C273518x.A00(16618);
    public final C273418w A0N = C273518x.A00(16658);
    public final C273418w A0D = C273518x.A00(49503);
    public final C273418w A0L = C273318u.A00(131375);
    public final C273418w A0Y = C273518x.A00(49512);
    public final C273418w A0a = C273518x.A00(49511);
    public final C273418w A0H = C273518x.A00(16831);
    public final C273418w A0P = C273518x.A00(65824);
    public final C273418w A0Z = C273518x.A00(49505);

    static {
        ImmutableSet immutableSetA07 = ImmutableSet.A07("fb_shorts_viewer", "other", "RECOMMENDED_EXPLORE_STORIES", "fb_shorts_mid_card_infrequent_producer_feedback", "fb_shorts_mid_card_reaction_only_feedback", "fb_shorts_mid_card_power_producer_feedback", "fb_shorts_mid_card_music_dynamic", "fb_shorts_mid_card_follow_upsell", "fb_shorts_mid_card_templates", "multimedia_post", "fb_shorts_mid_card_hashtag_recommendation");
        C24750yX.A0C(immutableSetA07);
        A19 = immutableSetA07;
        String strA01 = AbstractC115555c4.A01(C0RG.A0C);
        String strA012 = AbstractC115555c4.A01(C0RG.A0W);
        String strA013 = AbstractC115555c4.A01(C0RG.A01);
        String strA014 = AbstractC115555c4.A01(C0RG.A0F);
        String strA015 = AbstractC115555c4.A01(C0RG.A0G);
        String strA016 = AbstractC115555c4.A01(C0RG.A15);
        String[] strArr = new String[30];
        String strA017 = AbstractC115555c4.A01(C0RG.A0M);
        String strA018 = AbstractC115555c4.A01(C0RG.A0O);
        String strA019 = AbstractC115555c4.A01(C0RG.A1O);
        String strA0110 = AbstractC115555c4.A01(C0RG.A02);
        String strA0111 = AbstractC115555c4.A01(C0RG.A0B);
        String strA0112 = AbstractC115555c4.A01(C0RG.A03);
        String strA0113 = AbstractC115555c4.A01(C0RG.A0N);
        String strA0114 = AbstractC115555c4.A01(C0RG.A04);
        String strA0115 = AbstractC115555c4.A01(C0RG.A0Y);
        String strA0116 = AbstractC115555c4.A01(C0RG.A0j);
        String strA0117 = AbstractC115555c4.A01(C0RG.A05);
        String strA0118 = AbstractC115555c4.A01(C0RG.A06);
        String strA0119 = AbstractC115555c4.A01(C0RG.A0K);
        String strA0120 = AbstractC115555c4.A01(C0RG.A0L);
        String strA0121 = AbstractC115555c4.A01(C0RG.A0Q);
        String strA0122 = AbstractC115555c4.A01(C0RG.A0J);
        String strA0123 = AbstractC115555c4.A01(C0RG.A0b);
        String strA0124 = AbstractC115555c4.A01(C0RG.A0I);
        String strA0125 = AbstractC115555c4.A01(C0RG.A0X);
        String strA0126 = AbstractC115555c4.A01(C0RG.A07);
        System.arraycopy(new String[]{strA017, strA018, strA019, strA0110, strA0111, strA0112, strA0113, strA0114, strA0112, strA0115, strA0116, strA01, strA0117, strA0118, "viewport_rotated", "viewport_zoomed", "heading_reset", strA0119, strA0120, strA0121, strA0122, "commercial_break_onscreen", "commercial_break_offscreen", strA0123, strA0124, strA0125, strA0126}, 0, strArr, 0, 27);
        System.arraycopy(new String[]{strA016, AbstractC115555c4.A01(C0RG.A0o), AbstractC115555c4.A01(C0RG.A0q)}, 0, strArr, 27, 3);
        ImmutableSet immutableSetA072 = ImmutableSet.A07(strA01, strA012, strA013, strA014, strA015, strA016, strArr);
        C24750yX.A0C(immutableSetA072);
        A1B = immutableSetA072;
        ImmutableSet immutableSetA06 = ImmutableSet.A06(strA0113, strA0115, strA016, strA0116, strA0111);
        C24750yX.A0C(immutableSetA06);
        A1A = immutableSetA06;
        ImmutableSet immutableSetA073 = ImmutableSet.A07(strA0113, strA0115, strA016, strA0116, strA0111, strA013, strA01);
        C24750yX.A0C(immutableSetA073);
        A17 = immutableSetA073;
        A16 = new C17340kF(10);
        ImmutableSet immutableSetA074 = ImmutableSet.A07(AbstractC115555c4.A01(C0RG.A0D), strA013, strA01, strA0113, strA0116, strA014, strA015, strA0115, strA016, strA0126, strA012, AbstractC115555c4.A01(C0RG.A0V));
        C24750yX.A0C(immutableSetA074);
        A18 = immutableSetA074;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C115545c3() {
        boolean z;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A05 = contextA00;
        this.A0W = C273518x.A00(16518);
        this.A0Q = C273518x.A00(98421);
        this.A0C = C273518x.A00(132559);
        this.A0G = C273518x.A00(131160);
        this.A0F = C273518x.A00(115534);
        this.A0J = C273518x.A00(131271);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A10 = contextA002;
        this.A0E = C27791Ba.A00(contextA002, 131211);
        this.A0e = C273518x.A00(98547);
        this.A0R = C273518x.A00(148116);
        Set setA02 = C272118f.A02(238);
        C24750yX.A0C(setA02);
        this.A0j = setA02;
        this.A0X = C273518x.A00(148233);
        Set setA022 = C272118f.A02(237);
        C24750yX.A0C(setA022);
        this.A0h = setA022;
        this.A0K = C273518x.A00(67713);
        this.A0c = C273518x.A00(49274);
        this.A0T = C273518x.A00(16518);
        this.A0S = C273318u.A00(16415);
        this.A0V = C273318u.A00(16396);
        this.A0I = C273518x.A00(147566);
        this.A0b = C273518x.A00(66677);
        this.A0U = C273518x.A00(16904);
        this.A0d = C273518x.A00(66678);
        boolean z2 = false;
        this.A14 = new AtomicInteger(0);
        this.A0O = C273518x.A00(66693);
        this.A0k = new AtomicBoolean(false);
        this.A0l = new AtomicBoolean();
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        String str = (String) AbstractC272018e.A05(66679);
        this.A06 = c0nh;
        this.A0f = interfaceC90164IoA08;
        this.A0g = AbstractC203929mD.A00();
        this.A12 = new C17340kF(200);
        this.A13 = new C17340kF(200);
        this.A09 = new C17340kF(200);
        this.A0A = new C17340kF(200);
        this.A0B = new C17340kF(200);
        this.A08 = new C17340kF(5);
        this.A07 = new C17340kF(200);
        A16 = new C17340kF(10);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        this.A0x = mobileConfigUnsafeContext.Ac4(36314279200432369L);
        A0s(str);
        A15 = new HashSet();
        if (!((Boolean) AbstractC272018e.A05(65945)).booleanValue()) {
            z = AbstractC272018e.A05(66263) == TriState.YES;
        }
        this.A0p = z;
        this.A03 = 200;
        this.A0z = (int) mobileConfigUnsafeContext.AxI(36595754177661788L);
        this.A02 = (int) mobileConfigUnsafeContext.AxI(36592816419308630L);
        if (AbstractC272018e.A05(66263) == TriState.YES && mobileConfigUnsafeContext.Ac4(36318745983465764L)) {
            z2 = true;
        }
        this.A0q = z2;
        this.A0i = new HashSet();
        this.A0y = !mobileConfigUnsafeContext.Ac4(36310551168680376L);
        this.A04 = 3700;
        this.A0o = mobileConfigUnsafeContext.Ac4(36314279200301296L);
        this.A0r = mobileConfigUnsafeContext.Ac4(36314279200891124L);
        this.A0w = mobileConfigUnsafeContext.Ac4(36310598436979408L);
        this.A0t = mobileConfigUnsafeContext.Ac4(36312995012679903L);
        this.A0u = mobileConfigUnsafeContext.Ac4(36312995015432420L);
        this.A0s = mobileConfigUnsafeContext.Ac4(36312995017464047L);
        this.A0n = mobileConfigUnsafeContext.Ac4(36312995017529584L);
        this.A0m = mobileConfigUnsafeContext.Ac4(36312995017595121L);
        this.A0v = mobileConfigUnsafeContext.Ac4(2342153805219562964L);
    }

    public static final int A00(C115545c3 c115545c3) {
        C0M4 c0m4 = c115545c3.A0E.A00;
        int streamVolume = ((AudioManager) c0m4.get()).getStreamVolume(3);
        int streamMaxVolume = ((AudioManager) c0m4.get()).getStreamMaxVolume(3);
        if (streamMaxVolume == 0) {
            return 0;
        }
        return (streamVolume * 100) / streamMaxVolume;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.5c3) */
    public static final synchronized AbstractC38141kx A01(C115545c3 c115545c3, AbstractC38141kx abstractC38141kx) {
        AbstractC38141kx abstractC38141kxA0F;
        synchronized (c115545c3) {
            if (abstractC38141kx != null) {
                try {
                    C0M4 c0m4 = c115545c3.A0Q.A00;
                    abstractC38141kxA0F = ((C47P) c0m4.get()).A0F(((C47P) c0m4.get()).A0T(abstractC38141kx));
                } catch (IOException e) {
                    C18960nH.A0H("VideoLoggingUtils", "fail to copy jsonNode, exception:%s", e);
                }
            } else {
                abstractC38141kxA0F = null;
            }
        }
        return abstractC38141kxA0F;
    }

    public static final String A02(Optional optional, Optional optional2, String str) {
        String str2 = optional.isPresent() ? ((EnumC51121OkR) optional.get()).value : "";
        if (optional2.isPresent() && (EnumC51000OiK.A03 == optional2.get() || AbstractC18130li.A0V(str, "aac.decoder", false) || AbstractC18130li.A0V(str, "AudioTrack write failed", false) || AbstractC18130li.A0V(str, "Invalid audio session ID", false) || AbstractC18130li.A0V(str, "mp3.dec", false) || AbstractC18130li.A0V(str, "MP3Extractor", false))) {
            return AbstractC10760Rg.A0Z("audio_", str2);
        }
        C24750yX.A0F(str2);
        return str2;
    }

    public static final String A03(String str, String str2) {
        if (str2 != null && (C24750yX.areEqual(EnumC105054wK.A09.value, str2) || C24750yX.areEqual(EnumC105054wK.A2g.value, str2))) {
            return str2;
        }
        if (str == null) {
            return null;
        }
        if (C24750yX.areEqual(EnumC105054wK.A09.value, str) || C24750yX.areEqual(EnumC105054wK.A2g.value, str)) {
            return str;
        }
        return null;
    }

    public static final void A04(C2R7 c2r7) {
        c2r7.A0A(AbstractC116675e3.A0I, "thermal_state");
        c2r7.A0C("memory_usage_percentage", AbstractC116675e3.A00());
    }

    public static void A05(C2R7 c2r7, int i) {
        c2r7.A0B("video_time_position", i / 1000.0f);
    }

    public static final void A06(C2R7 c2r7, int i) {
        c2r7.A0E("stream_latency_toggle", i != 1 ? i != 2 ? "UNSELECTED" : "NORMAL" : "LOW");
    }

    public static void A07(C2R7 c2r7, int i, int i2, boolean z, boolean z2) {
        c2r7.A0C("video_player_width", i);
        c2r7.A0C("video_player_height", i2);
        c2r7.A0G("is_templated_manifest", z);
        c2r7.A0G("is_fbms", z2);
    }

    public static void A08(C2R7 c2r7, long j, long j2) {
        c2r7.A0B("video_buffer_end_position", j / 1000.0d);
        c2r7.A0B("playback_duration", j2 / 1000.0d);
        c2r7.A0D("buffer_end_to_live_head_delta_ms", (long) Math.max(0.0d, j2 - j));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A09(C2R7 c2r7, FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, C115545c3 c115545c3, AbstractC38141kx abstractC38141kx, String str, String str2, boolean z, boolean z2) throws NumberFormatException {
        C127125yt c127125yt;
        String str3;
        Set set;
        String str4;
        String str5;
        String str6;
        String str7;
        String strA03;
        int i;
        JS8 js8;
        if (AbstractC50963Ohj.A03(playerOrigin, str, c115545c3.A0g.A06())) {
            AbstractC38141kx abstractC38141kxA01 = A01(c115545c3, abstractC38141kx);
            if (str != null && str.length() != 0) {
                c2r7.A0E(TraceFieldType.VideoId, str);
            }
            String strA08 = c2r7.A08("notif_tracking");
            if (strA08 == null) {
                if (abstractC38141kxA01 != null) {
                }
                c2r7.A07 = z;
                c2r7.A0G("sponsored", z);
                if (str != null && (js8 = (JS8) c115545c3.A09.A03(str)) != null) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("initial_event", String.valueOf(js8.A01));
                    AbstractC93744aC.A1M(new JSONArray((Collection) js8.A02), AbstractC50862Ofx.A00(69), mapA0w);
                    mapA0w.put("autoplay_setting", js8.A00);
                    C2R7.A03(c2r7, mapA0w, false);
                }
                int i2 = c115545c3.A05.getResources().getConfiguration().orientation;
                c2r7.A0E("device_orientation", i2 == 1 ? i2 != 2 ? XplatRemoteAsset.UNKNOWN : AbstractC22351AkC.A00(160) : "portrait");
                A0J(c2r7, c115545c3, str);
                A0I(c2r7, c115545c3, str);
                if (z && (i = c115545c3.A04) > 0) {
                    c2r7.A00 = i;
                }
                if (playerOrigin != null) {
                    c2r7.A0E("player_origin", playerOrigin.A00);
                    c2r7.A0E("player_suborigin", playerOrigin.A01);
                }
                if (c6i3 != null) {
                    c2r7.A0E("player", c6i3.value);
                }
                if (c115545c3.A0y && (strA03 = ((C1PD) c115545c3.A0K.A00.get()).A03()) != null) {
                    c2r7.A0E("visitation_id", strA03);
                }
                C0M4 c0m4 = c115545c3.A0U.A00;
                c127125yt = (C127125yt) ((C60252oL) c0m4.get()).mAppNetSessionIdInfo.get();
                if (c127125yt != null) {
                    c2r7.A0E("app_net_session_id", c127125yt.A00());
                }
                str3 = (String) ((C60252oL) c0m4.get()).mClientPublicAddress.get();
                if (str3 != null) {
                    c2r7.A0E(TraceFieldType.ClientPublicAddr, str3);
                }
                set = !((MobileConfigUnsafeContext) C103434sb.A01((C103434sb) c115545c3.A0I.A00.get())).Ac4(36323131129548739L) ? A17 : A1A;
                str4 = c2r7.A04;
                if (set.contains(str4)) {
                    c2r7.A0E("attribution_id_v2", (String) ((C132036Jg) c115545c3.A0d.A00.get()).A00.get());
                }
                if (c115545c3.A0r && fbUserSession != null) {
                    c2r7.A0E("attribution_id_v2_root", AbstractC50963Ohj.A01((C55592e6) C1C7.A05(fbUserSession, 65831)));
                }
                if (A1A.contains(str4)) {
                    c2r7.A0E("surface_hierarchy", (String) ((C132036Jg) c115545c3.A0d.A00.get()).A01.get());
                }
                str5 = (String) ((C60252oL) c0m4.get()).mServerCluster.get();
                if (str5 != null) {
                    c2r7.A0E(TraceFieldType.ServerCluster, str5);
                }
                str6 = (String) ((C60252oL) c0m4.get()).mServerHostEnc.get();
                if (str6 != null) {
                    c2r7.A0E(TraceFieldType.ServerHostEnc, str6);
                }
                str7 = (String) ((C60252oL) c0m4.get()).mServerDatetime.get();
                if (str7 != null) {
                    c2r7.A0E(TraceFieldType.ServerDatetime, str7);
                }
                if (abstractC38141kxA01 == null) {
                    c115545c3.A06.DBI("reason", StringFormatUtil.formatStrLocaleSafe("Missing tracking codes: %s", C2R7.A01(c2r7)));
                }
                c115545c3.A0N(c2r7, str2, z2);
            }
            if (abstractC38141kxA01 == null) {
                abstractC38141kxA01 = new C77173i9(C38941mF.A00);
            } else if (abstractC38141kxA01 instanceof C77173i9) {
            }
            ((C77173i9) abstractC38141kxA01).A0i(strA08);
            c2r7.A09(abstractC38141kxA01, "tracking");
            c2r7.A07 = z;
            c2r7.A0G("sponsored", z);
            if (str != null) {
                HashMap mapA0w2 = AnonymousClass001.A0w();
                mapA0w2.put("initial_event", String.valueOf(js8.A01));
                AbstractC93744aC.A1M(new JSONArray((Collection) js8.A02), AbstractC50862Ofx.A00(69), mapA0w2);
                mapA0w2.put("autoplay_setting", js8.A00);
                C2R7.A03(c2r7, mapA0w2, false);
            }
            int i22 = c115545c3.A05.getResources().getConfiguration().orientation;
            c2r7.A0E("device_orientation", i22 == 1 ? i22 != 2 ? XplatRemoteAsset.UNKNOWN : AbstractC22351AkC.A00(160) : "portrait");
            A0J(c2r7, c115545c3, str);
            A0I(c2r7, c115545c3, str);
            if (z) {
                c2r7.A00 = i;
            }
            if (playerOrigin != null) {
            }
            if (c6i3 != null) {
            }
            if (c115545c3.A0y) {
                c2r7.A0E("visitation_id", strA03);
            }
            C0M4 c0m42 = c115545c3.A0U.A00;
            c127125yt = (C127125yt) ((C60252oL) c0m42.get()).mAppNetSessionIdInfo.get();
            if (c127125yt != null) {
            }
            str3 = (String) ((C60252oL) c0m42.get()).mClientPublicAddress.get();
            if (str3 != null) {
            }
            if (!((MobileConfigUnsafeContext) C103434sb.A01((C103434sb) c115545c3.A0I.A00.get())).Ac4(36323131129548739L)) {
            }
            str4 = c2r7.A04;
            if (set.contains(str4)) {
            }
            if (c115545c3.A0r) {
                c2r7.A0E("attribution_id_v2_root", AbstractC50963Ohj.A01((C55592e6) C1C7.A05(fbUserSession, 65831)));
            }
            if (A1A.contains(str4)) {
            }
            str5 = (String) ((C60252oL) c0m42.get()).mServerCluster.get();
            if (str5 != null) {
            }
            str6 = (String) ((C60252oL) c0m42.get()).mServerHostEnc.get();
            if (str6 != null) {
            }
            str7 = (String) ((C60252oL) c0m42.get()).mServerDatetime.get();
            if (str7 != null) {
            }
            if (abstractC38141kxA01 == null) {
            }
            c115545c3.A0N(c2r7, str2, z2);
        }
    }

    public static final void A0A(C2R7 c2r7, C44876L9q c44876L9q) {
        String str;
        switch (c44876L9q.A00().intValue()) {
            case 0:
                str = XplatRemoteAsset.UNKNOWN;
                break;
            case 1:
                str = "disconnected";
                break;
            default:
                str = "connected";
                break;
        }
        c2r7.A0E("headset_state", str);
    }

    public static final void A0B(C2R7 c2r7, C99234kL c99234kL) {
        float fA01 = c99234kL.A01();
        if (fA01 != -1.0f) {
            c2r7.A0C("battery_level", (int) (fA01 * 100.0f));
        }
        String lowerCase = AbstractC110565Gk.A00(c99234kL.A02()).toLowerCase(Locale.ROOT);
        C24750yX.A0C(lowerCase);
        c2r7.A0E("battery_state", lowerCase);
    }

    public static final void A0C(C2R7 c2r7, C7Z5 c7z5, C51101Ok7 c51101Ok7) throws JSONException {
        JSONObject jSONObject;
        if (c51101Ok7 == null) {
            int i = c7z5.A01;
            c2r7.A0C("stall_count", i);
            c2r7.A0C("stall_count_200_ms", c7z5.A02);
            c2r7.A0B("stall_time", c7z5.A03 / 1000.0f);
            if (i > 0) {
                c2r7.A0D("first_stall_start_position", c7z5.A04);
            }
            int i2 = c7z5.A00;
            if (i2 > 0) {
                c2r7.A0C("interrupt_count", i2);
                c2r7.A0D("interrupt_time", c7z5.A05);
                return;
            }
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            c2r7.A0D("stall_record_time", c51101Ok7.A06);
            c2r7.A0B("stall_time", c51101Ok7.A02);
            int i3 = c51101Ok7.A04;
            int i4 = c51101Ok7.A05;
            c2r7.A0C("stall_count", i3);
            c2r7.A0C("stall_count_200_ms", i4);
            if (i3 > 0) {
                c2r7.A0B("average_stall_time", r2 / i3);
                C7B3 c7b3 = c51101Ok7.A07;
                C7B3 c7b32 = c51101Ok7.A08;
                C7B3 c7b33 = c51101Ok7.A09;
                c2r7.A0A(c7b3 != null ? Long.valueOf(c7b3.A02) : null, "first_stall_start_position");
                c2r7.A0A(c7b3 != null ? Float.valueOf(c7b3.A01 / 1000.0f) : null, "first_stall_time");
                c2r7.A0A(c7b32 != null ? Long.valueOf(c7b32.A02) : null, "last_stall_start_position");
                c2r7.A0A(c7b32 != null ? Float.valueOf(c7b32.A01 / 1000.0f) : null, "last_stall_time");
                c2r7.A0A(c7b33 != null ? Long.valueOf(c7b33.A02) : null, "max_stall_start_position");
                c2r7.A0A(c7b33 != null ? Float.valueOf(c7b33.A01 / 1000.0f) : null, "max_stall_time");
                ImmutableList immutableList = c51101Ok7.A0A;
                c2r7.A0C("recent_stalls_total_count", immutableList.size());
                c2r7.A0B("recent_stalls_total_duration", c51101Ok7.A00);
                c2r7.A0B("recent_stalls_total_duration_trimmed", c51101Ok7.A01);
                c2r7.A0G("is_stalling", false);
                JSONArray jSONArray = new JSONArray();
                C4GG it = immutableList.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    C7B3 c7b34 = (C7B3) it.next();
                    synchronized (c7b34) {
                        A0S(c7b34);
                        jSONObject = c7b34.A00;
                    }
                    jSONArray.put(jSONObject);
                }
                jSONObject2.put("recent_stalls_detail", jSONArray);
            }
            float f = c51101Ok7.A03;
            if (f > 0.0f) {
                c2r7.A0B("time_until_interrupt", f);
            }
            c2r7.A0E("stall_info_json", jSONObject2.toString());
        } catch (JSONException e) {
            AbstractC19000nL.A04("VideoLoggingUtils", "Failed to serialize stall info JSON", e);
        }
    }

    public static final void A0D(C2R7 c2r7, C7Z5 c7z5, C115545c3 c115545c3) {
        if (c115545c3.A0t) {
            c2r7.A0C("audio_stall_count", c7z5.A01);
            c2r7.A0C("audio_stall_count_n_ms", c7z5.A02);
            c2r7.A0B("audio_stall_time", c7z5.A03 / 1000.0f);
        }
    }

    public static void A0E(C2R7 c2r7, C51101Ok7 c51101Ok7) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            c2r7.A0D("stall_record_time", c51101Ok7.A06);
            c2r7.A0B("stall_time", c51101Ok7.A02);
            int i = c51101Ok7.A04;
            int i2 = c51101Ok7.A05;
            c2r7.A0C("stall_count", i);
            c2r7.A0C("stall_count_200_ms", i2);
            if (i > 0) {
                c2r7.A0B("average_stall_time", r2 / i);
                C7B3 c7b3 = c51101Ok7.A07;
                C7B3 c7b32 = c51101Ok7.A08;
                C7B3 c7b33 = c51101Ok7.A09;
                c2r7.A0A(c7b3 != null ? Long.valueOf(c7b3.A02) : null, "first_stall_start_position");
                c2r7.A0A(c7b3 != null ? Float.valueOf(c7b3.A01 / 1000.0f) : null, "first_stall_time");
                c2r7.A0A(c7b32 != null ? Long.valueOf(c7b32.A02) : null, "last_stall_start_position");
                c2r7.A0A(c7b32 != null ? Float.valueOf(c7b32.A01 / 1000.0f) : null, "last_stall_time");
                c2r7.A0A(c7b33 != null ? Long.valueOf(c7b33.A02) : null, "max_stall_start_position");
                c2r7.A0A(c7b33 != null ? Float.valueOf(c7b33.A01 / 1000.0f) : null, "max_stall_time");
                ImmutableList immutableList = c51101Ok7.A0A;
                c2r7.A0C("recent_stalls_total_count", immutableList.size());
                c2r7.A0B("recent_stalls_total_duration", c51101Ok7.A00);
                c2r7.A0B("recent_stalls_total_duration_trimmed", c51101Ok7.A01);
                c2r7.A0G("is_stalling", false);
                JSONArray jSONArray = new JSONArray();
                C4GG it = immutableList.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    C7B3 c7b34 = (C7B3) it.next();
                    synchronized (c7b34) {
                        A0S(c7b34);
                        jSONObject = c7b34.A00;
                    }
                    jSONArray.put(jSONObject);
                }
                jSONObject2.put("recent_stalls_detail", jSONArray);
            }
            float f = c51101Ok7.A03;
            if (f > 0.0f) {
                c2r7.A0B("time_until_interrupt", f);
            }
            c2r7.A0E("stall_info_json", jSONObject2.toString());
        } catch (JSONException e) {
            AbstractC19000nL.A04("VideoLoggingUtils", "Failed to serialize stall info JSON", e);
        }
    }

    public static final void A0F(C2R7 c2r7, C6JJ c6jj, String str) {
        Object obj;
        if (str != null) {
            String strA00 = c6jj.A00(str);
            Map map = (Map) c6jj.A00.A03(str);
            String string = (map == null || (obj = map.get(TraceFieldType.StreamType)) == null) ? null : Integer.toString(AnonymousClass001.A01(obj));
            if (strA00 != null) {
                c2r7.A0E("live_trace_stream_id", strA00);
            }
            if (string != null) {
                c2r7.A0E("live_trace_stream_type", string);
            }
            c2r7.A0E("live_trace_source_id", C116525do.A08.A02);
        }
    }

    public static final void A0G(C2R7 c2r7, C115545c3 c115545c3) {
        C0M4 c0m4 = c115545c3.A0H.A00;
        c2r7.A0A(((FbDataConnectionManager) c0m4.get()).A06(), "data_connection_quality");
        c2r7.A0D("fb_bandwidth", (long) (((FbDataConnectionManager) c0m4.get()).A02() * 1000.0d));
        c2r7.A0A(((FbDataConnectionManager) c0m4.get()).A05(), "data_latency_quality");
        c2r7.A0D("fb_latency", (long) ((FbDataConnectionManager) c0m4.get()).A03());
        c2r7.A0D("video_bandwidth", ((C111265Jo) c115545c3.A0a.A00.get()).A0E.A00.A01());
    }

    public static final void A0H(C2R7 c2r7, C115545c3 c115545c3, String str) {
        if (str == null || c115545c3.A09.A03(str) == null) {
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        String strValueOf = String.valueOf(0L);
        mapA0w.put("autoplay_fb_bandwidth", strValueOf);
        mapA0w.put("autoplay_video_bandwidth", strValueOf);
        mapA0w.put("autoplay_time_since_last_fb_bandwidth_ms", strValueOf);
        mapA0w.put("autoplay_time_since_last_connectivity_change_ms", strValueOf);
        C2R7.A03(c2r7, mapA0w, false);
    }

    public static final void A0I(C2R7 c2r7, C115545c3 c115545c3, String str) {
        if (str != null) {
            try {
                ImmutableMap immutableMapA00 = ((C188788v4) c115545c3.A0Z.A00.get()).A00(str);
                if (immutableMapA00 != null) {
                    C2R7.A03(c2r7, immutableMapA00, false);
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                c115545c3.A06.softReport("ExtraParamsFromPropertyBag", StringFormatUtil.formatStrLocaleSafe("VideoPropertyBag_AIOBBE: videoId=%s, event=%s", str, C2R7.A01(c2r7)), e);
            }
        }
    }

    public static final void A0J(C2R7 c2r7, C115545c3 c115545c3, String str) {
        if (str == null || !A1B.contains(c2r7.A04)) {
            return;
        }
        C17340kF c17340kF = c115545c3.A0A;
        Object objA03 = c17340kF.A03(str);
        if (objA03 == null) {
            objA03 = new AtomicInteger(0);
            c17340kF.A05(str, objA03);
        }
        synchronized (c17340kF) {
            c2r7.A0C("seq_num", ((AtomicInteger) objA03).getAndIncrement());
            c2r7.A0D("vpts", SystemClock.elapsedRealtime());
        }
    }

    public static final void A0K(C2R7 c2r7, C6PD c6pd, C6PD c6pd2, int i, int i2) {
        c2r7.A0C("available_qualities", i);
        c2r7.A0G("is_abr_enabled", i > 1);
        c2r7.A0C("available_audio_qualities", i2);
        if (c6pd != null) {
            c2r7.A0E("representation_id", c6pd.f385id);
            c2r7.A0C("video_width", c6pd.width);
            c2r7.A0C("video_height", c6pd.height);
            c2r7.A0C(TraceFieldType.Bitrate, c6pd.bitrate);
            c2r7.A0E("quality_label", c6pd.fbQualityLabel);
            c2r7.A0C("video_height", c6pd.height);
            c2r7.A0E("mime", c6pd.mimeType);
        }
        if (c6pd2 != null) {
            c2r7.A0E("audio_representation_id", c6pd2.f385id);
            c2r7.A0C("audio_bitrate", c6pd2.bitrate);
        }
    }

    public static void A0L(C2R7 c2r7, String str, String str2, String str3) {
        c2r7.A0E("video_play_reason", A03(str, str2));
        c2r7.A0E("player_version", str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0M(C2R7 c2r7, String str, String str2, String str3, String str4) {
        String str5;
        if (str2 != null && str2.length() != 0) {
            if (str3 == null) {
                str5 = "error";
            }
            c2r7.A0E("debug_reason", StringFormatUtil.formatStrLocaleSafe("%s; %s", str, str5));
            c2r7.A0E(TraceFieldType.Error, str2);
            if (str4 != null && str4.length() != 0) {
                str3 = AbstractC10760Rg.A0k(str3, "; ", str4);
            }
            c2r7.A0E("error_user_info", str3);
        }
        if (str3 == null || str3.length() == 0) {
            return;
        }
        if (str3.length() != 0) {
            str5 = "retry_after_error";
        }
        c2r7.A0E("debug_reason", StringFormatUtil.formatStrLocaleSafe("%s; %s", str, str5));
        c2r7.A0E(TraceFieldType.Error, str2);
        if (str4 != null) {
            str3 = AbstractC10760Rg.A0k(str3, "; ", str4);
        }
        c2r7.A0E("error_user_info", str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:396:0x03b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0N(C2R7 c2r7, String str, boolean z) throws NumberFormatException {
        Integer num;
        int i;
        String str2;
        String strA0e;
        Number number;
        String strA08 = c2r7.A08(TraceFieldType.VideoId);
        String strA082 = c2r7.A08("player_origin");
        String strA083 = c2r7.A08("player_suborigin");
        String strA084 = c2r7.A08("debug_reason");
        String str3 = c2r7.A04;
        int i2 = this.A03;
        if (i2 > 0 && strA08 != null && strA08.length() != 0 && (number = (Number) this.A0B.A03(strA08)) != null) {
            int iIntValue = number.intValue();
            if (iIntValue >= i2) {
                return;
            }
            if (A0T(this, strA082, strA083)) {
                Set set = this.A0i;
                synchronized (set) {
                    set.add(strA08);
                }
                if (strA084 == null || strA084.length() == 0 || C24750yX.areEqual(EnumC105054wK.A09.value, strA084)) {
                    if (C24750yX.areEqual(AbstractC115555c4.A01(C0RG.A15), str3)) {
                        iIntValue--;
                    }
                    if (iIntValue >= this.A02) {
                        return;
                    }
                }
            }
        }
        c2r7.A0A(((Boolean) C28231Dh.A01(this.A05, 49502)).booleanValue() ? EnumC51011OiV.A03 : EnumC51011OiV.A02, "device_type");
        c2r7.A0E("pigeon_reserved_keyword_module", "video");
        C50962Ohi c50962Ohi = (C50962Ohi) this.A0Y.A00.get();
        synchronized (c50962Ohi) {
            if (C24750yX.areEqual(C6I3.A0F.value, c2r7.A08("player"))) {
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339902238952969L)) {
                }
            }
            C119065j5 c119065j5 = (C119065j5) c50962Ohi.A00.A00.get();
            if (!c119065j5.A00) {
                ((MobileConfigUnsafeContext) c119065j5.A02).AcD(C1DO.A09, 36314949216969925L);
                c119065j5.A00 = true;
            }
            String strA085 = c2r7.A08(TraceFieldType.VideoId);
            if (strA085 != null) {
                if (C7B2.A01.contains(str3)) {
                    C50976Ohw c50976OhwA00 = C50962Ohi.A00(c50962Ohi);
                    if (c50976OhwA00.A04.contains(strA085)) {
                        C24750yX.A0C(str3);
                        if (C7B2.A02.contains(str3) && !C50962Ohi.A00(c50962Ohi).A03.containsKey(strA085)) {
                            c50976OhwA00.A01(strA085);
                        }
                    } else {
                        String strA086 = c2r7.A08("channel_eligibility");
                        if (strA086 != null && strA086.equals(C6I4.A04.value)) {
                            c50976OhwA00.A02(strA085);
                        } else if (!c2r7.A07) {
                            C50976Ohw c50976OhwA002 = C50962Ohi.A00(c50962Ohi);
                            c50976OhwA002.A04.clear();
                            c50976OhwA002.A03.clear();
                            c50976OhwA002.A01 = null;
                            c50976OhwA002.A00 = null;
                        }
                    }
                }
                if (C50962Ohi.A01(c50962Ohi, strA085)) {
                    C50976Ohw c50976OhwA003 = C50962Ohi.A00(c50962Ohi);
                    c2r7.A0E("video_chaining_session_id", c50976OhwA003.A01);
                    c2r7.A0E("video_chaining_parent_video_id", C50962Ohi.A00(c50962Ohi).A00);
                    if (!C7B2.A00.contains(str3)) {
                        c2r7.A0C("video_chaining_depth_level", c50976OhwA003.A00(strA085));
                    }
                }
            }
        }
        C190958yt c190958yt = (C190958yt) this.A0O.A00.get();
        String strA087 = c2r7.A08(TraceFieldType.VideoId);
        int i3 = c190958yt.A00;
        if (i3 > 0 && C190958yt.A02(c190958yt, strA087) && C190958yt.A0B.contains(str3) && C190958yt.A01(c190958yt)) {
            if (strA087 == null || strA087.length() == 0) {
                strA0e = "";
            } else {
                LruCache lruCache = c190958yt.A01;
                strA0e = (String) lruCache.get(strA087);
                if (strA0e == null) {
                    strA0e = C18O.A0e();
                    lruCache.put(strA087, strA0e);
                }
            }
            c2r7.A0E("random_session_id", strA0e);
            c2r7.A0C("video_insight_sample_weight", i3);
            c2r7.A0E("connection_type", ((FbNetworkManager) C273418w.A0D(c190958yt.A05)).A0J());
            C2R7.A03(c2r7, C190958yt.A00(c190958yt), false);
            C48673NGf c48673NGfA04 = ((NNS) C273418w.A0D(c190958yt.A04)).A04("VideoPlayerLoggerNetworkInsightsHelper", MJh.A1B, 600000L);
            if (c48673NGfA04 != null) {
                Location location = c48673NGfA04.A00;
                c2r7.A0B("device_lat", location.getLatitude());
                c2r7.A0B("device_long", location.getLongitude());
            }
        }
        ((C30336EIs) this.A0e.A00.get()).A00.A00.get();
        String strA088 = c2r7.A08("external_log_id");
        String strA089 = c2r7.A08("external_log_type");
        if (strA089 == null || !(C24750yX.areEqual(C7V5.A00(C0RG.A00), strA089) || C24750yX.areEqual(C7V5.A00(C0RG.A0N), strA089) || C24750yX.areEqual(C7V5.A00(C0RG.A0j), strA089))) {
            if (strA088 == null || strA088.length() == 0) {
                this.A0R.A00.get();
                strA088 = null;
            }
            if (strA089 != null) {
                num = C0RG.A01;
                if (!C24750yX.areEqual(C7V5.A00(num), strA089)) {
                    num = C0RG.A00;
                }
            } else {
                this.A0R.A00.get();
                num = null;
            }
            if (strA088 != null && strA088.length() != 0 && num != null) {
                c2r7.A0E("external_log_id", strA088);
                Integer num2 = C0RG.A01;
                if (num != num2) {
                    num2 = C0RG.A0C;
                }
                c2r7.A0E("external_log_type", C7V5.A00(num2));
            }
        } else {
            c2r7.A0E("external_log_id", strA088);
            c2r7.A0E("external_log_type", strA089);
        }
        if (str != null && (str2 = (String) ((C60252oL) this.A0U.A00.get()).A09.get(str)) != null) {
            c2r7.A0E("server_ip_address", str2);
        }
        String strA0810 = c2r7.A08("seq_num");
        if (strA0810 != null) {
            try {
                i = Integer.parseInt(strA0810);
            } catch (NumberFormatException e) {
                AbstractC19000nL.A04("VideoLoggingUtils", AbstractC10760Rg.A0a("Failed to parse sequence number from string: '", strA0810, '\''), e);
            }
        } else {
            i = 0;
        }
        String strA0811 = c2r7.A08(TraceFieldType.VideoId);
        int i4 = this.A0z;
        if (i > i4 - 1 && strA0811 != null && strA0811.length() != 0) {
            if (i4 > 0 && i > i4) {
                return;
            } else {
                this.A06.DBI("too_many_events", StringFormatUtil.formatStrLocaleSafe("Too many events for same video: (%s)", C2R7.A01(c2r7)));
            }
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A0f;
        if (mobileConfigUnsafeContext.Ac4(36314279200563442L)) {
            c2r7.A0D("elapsed_realtime_ms", SystemClock.elapsedRealtime());
        }
        ((C99284kQ) this.A0D.A00.get()).A03(c2r7);
        if (Boolean.parseBoolean(c2r7.A08("playback_is_live_streaming"))) {
            Boolean boolValueOf = this.A00;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(mobileConfigUnsafeContext.Ac4(36310950651365140L));
                this.A00 = boolValueOf;
            }
            boolean zBooleanValue = boolValueOf.booleanValue();
            if (z) {
                if (!zBooleanValue || c2r7.A07) {
                    c2r7.A0F("upload_this_event_now", "true");
                }
                C190968yu.A00(this.A11).A00.Bfk(c2r7);
            } else if (zBooleanValue) {
                C190968yu.A00(this.A11).A00.Bf6(c2r7);
            } else {
                C190968yu.A00(this.A11).A00.Bgj(c2r7);
            }
        } else if (z) {
            C190968yu.A00(this.A11).A00.Bfk(c2r7);
        }
        Set set2 = this.A0j;
        if (!set2.isEmpty()) {
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        if (C24750yX.areEqual(AbstractC115555c4.A01(C0RG.A0Y), str3) || C24750yX.areEqual(AbstractC115555c4.A01(C0RG.A15), str3)) {
            String strA0812 = c2r7.A08("video_last_start_time_position");
            String strA0813 = c2r7.A08("video_time_position");
            if (strA0812 == null || strA0813 == null) {
                C18960nH.A0G("VideoLoggingUtils", "Failed to report UIH video play event null");
            } else {
                try {
                    Double.parseDouble(strA0812);
                    Double.parseDouble(strA0813);
                    Iterator it2 = this.A0h.iterator();
                    if (it2.hasNext()) {
                        it2.next();
                        c2r7.A08("player_origin");
                        c2r7.A08("player_suborigin");
                        c2r7.A08("upstream_player_source");
                        c2r7.A08("player");
                        throw AnonymousClass001.A0R("shouldNotifyLoggerAboutVideoPlayEvent");
                    }
                } catch (Exception e2) {
                    C18960nH.A0J("VideoLoggingUtils", "Failed to report UIH video play event", e2);
                }
            }
        }
        String strA0814 = c2r7.A08("video_time_position");
        String strA0815 = c2r7.A08("player_suborigin");
        String strA0816 = c2r7.A08("player_origin");
        Integer num3 = C0RG.A01;
        if (C24750yX.areEqual(AbstractC115555c4.A01(num3), str3) && ((strA0816 == null || strA0816.equals(XplatRemoteAsset.UNKNOWN)) && A19.contains(strA0815) && this.A0q)) {
            this.A06.softReport("UnifiedPlayerLauncher", AbstractC10760Rg.A14("video_id=", c2r7.A08(TraceFieldType.VideoId), "; playerOrigin=", strA0816, "; player=", c2r7.A08("player"), ';'), new IllegalArgumentException());
        }
        if (this.A0p) {
            String strA0817 = c2r7.A08(AbstractC50862Ofx.A00(69));
            C18960nH.A0O("VideoLoggingUtils", "VideoEvent: videoId[%s] Event[%s] player[%s] origin[%s] reason[%s] playreason[%s] %s%s", c2r7.A08(TraceFieldType.VideoId), str3, c2r7.A08("player"), strA0816, c2r7.A08("debug_reason"), c2r7.A08("video_play_reason"), strA0814 == null ? "" : AbstractC10760Rg.A0a(" pos=[", strA0814, ']'), "[]".equals(strA0817) ? "" : AbstractC10760Rg.A0Z(" ap=", strA0817));
        }
        Integer num4 = this.A01;
        if (num4 != C0RG.A00) {
            if (num4 != num3 || A18.contains(str3)) {
                c2r7.A08(TraceFieldType.VideoId);
                c2r7.A08("video_last_start_time_position");
                c2r7.A08("video_seek_source_time_position");
                c2r7.A08("video_play_reason");
                c2r7.A08("player");
                c2r7.A08("video_chaining_session_id");
                c2r7.A08("video_chaining_depth_level");
                c2r7.A08("visitation_id");
                c2r7.A08("attribution_id");
                c2r7.A08("network_connected");
                C2R7.A01(c2r7);
            }
        }
    }

    public static void A0O(C2R7 c2r7, List list) {
        String strA00;
        if (list == null || (strA00 = AbstractC53225Q7y.A00(System.currentTimeMillis(), list)) == null) {
            return;
        }
        c2r7.A0E("frame_events", strA00);
    }

    public static void A0P(C62112rg c62112rg, C6I3 c6i3, PlayerOrigin playerOrigin, int i) {
        c62112rg.A7f("player_origin", playerOrigin.A00);
        c62112rg.A7f("player_suborigin", playerOrigin.A01);
        c62112rg.A7f("player_type", c6i3.value);
        c62112rg.A69("video_time_position", Integer.valueOf(i));
    }

    public static void A0Q(C62112rg c62112rg, Long l, String str) {
        c62112rg.A6X("event_creation_time", l);
        c62112rg.A7f("event_severity", "INFO");
        c62112rg.A7f("stream_id", str);
        c62112rg.A7f(Property.SYMBOL_Z_ORDER_SOURCE, C116525do.A08.A02);
    }

    public static void A0R(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, C115545c3 c115545c3, C77173i9 c77173i9, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, float f, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4) throws NumberFormatException {
        C24750yX.A0H(str, 1, c6i3);
        C24750yX.A0G(playerOrigin, 9);
        C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A0X);
        c2r7A00.A0E("streaming_format", str2);
        c2r7A00.A0C("available_qualities", i);
        c2r7A00.A0G("is_abr_enabled", i > 1);
        c2r7A00.A0E(TraceFieldType.StreamType, str4);
        A05(c2r7A00, i2);
        A0L(c2r7A00, str, str5, str6);
        A07(c2r7A00, i3, i4, z2, z3);
        c2r7A00.A0G("is_live_video_rewound", z4);
        c2r7A00.A0B("current_playback_speed", f);
        c2r7A00.A0E("mpd_validation_errors", str9);
        c2r7A00.A0E("client_latency_setting", str10);
        A0O(c2r7A00, list);
        A06(c2r7A00, i5);
        AbstractC50963Ohj.A02(c2r7A00, videoPlayerParams, str3);
        if (str7 != null) {
            c2r7A00.A0E("displayed_frames", str7);
        }
        A09(c2r7A00, fbUserSession, c6i3, playerOrigin, c115545c3, c77173i9, str3, str8, z, false);
    }

    public static void A0S(C7B3 c7b3) throws JSONException {
        if (c7b3.A00 == null) {
            JSONObject jSONObject = new JSONObject();
            c7b3.A00 = jSONObject;
            jSONObject.put("position_ms", c7b3.A02);
            jSONObject.put("time_ms", c7b3.A03);
            jSONObject.put("duration_ms", c7b3.A01);
            jSONObject.put("induced_in_play_stall_position_ms", (Object) null);
            jSONObject.put("induced_in_play_stall_latency_ms", (Object) null);
        }
    }

    public static final boolean A0T(C115545c3 c115545c3, String str, String str2) {
        PlayerOrigin playerOrigin;
        String str3;
        return C18N.A1X(c115545c3.A0f, 36314279200235759L) && c115545c3.A02 > 0 && (str3 = (playerOrigin = PlayerOrigin.A0I).A01) != null && C24750yX.areEqual(playerOrigin.A00, str) && C24750yX.areEqual(str3, str2);
    }

    public static final boolean A0U(String str, String str2) {
        C24750yX.A0G(str, 0);
        Set setA0x = (Set) A16.A03(str);
        if (setA0x == null) {
            setA0x = AnonymousClass001.A0x();
        } else if (setA0x.contains(str2)) {
            return false;
        }
        Set setA03 = C07260Aa.A03(setA0x);
        setA03.add(str2);
        A16.A05(str, setA03);
        return true;
    }

    public final C56332fO A0V(C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, C6PD c6pd, C6PD c6pd2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, float f, int i, int i2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        PhL phL;
        C24750yX.A0G(c6i3, 0);
        C24750yX.A0G(str4, 11);
        C143506nH c143506nH = (C143506nH) C273418w.A0D(this.A0b);
        Set set = A15;
        if (set == null) {
            C24750yX.A0O("potentialTransitionVideos");
            throw C0RU.createAndThrow();
        }
        boolean zContains = set.contains(str2);
        if (AbstractC50963Ohj.A03(playerOrigin, str2, c143506nH.A07.A06())) {
            C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c143506nH.A04), "stall_detail"), 211);
            if (playerOrigin == null) {
                playerOrigin = PlayerOrigin.A0m;
            }
            if (C0JZ.A00(c56332fO) && str2 != null) {
                c56332fO.A0C(TraceFieldType.VideoId, str2);
                c56332fO.A0C("player", c6i3.value);
                c56332fO.A0C("player_origin", playerOrigin.A00);
                String str10 = playerOrigin.A01;
                if (str10 == null) {
                    str10 = XplatRemoteAsset.UNKNOWN;
                }
                c56332fO.A0C("player_suborigin", str10);
                C0M4 c0m4 = c143506nH.A00.A00;
                c56332fO.A0C("data_connection_quality", ((FbDataConnectionManager) c0m4.get()).A06().toString());
                c56332fO.A0A("is_network_connected", Boolean.valueOf(FbNetworkManager.A07(c143506nH.A02.A00)));
                c56332fO.A0A("in_play_stall", Boolean.valueOf(z5));
                c56332fO.A0A(AbstractC50862Ofx.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), Boolean.valueOf(AnonymousClass001.A1P(videoPlayerParams.A1M ? 1 : 0, 1)));
                c56332fO.A0A("is_templated_manifest", Boolean.valueOf(z));
                c56332fO.A0B("fb_bandwidth", Long.valueOf(((long) ((FbDataConnectionManager) c0m4.get()).A02()) * 1000));
                c56332fO.A0C("streaming_format", str);
                c56332fO.A0C(TraceFieldType.StreamType, str4);
                c56332fO.A00.A5g("absolute_video_time_position", Double.valueOf(j / 1000.0d));
                c56332fO.A00.A5g("video_last_start_time_position", Double.valueOf(i2 / 1000.0d));
                c56332fO.A0C("video_play_reason", str3);
                c56332fO.A0A("is_fbms", Boolean.valueOf(z2));
                c56332fO.A0B("live_edge_position_ms", Long.valueOf(j2));
                c56332fO.A0B("live_manifest_last_video_frame_time_ms", Long.valueOf(j3));
                c56332fO.A0B("live_stale_manifest_count", Long.valueOf(j4));
                c56332fO.A0A("suspected_microstall_from_setting_surface", Boolean.valueOf(z3));
                c56332fO.A0C("device_type", (C273418w.A0K(c143506nH.A01) ? EnumC51011OiV.A03 : EnumC51011OiV.A02).value);
                C0M4 c0m42 = c143506nH.A03.A00;
                c56332fO.A0B(C18M.A00(22), C18N.A0l(((HTD) c0m42.get()).A07()));
                c56332fO.A0B(C18M.A00(34), C18N.A0l(((HTD) c0m42.get()).A05()));
                c56332fO.A0C("debug_reason", str7);
                c56332fO.A0A("is_live_video_rewound", Boolean.valueOf(z4));
                c56332fO.A0A("sponsored", Boolean.valueOf(AnonymousClass001.A1P(videoPlayerParams.A1i ? 1 : 0, 1)));
                c56332fO.A0B("video_buffer_position", Long.valueOf(j6));
                c56332fO.A0B("audio_buffer_position", Long.valueOf(j7));
                c56332fO.A0B("time_ms_since_last_manifest_refresh", Long.valueOf(j5 != 0 ? SystemClock.elapsedRealtime() - j5 : 0L));
                c56332fO.A00.A5g("mos_score", Double.valueOf(f));
                c56332fO.A0C("available_video_bitrates", str6);
                c56332fO.A0A("playback_is_first_video", Boolean.valueOf(z6));
                c56332fO.A0B("exoplayer_init_stall", Long.valueOf(j8));
                c56332fO.A0A("playback_is_live_streaming", Boolean.valueOf(AnonymousClass001.A1P(videoPlayerParams.A1a ? 1 : 0, 1)));
                c56332fO.A0A(AbstractC50862Ofx.A00(92), Boolean.valueOf(AnonymousClass001.A1P(videoPlayerParams.A1g ? 1 : 0, 1)));
                c56332fO.A0A("is_spherical_fallback", Boolean.valueOf(AnonymousClass001.A1P(videoPlayerParams.A1h ? 1 : 0, 1)));
                c56332fO.A0A("has_been_live", Boolean.valueOf(zContains));
                SphericalVideoParams sphericalVideoParams = videoPlayerParams.A0Z;
                if (sphericalVideoParams != null && (phL = sphericalVideoParams.A06) != null) {
                    c56332fO.A0C("projection", String.valueOf(phL));
                }
                EnumC51013OiX enumC51013OiXA00 = videoPlayerParams.A00();
                if (enumC51013OiXA00 != null) {
                    c56332fO.A0C("audio_ch_conf", String.valueOf(enumC51013OiXA00));
                }
                int i3 = videoPlayerParams.A0N;
                if (i3 != -1) {
                    c56332fO.A0B(C18M.A00(585), C18N.A0l(i3));
                }
                c56332fO.A0C("data_latency_quality", ((FbDataConnectionManager) c0m4.get()).A05().toString());
                c56332fO.A0B("fb_latency", Long.valueOf((long) ((FbDataConnectionManager) c0m4.get()).A03()));
                c56332fO.A0B("video_bandwidth", Long.valueOf(((C111265Jo) C273418w.A0D(c143506nH.A06)).A0E.A00.A01()));
                C1BN.A0A();
                if (C18N.A1X(C1CO.A08(), 36314279200432369L) && str5 != null) {
                    c56332fO.A0C("url", str5);
                }
                c56332fO.A0B("available_qualities", C18N.A0l(i));
                c56332fO.A0A("is_abr_enabled", Boolean.valueOf(i > 1));
                if (c6pd != null) {
                    c56332fO.A0C("representation_id", c6pd.f385id);
                    c56332fO.A0C("codec", c6pd.codecs);
                    c56332fO.A0B("video_width", C18N.A0l(c6pd.width));
                    c56332fO.A0B("video_height", C18N.A0l(c6pd.height));
                    c56332fO.A0B(TraceFieldType.Bitrate, C18N.A0l(c6pd.bitrate));
                    c56332fO.A0C("quality_label", c6pd.fbQualityLabel);
                    c56332fO.A0C("codec", c6pd.codecs);
                    c56332fO.A0C("mime", c6pd.mimeType);
                    c56332fO.A0C("audio_representation_id", c6pd2 != null ? c6pd2.f385id : null);
                }
                c56332fO.A0C("last_latency_action_type", str8);
                c56332fO.A0B("time_since_last_latency_action_ms", Long.valueOf(j9));
                C127125yt c127125yt = (C127125yt) ((C60252oL) C273418w.A0D(((C157027Xn) C273418w.A0D(c143506nH.A05)).A00)).mAppNetSessionIdInfo.get();
                if (c127125yt != null) {
                    c56332fO.A0C("app_net_session_transaction_id", c127125yt.A06);
                    c56332fO.A0C("app_net_session_connection_id", c127125yt.A03);
                    c56332fO.A0C("app_net_session_user_session_id", c127125yt.A07);
                    c56332fO.A0C("app_net_session_network_logging_id", c127125yt.A05);
                }
                if (str9 != null) {
                    c56332fO.A0C("video_player_session_id", str9);
                }
                return c56332fO;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:212:0x03cc, code lost:
    
        if (r70.length() != 0) goto L151;
     */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0W(FbUserSession fbUserSession, C6I4 c6i4, C51101Ok7 c51101Ok7, C6I3 c6i3, PlayerOrigin playerOrigin, C6JJ c6jj, VideoPlayerParams videoPlayerParams, C6PD c6pd, C6PD c6pd2, AbstractC38141kx abstractC38141kx, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) throws JSONException, NumberFormatException {
        C2R7 c2r7;
        boolean z12;
        String str23;
        String strValueOf;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        C24750yX.A0G(c6i3, 2);
        C24750yX.A0G(str2, 8);
        C24750yX.A0G(str3, 10);
        C24750yX.A0G(playerOrigin, 13);
        C24750yX.A0G(c6i4, 22);
        if (A0t(playerOrigin, str4, str19, str21, i3, true)) {
            String strA03 = A03(str2, str7);
            String str24 = c6i3.value;
            c2r7 = new C2R7(AbstractC115555c4.A01(C0RG.A0N));
            c2r7.A0E("streaming_format", str);
            c2r7.A0E("debug_reason", str2);
            double d = i3 / 1000.0f;
            c2r7.A0B("video_time_position", d);
            c2r7.A0E(TraceFieldType.StreamType, str3);
            C2R7.A02(c2r7);
            c2r7.A0E("video_play_reason", strA03);
            c2r7.A0E("channel_eligibility", c6i4.eligibility);
            c2r7.A0E("video_infra_product_key", str22);
            c2r7.A0E("player_version", str8);
            c2r7.A0C("current_volume", A00(this));
            c2r7.A0G("is_templated_manifest", z);
            c2r7.A0G("is_fbms", z2);
            c2r7.A0C("duration_ms", i5);
            c2r7.A0G("is_live_video_rewound", z3);
            c2r7.A0E("fb_manifest_identifier", str9);
            c2r7.A0G("is_predictive_playback", z4);
            c2r7.A0G("playback_is_first_video", z5);
            c2r7.A0G("is_warmed_up", z6);
            c2r7.A0G("is_secondary_channel_enabled", z7);
            c2r7.A0B("current_playback_speed", f);
            c2r7.A0E("mpd_validation_errors", str16);
            c2r7.A0E("client_latency_setting", str17);
            c2r7.A0G("is_sr_applied", z8);
            c2r7.A0G("is_surface_view", z9);
            c2r7.A0G("is_rendered_as_delayed_skip_ad", z11);
            if (this.A0n) {
                c2r7.A0E("fbvp_session_id", str5);
            }
            if (str18 != null && str18.length() != 0) {
                c2r7.A0E("instream_video_ad_break", str18);
            }
            if (str11 != null) {
                c2r7.A0E("video_decoder_name", str11);
            }
            c2r7.A0G("is_auto_advanced", this.A0l.get());
            z12 = false;
            if (str15.length() != 0 && this.A0t && AbstractC18130li.A0V(str15, "audio_stall", false)) {
                c2r7.A0G("is_audio_stalling", true);
            }
            boolean z13 = videoPlayerParams.A1i;
            if (z13) {
                Integer numA00 = ((C48246Mxr) C273418w.A0D(this.A0C)).A00(String.valueOf(A01(this, abstractC38141kx)));
                if (numA00 != null) {
                    int iA07 = (int) AbstractC93734aB.A07(C273418w.A00(this.A0G));
                    c2r7.A0C("ad_impression_client_ts", numA00.intValue());
                    c2r7.A0C("action_client_ts", iA07);
                }
            }
            A04(c2r7);
            if (str6 != null) {
                c2r7.A0E("downstream_share_navigation_events_count_string", str6);
            }
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s; VcodecinitMs %d; AcodecinitMs %d", str2, Integer.valueOf(i7), Integer.valueOf(i8));
            C24750yX.A0C(strLocaleSafe);
            if (str12 == null || str12.length() == 0) {
                if (str13 != null) {
                }
                c2r7.A0E("debug_reason", strLocaleSafe);
                A06(c2r7, i6);
                A0K(c2r7, c6pd, c6pd2, i, i2);
                AbstractC50963Ohj.A02(c2r7, videoPlayerParams, str4);
                A0E(c2r7, c51101Ok7);
                A0G(c2r7, this);
                A0A(c2r7, (C44876L9q) this.A0J.A00.get());
                if (str24 != null) {
                    ((LAH) this.A0L.A00.get()).A00(str4);
                }
                A0H(c2r7, this, str4);
                if (c6jj != null) {
                    A0F(c2r7, c6jj, str4);
                }
                if (str14 != null) {
                    c2r7.A0E("session_validation_token", str14);
                }
                if (videoPlayerParams.A1h) {
                    C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A0Q);
                    c2r7A00.A0E("debug_reason", str2);
                    c2r7A00.A0B("video_time_position", d);
                    AbstractC50963Ohj.A02(c2r7A00, videoPlayerParams, str4);
                    A09(c2r7A00, fbUserSession, c6i3, playerOrigin, this, abstractC38141kx, str4, null, AnonymousClass001.A1P(z13 ? 1 : 0, 1), false);
                }
                if (((MobileConfigUnsafeContext) C103434sb.A01((C103434sb) this.A0I.A00.get())).Ac4(36311556215016789L)) {
                    c2r7.A0G("is_mixed_codec_manifest", z10);
                }
                if (this.A0g.A0D()) {
                    c2r7.A0E("player_reuse_state", str20);
                }
                ImmutableMap immutableMap = videoPlayerParams.A0e;
                if (z13) {
                    if (immutableMap != null && (strValueOf = String.valueOf(immutableMap.get("app_id"))) != null) {
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A0f;
                        String strBGD = mobileConfigUnsafeContext.BGD(36883731734726106L);
                        C24750yX.A0C(strBGD);
                        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36320781781386034L);
                        if (AbstractC18130li.A0V(strBGD, strValueOf, false) || zAc4) {
                            C34044G1o c34044G1o = (C34044G1o) C272118f.A01(99484);
                            CharSequence charSequence5 = (CharSequence) immutableMap.get("ad_id");
                            if (charSequence5 != null && charSequence5.length() != 0 && (charSequence = (CharSequence) immutableMap.get("app_id")) != null && charSequence.length() != 0 && (charSequence2 = (CharSequence) immutableMap.get("package_name")) != null && charSequence2.length() != 0 && (charSequence3 = (CharSequence) immutableMap.get("referrer")) != null && charSequence3.length() != 0 && (charSequence4 = (CharSequence) immutableMap.get("client_token")) != null && charSequence4.length() != 0 && str4 != null && str4.length() != 0 && str5.length() != 0) {
                                String strValueOf2 = String.valueOf(immutableMap.get("ad_id"));
                                String strValueOf3 = String.valueOf(immutableMap.get("app_id"));
                                String strValueOf4 = String.valueOf(immutableMap.get("package_name"));
                                String strValueOf5 = String.valueOf(immutableMap.get("referrer"));
                                String strValueOf6 = String.valueOf(immutableMap.get("client_token"));
                                C0CN c0cn = new C0CN();
                                Handler handlerA09 = AnonymousClass001.A09();
                                handlerA09.postDelayed(new HFX(handlerA09, c34044G1o, fbUserSession, strValueOf6, strValueOf2, str4, strValueOf3, strValueOf5, strValueOf4, c0cn), 0L);
                            }
                        }
                    }
                    z12 = true;
                }
            } else if (str13 == null) {
                str23 = "error";
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s; %s", strLocaleSafe, str23);
                c2r7.A0E(TraceFieldType.Error, str12);
                c2r7.A0E("error_user_info", str13);
                c2r7.A0E("debug_reason", strLocaleSafe);
                A06(c2r7, i6);
                A0K(c2r7, c6pd, c6pd2, i, i2);
                AbstractC50963Ohj.A02(c2r7, videoPlayerParams, str4);
                A0E(c2r7, c51101Ok7);
                A0G(c2r7, this);
                A0A(c2r7, (C44876L9q) this.A0J.A00.get());
                if (str24 != null) {
                }
                A0H(c2r7, this, str4);
                if (c6jj != null) {
                }
                if (str14 != null) {
                }
                if (videoPlayerParams.A1h) {
                }
                if (((MobileConfigUnsafeContext) C103434sb.A01((C103434sb) this.A0I.A00.get())).Ac4(36311556215016789L)) {
                }
                if (this.A0g.A0D()) {
                }
                ImmutableMap immutableMap2 = videoPlayerParams.A0e;
                if (z13) {
                }
            }
            if (str13.length() != 0) {
                str23 = "retry_after_error";
            }
            strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s; %s", strLocaleSafe, str23);
            c2r7.A0E(TraceFieldType.Error, str12);
            c2r7.A0E("error_user_info", str13);
            c2r7.A0E("debug_reason", strLocaleSafe);
            A06(c2r7, i6);
            A0K(c2r7, c6pd, c6pd2, i, i2);
            AbstractC50963Ohj.A02(c2r7, videoPlayerParams, str4);
            A0E(c2r7, c51101Ok7);
            A0G(c2r7, this);
            A0A(c2r7, (C44876L9q) this.A0J.A00.get());
            if (str24 != null) {
            }
            A0H(c2r7, this, str4);
            if (c6jj != null) {
            }
            if (str14 != null) {
            }
            if (videoPlayerParams.A1h) {
            }
            if (((MobileConfigUnsafeContext) C103434sb.A01((C103434sb) this.A0I.A00.get())).Ac4(36311556215016789L)) {
            }
            if (this.A0g.A0D()) {
            }
            ImmutableMap immutableMap22 = videoPlayerParams.A0e;
            if (z13) {
            }
        } else {
            String str25 = c6i3.value;
            c2r7 = new C2R7(AbstractC115555c4.A01(C0RG.A0j));
            c2r7.A0E("streaming_format", str);
            c2r7.A0E(TraceFieldType.StreamType, str3);
            c2r7.A0E("debug_reason", str2);
            c2r7.A0B("video_time_position", i3 / 1000.0f);
            c2r7.A0E("video_play_reason", A03(str2, str7));
            c2r7.A0E("channel_eligibility", c6i4.eligibility);
            c2r7.A0E("player_version", str8);
            c2r7.A0C("current_volume", A00(this));
            c2r7.A0G("is_templated_manifest", z);
            c2r7.A0G("is_fbms", z2);
            c2r7.A0C("duration_ms", i5);
            c2r7.A0E("video_infra_product_key", str22);
            c2r7.A0G("is_live_video_rewound", z3);
            c2r7.A0G("is_predictive_playback", z4);
            c2r7.A0G("playback_is_first_video", z5);
            c2r7.A0E("fb_manifest_identifier", str9);
            c2r7.A0E("mpd_validation_errors", str16);
            c2r7.A0G("is_secondary_channel_enabled", z7);
            c2r7.A0B("current_playback_speed", f);
            c2r7.A0E("client_latency_setting", str17);
            c2r7.A0G("is_surface_view", z9);
            if (this.A0n) {
                c2r7.A0E("fbvp_session_id", str5);
            }
            if (str11 != null) {
                c2r7.A0E("video_decoder_name", str11);
            }
            A04(c2r7);
            A0M(c2r7, str2, str12, str13, null);
            A06(c2r7, i6);
            A0K(c2r7, c6pd, c6pd2, i, i2);
            A0E(c2r7, c51101Ok7);
            AbstractC50963Ohj.A02(c2r7, videoPlayerParams, str4);
            A0G(c2r7, this);
            A0A(c2r7, (C44876L9q) this.A0J.A00.get());
            if (str6 != null) {
                c2r7.A0E("downstream_share_navigation_events_count_string", str6);
            }
            if (str14 != null) {
                c2r7.A0E("session_validation_token", str14);
            }
            if (c6jj != null) {
                A0F(c2r7, c6jj, str4);
            }
            if (str25 != null) {
                ((LAH) this.A0L.A00.get()).A00(str4);
            }
            if (this.A0g.A0D()) {
                c2r7.A0E("player_reuse_state", str20);
            }
            z12 = false;
            if (videoPlayerParams.A1i) {
                z12 = true;
            }
        }
        A09(c2r7, fbUserSession, c6i3, playerOrigin, this, abstractC38141kx, str4, str10, z12, false);
    }

    public final void A0X(FbUserSession fbUserSession, C6I4 c6i4, C6I3 c6i3, PlayerOrigin playerOrigin, C6JJ c6jj, VideoPlayerParams videoPlayerParams, AbstractC38141kx abstractC38141kx, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, double d, float f, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4) throws NumberFormatException {
        C24750yX.A0G(str, 3);
        C24750yX.A0G(str2, 5);
        C24750yX.A0G(playerOrigin, 8);
        C24750yX.A0G(c6i4, 12);
        Integer num2 = A0t(playerOrigin, str4, str15, str19, i, false) ? C0RG.A00 : C0RG.A01;
        String strA03 = A03(str, str5);
        C2R7 c2r7 = new C2R7(AbstractC115555c4.A01(C0RG.A01));
        c2r7.A0E("debug_reason", str);
        c2r7.A0E(TraceFieldType.StreamType, str2);
        c2r7.A0E("streaming_format", str3);
        c2r7.A0E("vencode", str7);
        C2R7.A02(c2r7);
        c2r7.A0E("state", num2.intValue() != 0 ? "unpaused" : "started");
        c2r7.A0E("video_infra_product_key", str20);
        c2r7.A0E("video_play_reason", strA03);
        c2r7.A0E("player_version", str6);
        c2r7.A0E("channel_eligibility", c6i4.eligibility);
        c2r7.A0G("dash_manifest_available", z);
        c2r7.A0C("duration_ms", i2);
        c2r7.A0G("is_live_video_rewound", z2);
        c2r7.A0G("playback_is_first_video", z3);
        c2r7.A0E("fbvp_session_id", str11);
        c2r7.A0G("latency_sensitive_broadcast", z4);
        c2r7.A0B("current_playback_speed", f);
        c2r7.A0A(num, "induced_start_stall_latency_ms");
        if (str17 != null) {
            c2r7.A0E("player_reuse_failure_reason", str17);
        }
        if (str18 != null) {
            c2r7.A0E("player_reuse_failure_detail", str18);
        }
        if (d > 0.0d) {
            c2r7.A0B("watch_time_prediction_seconds", d);
        }
        String str21 = videoPlayerParams.A0n;
        if (str21 != null) {
            c2r7.A0E("fb_shorts_viewer_session_id", str21);
        }
        if (str14 != null && str14.length() != 0) {
            c2r7.A0E("instream_video_ad_break", str14);
        }
        if (this.A0g.A0D()) {
            c2r7.A0E("player_reuse_state", str16);
        }
        A04(c2r7);
        if (str12 != null) {
            c2r7.A0E("downstream_share_navigation_events_count_string", str12);
        }
        if (str4 != null) {
            this.A07.A05(str4, str4);
        }
        A0M(c2r7, str, str8, str9, null);
        A06(c2r7, i3);
        AbstractC50963Ohj.A02(c2r7, videoPlayerParams, str4);
        A0G(c2r7, this);
        if (i != -1) {
            c2r7.A0B("video_time_position", i / 1000.0f);
        }
        A0H(c2r7, this, str4);
        if (c6jj != null) {
            A0F(c2r7, c6jj, str4);
        }
        if (str13 != null) {
            c2r7.A0E("session_validation_token", str13);
        }
        A09(c2r7, fbUserSession, c6i3, playerOrigin, this, abstractC38141kx, str4, str10, videoPlayerParams.A1i, false);
    }

    public final void A0Y(FbUserSession fbUserSession, C7Z5 c7z5, C7Z5 c7z52, C51101Ok7 c51101Ok7, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, C6PD c6pd, C6PD c6pd2, AbstractC38141kx abstractC38141kx, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, long j, long j2, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) throws JSONException, NumberFormatException {
        C24750yX.A0G(c6i3, 2);
        C24750yX.A0G(str2, 8);
        C24750yX.A0G(playerOrigin, 13);
        C24750yX.A0G(str8, 25);
        if (str2.equals(EnumC105054wK.A0S.value)) {
            return;
        }
        if (A0T(this, playerOrigin.A00, playerOrigin.A01) && str3 != null && str3.length() != 0 && C24750yX.areEqual(EnumC105054wK.A2V.value, str2)) {
            this.A0B.A04(str3);
            Set set = this.A0i;
            synchronized (set) {
                set.remove(str3);
            }
        }
        C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A0Y);
        c2r7A00.A0E("fbvp_session_id", str4);
        c2r7A00.A0E("streaming_format", str);
        c2r7A00.A0E(TraceFieldType.StreamType, str8);
        AbstractC93764aE.A0q(c2r7A00, "debug_reason", str2, i3, i4);
        A0L(c2r7A00, str2, str6, str7);
        A07(c2r7A00, i5, i6, z, z2);
        c2r7A00.A0D("blackscreen_duration_ms", j);
        c2r7A00.A0G("is_live_video_rewound", z3);
        c2r7A00.A0C("dropped_frame_count", i7);
        c2r7A00.A0C("large_dropped_frame_count", i8);
        c2r7A00.A0C("very_large_dropped_frame_count", i9);
        c2r7A00.A0C("total_frame_count", i7 + i10);
        c2r7A00.A0E("dropped_frame_bucket_count", str15);
        c2r7A00.A0C("average_decode_time_in_ms", i11);
        c2r7A00.A0C("average_render_time_in_ms", i12);
        c2r7A00.A0G("playback_is_first_video", z4);
        c2r7A00.A0E("audio_avg_value", String.valueOf(i13));
        c2r7A00.A0E("num_of_audio_samples", String.valueOf(i14));
        c2r7A00.A0G("is_sr_applied", z9);
        c2r7A00.A0G("is_surface_view", z10);
        C0M4 c0m4 = this.A0I.A00;
        if (C18N.A1X(C103434sb.A01((C103434sb) c0m4.get()), 36311556215016789L)) {
            c2r7A00.A0G("is_mixed_codec_manifest", z7);
        }
        if (C18N.A1X(C103434sb.A01((C103434sb) c0m4.get()), 36311556215082326L)) {
            c2r7A00.A0G("video_codec_switched_during_playback", z8);
        }
        if (C18N.A1X(C103434sb.A01((C103434sb) c0m4.get()), 36311556229041575L)) {
            c2r7A00.A0E("dynamic_decision", AbstractC10760Rg.A1D("constrainedBuffer:", z11));
        }
        A0M(c2r7A00, str2, str10, str11, null);
        A0K(c2r7A00, c6pd, c6pd2, i, i2);
        A0B(c2r7A00, (C99234kL) C273418w.A0D(this.A0F));
        A04(c2r7A00);
        AbstractC50963Ohj.A02(c2r7A00, videoPlayerParams, str3);
        A0C(c2r7A00, c7z5, c51101Ok7);
        A0D(c2r7A00, c7z52, this);
        if (this.A0u) {
            c2r7A00.A0G("is_stalling", z5);
            c2r7A00.A0G("is_broadcast_interrupted", z6);
            A08(c2r7A00, j2, j3);
            c2r7A00.A0G("network_connected", ((z5 || z6 || j3 <= j2) && this.A0s) ? ((FbNetworkManager) C273418w.A0D(this.A0P)).A0T() : FbNetworkManager.A07(this.A0P.A00));
        }
        A0G(c2r7A00, this);
        if (this.A0x && str9 != null) {
            c2r7A00.A0E("url", str9);
        }
        if (str2.equals(EnumC105054wK.A0K.value)) {
            A0I(c2r7A00, this, str3);
        }
        if (str12 != null) {
            c2r7A00.A0E("displayed_frames", str12);
        }
        if (str14 != null) {
            c2r7A00.A0E("session_validation_token", str14);
        }
        if (str5 != null) {
            c2r7A00.A0E("downstream_share_navigation_events_count_string", str5);
        }
        A0O(c2r7A00, list);
        A06(c2r7A00, i15);
        if (str3 != null) {
            LAH lah = (LAH) C273418w.A0D(this.A0L);
            Map map = lah.A02;
            map.remove(str3);
            if (map.isEmpty()) {
                lah.A00 = false;
            }
        }
        A09(c2r7A00, fbUserSession, c6i3, playerOrigin, this, abstractC38141kx, str3, str13, videoPlayerParams.A1i, false);
    }

    public final void A0Z(FbUserSession fbUserSession, C7Z5 c7z5, C7Z5 c7z52, C51101Ok7 c51101Ok7, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, C6PD c6pd, C6PD c6pd2, AbstractC38141kx abstractC38141kx, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) throws JSONException, NumberFormatException {
        int i14;
        C24750yX.A0G(c6i3, 2);
        C24750yX.A0G(playerOrigin, 12);
        C24750yX.A0G(str7, 24);
        C0M4 c0m4 = this.A0L.A00;
        LAH lah = (LAH) c0m4.get();
        if (str2 == null || !lah.A02.containsKey(str2)) {
            return;
        }
        C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A15);
        c2r7A00.A0E("fbvp_session_id", str3);
        c2r7A00.A0E("streaming_format", str);
        AbstractC93764aE.A0q(c2r7A00, TraceFieldType.StreamType, str7, i3, i4);
        A0L(c2r7A00, null, str5, str6);
        A07(c2r7A00, i5, i6, z2, z3);
        c2r7A00.A0G("is_live_video_rewound", z4);
        c2r7A00.A0C("dropped_frame_count", i7);
        c2r7A00.A0C("large_dropped_frame_count", i8);
        c2r7A00.A0C("very_large_dropped_frame_count", i9);
        c2r7A00.A0C("total_frame_count", i7 + i10);
        c2r7A00.A0E("dropped_frame_bucket_count", str11);
        c2r7A00.A0C("average_decode_time_in_ms", i11);
        c2r7A00.A0C("average_render_time_in_ms", i12);
        c2r7A00.A0G("playback_is_first_video", z5);
        C0M4 c0m42 = this.A0I.A00;
        if (C18N.A1X(C103434sb.A01((C103434sb) c0m42.get()), 36311556215016789L)) {
            c2r7A00.A0G("is_mixed_codec_manifest", z7);
        }
        if (C18N.A1X(C103434sb.A01((C103434sb) c0m42.get()), 36311556215082326L)) {
            c2r7A00.A0G("video_codec_switched_during_playback", z8);
        }
        A0O(c2r7A00, list);
        A06(c2r7A00, i13);
        A0K(c2r7A00, c6pd, c6pd2, i, i2);
        A0B(c2r7A00, (C99234kL) C273418w.A0D(this.A0F));
        AbstractC50963Ohj.A02(c2r7A00, videoPlayerParams, str2);
        A0C(c2r7A00, c7z5, c51101Ok7);
        A0D(c2r7A00, c7z52, this);
        if (this.A0u) {
            c2r7A00.A0G("is_stalling", z6);
        }
        c2r7A00.A0G("network_connected", FbNetworkManager.A07(this.A0P.A00));
        A0G(c2r7A00, this);
        if (this.A0x && str8 != null) {
            c2r7A00.A0E("url", str8);
        }
        if (str9 != null) {
            c2r7A00.A0E("displayed_frames", str9);
        }
        if (z && (i14 = this.A03) != 0) {
            C17340kF c17340kF = this.A0B;
            AtomicInteger atomicInteger = (AtomicInteger) c17340kF.A03(str2);
            if (atomicInteger == null) {
                c17340kF.A05(str2, new AtomicInteger(0));
            } else if (atomicInteger.intValue() < i14) {
                atomicInteger.getAndIncrement();
                atomicInteger.intValue();
            }
        }
        if (str4 != null) {
            c2r7A00.A0E("downstream_share_navigation_events_count_string", str4);
        }
        LAH lah2 = (LAH) c0m4.get();
        Map map = lah2.A02;
        map.remove(str2);
        if (map.isEmpty()) {
            lah2.A00 = false;
        }
        A09(c2r7A00, fbUserSession, c6i3, playerOrigin, this, abstractC38141kx, str2, str10, videoPlayerParams.A1i, false);
    }

    public final void A0a(FbUserSession fbUserSession, C51101Ok7 c51101Ok7, C6I3 c6i3, PlayerOrigin playerOrigin, C6JJ c6jj, VideoPlayerParams videoPlayerParams, AbstractC38141kx abstractC38141kx, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i, int i2, int i3, int i4, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4) throws JSONException, NumberFormatException {
        C24750yX.A0G(c6i3, 2);
        C24750yX.A0G(str2, 4);
        C24750yX.A0G(str3, 6);
        C24750yX.A0G(playerOrigin, 9);
        Integer num = A0t(playerOrigin, str4, str14, str15, i, false) ? C0RG.A00 : C0RG.A01;
        String strA03 = A03(str2, str6);
        C2R7 c2r7 = new C2R7(AbstractC115555c4.A01(C0RG.A0C));
        c2r7.A0E("fbvp_session_id", str5);
        c2r7.A0E("streaming_format", str);
        c2r7.A0E("debug_reason", str2);
        c2r7.A0E("video_infra_product_key", str16);
        c2r7.A0E(TraceFieldType.StreamType, str3);
        C2R7.A02(c2r7);
        c2r7.A0E("state", num.intValue() != 0 ? "unpaused" : "started");
        c2r7.A0E("video_play_reason", strA03);
        c2r7.A0E("player_version", str7);
        c2r7.A0C("duration_ms", i3);
        c2r7.A0G("is_live_video_rewound", z);
        c2r7.A0G("is_broadcast_interrupted", z4);
        c2r7.A0B("video_time_position", i / 1000.0f);
        c2r7.A0B("video_buffer_end_position", j / 1000.0d);
        c2r7.A0B("playback_duration", j2 / 1000.0d);
        c2r7.A0D("buffer_end_to_live_head_delta_ms", (long) Math.max(0.0d, j2 - j));
        c2r7.A0G("playback_is_first_video", z2);
        c2r7.A0E("error_user_info", str11);
        if (str13 != null) {
            c2r7.A0E("video_decoder_name", str13);
        }
        if (this.A0t) {
            c2r7.A0G("is_audio_stalling", z3);
        }
        c2r7.A0G("network_connected", ((FbNetworkManager) this.A0P.A00.get()).A0R());
        A0M(c2r7, str2, str9, str10, str11);
        A06(c2r7, i4);
        A0B(c2r7, (C99234kL) this.A0F.A00.get());
        AbstractC50963Ohj.A02(c2r7, videoPlayerParams, str4);
        A0E(c2r7, c51101Ok7);
        A0G(c2r7, this);
        if (this.A0x && str8 != null) {
            c2r7.A0E("url", str8);
        }
        LAH lah = (LAH) this.A0L.A00.get();
        if (str4 != null) {
            lah.A02.remove(str4);
        }
        A0H(c2r7, this, str4);
        if (c6jj != null) {
            A0F(c2r7, c6jj, str4);
        }
        A09(c2r7, fbUserSession, c6i3, playerOrigin, this, abstractC38141kx, str4, str12, videoPlayerParams.A1i, false);
    }

    public final void A0b(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, VideoDataSource videoDataSource, VideoPlayerParams videoPlayerParams, C6PD c6pd, C6PD c6pd2, Optional optional, Optional optional2, Exception exc, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, int i2, int i3, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4) {
        Uri uri;
        Uri uri2;
        boolean zA1W = AbstractC93744aC.A1W(str);
        if (str2 != null) {
            try {
                if (this.A07.A03(str2) != null) {
                    if (exc == null) {
                        C18960nH.A0N("VideoLoggingUtils", "%s: %s", "reason", str);
                    } else {
                        C18960nH.A0K("VideoLoggingUtils", "%s: %s", exc, "reason", str);
                    }
                    String str13 = c6i3.value;
                    String string = (videoDataSource == null || (uri2 = videoDataSource.A07) == null) ? null : uri2.toString();
                    C52R c52r = (C52R) C273418w.A0D(this.A0c);
                    String str14 = optional.isPresent() ? ((EnumC51121OkR) optional.get()).value : null;
                    String strA00 = optional2.isPresent() ? ((EnumC51000OiK) optional2.get()).reliabilityLabel.A00() : null;
                    String strA0n = AbstractC10760Rg.A0n("player_error_", str14, strA00, '_');
                    QuickPerformanceLogger quickPerformanceLogger = c52r.A0F;
                    quickPerformanceLogger.markEventBuilder(817901174, strA0n).setLevel(3).annotate("message", str).annotate("errorDomain", str14).annotate("errorCode", strA00).report();
                    C1BN.A09();
                    if (C52R.A06(c52r) || AbstractC131976Ja.A00()) {
                        int iHashCode = str2.hashCode();
                        quickPerformanceLogger.markerStart(1900578, iHashCode);
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.put("state", AbstractC53221Q7u.A00(C0RG.A06));
                        mapA0w.put("time_ms", Long.toString(System.currentTimeMillis()));
                        mapA0w.put(TraceFieldType.VideoId, str2);
                        mapA0w.put("player_id", String.valueOf(str7));
                        mapA0w.put("vp_session_id", str8);
                        mapA0w.put("play_version", str5);
                        if (str14 != null) {
                            mapA0w.put(TraceFieldType.ErrorDomain, str14);
                        }
                        if (strA00 != null) {
                            mapA0w.put(TraceFieldType.ErrorCode, strA00);
                        }
                        mapA0w.put("error_details", str);
                        AbstractC93744aC.A1M(playerOrigin, "player_origin", mapA0w);
                        AbstractC93744aC.A1M(c6i3, "player_type", mapA0w);
                        String str15 = c52r.A08.A01;
                        if (str15 != null) {
                            mapA0w.put("app_session_id", str15);
                        }
                        C52R.A02(c52r, mapA0w, 1900578, iHashCode);
                        quickPerformanceLogger.markerEnd(1900578, iHashCode, (short) 2);
                        C52R.A03(c52r, (short) 2);
                    }
                    C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A07);
                    c2r7A00.A0E("reason", str);
                    c2r7A00.A0E("player", str13);
                    c2r7A00.A0E(TraceFieldType.VideoId, str2);
                    c2r7A00.A0E("fbvp_session_id", str8);
                    c2r7A00.A0E("url", string);
                    String host = null;
                    c2r7A00.A0E("video_play_reason", A03(null, str3));
                    c2r7A00.A0E("product", Build.PRODUCT);
                    c2r7A00.A0E("device", Build.DEVICE);
                    c2r7A00.A0E("board", Build.BOARD);
                    c2r7A00.A0E("manufacturer", Build.MANUFACTURER);
                    c2r7A00.A0E("brand", Build.BRAND);
                    c2r7A00.A0E("model", Build.MODEL);
                    c2r7A00.A0E("player_version", str5);
                    c2r7A00.A0G("is_predictive_playback", z);
                    c2r7A00.A0G("playback_is_first_video", z2);
                    c2r7A00.A0E("streaming_format", str6);
                    c2r7A00.A0E("video_decoder_name", str9);
                    c2r7A00.A0E("audio_decoder_name", str10);
                    c2r7A00.A0E("video_codecs", str11);
                    c2r7A00.A0E("audio_codecs", str12);
                    c2r7A00.A0G("is_stalling", z3);
                    c2r7A00.A0G("is_broadcast_interrupted", z4);
                    A05(c2r7A00, i3);
                    A08(c2r7A00, j, j2);
                    if (optional.isPresent()) {
                        c2r7A00.A0E(TraceFieldType.ErrorDomain, A02(optional, optional2, str));
                    }
                    if (optional2.isPresent()) {
                        EnumC51000OiK enumC51000OiK = (EnumC51000OiK) optional2.get();
                        c2r7A00.A0C(TraceFieldType.ErrorCode, enumC51000OiK.errorCode);
                        c2r7A00.A0E("reliability_label", enumC51000OiK.reliabilityLabel.A00());
                        c2r7A00.A0E("error_type", AbstractC53222Q7v.A00(enumC51000OiK.reliabilityLabel.A01));
                        c2r7A00.A0E("error", enumC51000OiK.name());
                    }
                    c2r7A00.A0E(TraceFieldType.Error, str);
                    if (str4 != null && str4.length() != 0) {
                        c2r7A00.A0E("proxy_status", str4);
                    }
                    c2r7A00.A0G("network_connected", ((z3 || z4 || j2 <= j) && this.A0s) ? ((FbNetworkManager) C273418w.A0D(this.A0P)).A0T() : FbNetworkManager.A07(this.A0P.A00));
                    String strA002 = AnonymousClass000.A00(10);
                    if (exc != null) {
                        c2r7A00.A0E(strA002, Log.getStackTraceString(exc));
                    }
                    if (this.A0r) {
                        c2r7A00.A0E("attribution_id_v2_root", AbstractC50963Ohj.A01((C55592e6) C1C7.A02(null, fbUserSession, 65831)));
                    }
                    A0J(c2r7A00, this, str2);
                    A0K(c2r7A00, c6pd, c6pd2, i, i2);
                    AbstractC50963Ohj.A02(c2r7A00, videoPlayerParams, str2);
                    c2r7A00.A0E("player_origin", playerOrigin.A00);
                    c2r7A00.A0E("player_suborigin", playerOrigin.A01);
                    if (videoDataSource != null && (uri = videoDataSource.A07) != null) {
                        host = uri.getHost();
                    }
                    A0N(c2r7A00, host, zA1W);
                    return;
                }
            } catch (NullPointerException e) {
                AbstractC19000nL.A04("VideoLoggingUtils", "NullPointerException caught while checking if video was requested for playing", e);
            }
        }
        EnumC51121OkR enumC51121OkR = optional.isPresent() ? (EnumC51121OkR) optional.get() : EnumC51121OkR.A0Z;
        C24750yX.A0F(enumC51121OkR);
        EnumC51000OiK enumC51000OiK2 = optional2.isPresent() ? (EnumC51000OiK) optional2.get() : EnumC51000OiK.A1Z;
        C24750yX.A0F(enumC51000OiK2);
        A0q(playerOrigin, videoPlayerParams, enumC51000OiK2, enumC51121OkR, str2, str, str7, str8, str6, zA1W ? 1 : 0, j, j2);
    }

    public final void A0c(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, C6PD c6pd, C6PD c6pd2, C6PD c6pd3, Integer num, String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) throws NumberFormatException {
        C24750yX.A0G(c6i3, 2);
        C24750yX.A0G(playerOrigin, 9);
        C24750yX.A0G(num, 14);
        if (c6pd != null) {
            if (str.equals(AbstractC132046Ji.A01(C0RG.A01)) || str.equals(AbstractC132046Ji.A01(C0RG.A0C))) {
                boolean zEquals = str.equals(AbstractC132046Ji.A01(C0RG.A0C));
                C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A0I);
                c2r7A00.A0E("streaming_format", str);
                AbstractC93764aE.A0q(c2r7A00, "video_play_reason", A03(null, str3), i3, i4);
                c2r7A00.A0E("representation_event_source", "stream_switch");
                A07(c2r7A00, i5, i6, z, z2);
                if (zEquals) {
                    c2r7A00.A0G("playback_is_live_streaming", true);
                }
                if (c6pd2 != null) {
                    String str6 = c6pd2.mimeType;
                    if (str6 != null && C24750yX.A0W("video", 1, str6)) {
                        C273418w.A0G(((C53399QFq) C273418w.A0D(this.A0X)).A00);
                    }
                    c2r7A00.A0E("next_representation_id", c6pd2.f385id);
                    c2r7A00.A0G("protected_representation", c6pd2.fbIsProtectedContent);
                }
                A0K(c2r7A00, c6pd, c6pd3, i, i2);
                A0G(c2r7A00, this);
                if (this.A0x && str4 != null) {
                    c2r7A00.A0E("url", str4);
                }
                AbstractC50963Ohj.A02(c2r7A00, videoPlayerParams, str2);
                A09(c2r7A00, fbUserSession, c6i3, playerOrigin, this, videoPlayerParams.A0d, str2, str5, videoPlayerParams.A1i, true);
            }
        }
    }

    public final void A0d(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, C6PD c6pd, C6PD c6pd2, String str, String str2, String str3, String str4, String str5, List list, float f, int i, int i2, int i3, int i4, long j, boolean z, boolean z2, boolean z3) throws NumberFormatException {
        C18O.A1Q(c6i3, 3, playerOrigin);
        if (this.A0v) {
            String str6 = c6i3.value;
            C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A0o);
            c2r7A00.A0E("streaming_format", str3);
            c2r7A00.A0B("video_time_position", j / 1000.0d);
            c2r7A00.A0B("video_last_start_time_position", i / 1000.0d);
            c2r7A00.A0E("player", str6);
            A0L(c2r7A00, null, str4, str2);
            c2r7A00.A0C("current_volume", A00(this));
            c2r7A00.A0G("is_templated_manifest", z2);
            c2r7A00.A0G("is_fbms", z3);
            c2r7A00.A0B("current_playback_speed", f);
            c2r7A00.A0G("is_templated_manifest", z2);
            c2r7A00.A0G("is_fbms", z3);
            c2r7A00.A0G("playback_is_first_video", z);
            c2r7A00.A0E("client_latency_setting", str5);
            if (str3.equals(AbstractC132046Ji.A01(C0RG.A0C))) {
                c2r7A00.A0G("playback_is_live_streaming", true);
            }
            A06(c2r7A00, i4);
            A0K(c2r7A00, c6pd, c6pd2, i2, i3);
            AbstractC50963Ohj.A02(c2r7A00, videoPlayerParams, str);
            A0O(c2r7A00, list);
            A09(c2r7A00, fbUserSession, c6i3, playerOrigin, this, videoPlayerParams.A0d, str, null, videoPlayerParams.A1i, true);
        }
    }

    public final void A0e(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, AbstractC38141kx abstractC38141kx, String str, String str2, int i, int i2) throws NumberFormatException {
        AbstractC93764aE.A0j(1, abstractC38141kx, c6i3, str);
        C18O.A1P(str2, 6, playerOrigin);
        C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A06);
        c2r7A00.A0E("debug_reason", str);
        A05(c2r7A00, i);
        c2r7A00.A0C("current_volume", i2);
        AbstractC50963Ohj.A02(c2r7A00, videoPlayerParams, str2);
        A09(c2r7A00, fbUserSession, c6i3, playerOrigin, this, abstractC38141kx, str2, null, AnonymousClass001.A1P(videoPlayerParams.A1i ? 1 : 0, 1), false);
    }

    public final void A0f(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, AbstractC38141kx abstractC38141kx, String str, String str2, int i, int i2) throws NumberFormatException {
        AbstractC93764aE.A0j(1, abstractC38141kx, c6i3, str);
        C18O.A1P(str2, 6, playerOrigin);
        C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A05);
        c2r7A00.A0E("debug_reason", str);
        A05(c2r7A00, i);
        c2r7A00.A0C("current_volume", i2);
        AbstractC50963Ohj.A02(c2r7A00, videoPlayerParams, str2);
        A09(c2r7A00, fbUserSession, c6i3, playerOrigin, this, abstractC38141kx, str2, null, AnonymousClass001.A1P(videoPlayerParams.A1i ? 1 : 0, 1), false);
    }

    public final void A0g(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, AbstractC38141kx abstractC38141kx, String str, String str2, String str3, String str4, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0E(this.A0S).execute(new RunnableC43177KaL(fbUserSession, c6i3, playerOrigin, videoPlayerParams, this, abstractC38141kx, str, str2, str3, str4, i));
    }

    public final void A0h(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, AbstractC38141kx abstractC38141kx, String str, String str2, String str3, String str4, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0E(this.A0S).execute(new RunnableC43178KaM(fbUserSession, c6i3, playerOrigin, videoPlayerParams, this, abstractC38141kx, str, str2, str3, str4, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0i(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, AbstractC38141kx abstractC38141kx, String str, String str2, String str3, String str4, int i, int i2) throws NumberFormatException {
        boolean z;
        AbstractC93754aD.A1K(fbUserSession, c6i3);
        C24750yX.A0G(playerOrigin, 7);
        String strA03 = A03(null, str3);
        C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A0J);
        c2r7A00.A0E("streaming_format", str);
        c2r7A00.A0E("player_version", str4);
        AbstractC93764aE.A0q(c2r7A00, "video_play_reason", strA03, i, i2);
        AbstractC50963Ohj.A02(c2r7A00, videoPlayerParams, str2);
        A0G(c2r7A00, this);
        if (videoPlayerParams != null) {
            z = videoPlayerParams.A1i;
        }
        A09(c2r7A00, fbUserSession, c6i3, playerOrigin, this, abstractC38141kx, str2, null, z, false);
    }

    public final void A0j(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, AbstractC38141kx abstractC38141kx, String str, String str2, String str3, String str4, int i, boolean z) throws NumberFormatException {
        AbstractC93744aC.A1L(str3, 8, str4);
        C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A0R);
        A05(c2r7A00, i);
        c2r7A00.A0E("selected_quality", str2);
        c2r7A00.A0E("previous_selected_quality", str3);
        C2R7.A02(c2r7A00);
        c2r7A00.A0E("quality_selector_surface", str4);
        A09(c2r7A00, fbUserSession, c6i3, playerOrigin, this, abstractC38141kx, str, null, z, false);
    }

    public final void A0k(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, AbstractC38141kx abstractC38141kx, String str, String str2, boolean z) throws NumberFormatException {
        C24750yX.A0G(str2, 7);
        C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A0S);
        c2r7A00.A0E("quality_selector_surface", str2);
        A09(c2r7A00, fbUserSession, c6i3, playerOrigin, this, abstractC38141kx, str, null, z, false);
    }

    public final void A0l(C6I3 c6i3, EnumC52206Pfv enumC52206Pfv, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, String str, String str2, int i) {
        VideoDataSource videoDataSource;
        Uri uri;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A0T), "replica_switch");
        if (c62112rgA0A.isSampled()) {
            String str3 = enumC52206Pfv == EnumC52206Pfv.A0D ? "417" : enumC52206Pfv == EnumC52206Pfv.A0E ? "200" : XplatRemoteAsset.UNKNOWN;
            c62112rgA0A.A7f(TraceFieldType.VideoId, videoPlayerParams != null ? videoPlayerParams.A0u : "");
            c62112rgA0A.A7f("replica", str2);
            String string = null;
            if (videoPlayerParams != null && (videoDataSource = videoPlayerParams.A0a) != null && (uri = videoDataSource.A07) != null) {
                string = uri.toString();
            }
            c62112rgA0A.A7f("url", string);
            c62112rgA0A.A7f(TraceFieldType.ErrorCode, str3);
            A0P(c62112rgA0A, c6i3, playerOrigin, i);
            if (str != null) {
                c62112rgA0A.A6X("event_id", C18N.A0l(this.A14.getAndIncrement()));
                c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "REPLICA_SWITCH");
                A0Q(c62112rgA0A, AnonymousClass002.A06(), str);
            }
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "video");
            c62112rgA0A.Beo();
        }
    }

    public final void A0m(C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, AbstractC38141kx abstractC38141kx, String str, String str2, int i, int i2, boolean z, boolean z2, boolean z3) throws NumberFormatException {
        FbUserSession fbUserSessionA03 = C1BN.A03();
        ((C52R) C273418w.A0D(this.A0c)).A07(fbUserSessionA03, c6i3, playerOrigin, str2, i, i2, true);
        C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A03);
        c2r7A00.A0B("video_seek_source_time_position", i / 1000.0f);
        c2r7A00.A0B("video_time_position", i2 / 1000.0f);
        c2r7A00.A0E("debug_reason", str);
        c2r7A00.A0E("video_play_reason", EnumC105054wK.A2g.value);
        c2r7A00.A0G("playback_is_live_streaming", z2);
        c2r7A00.A0G("is_live_video_rewound", z3);
        AbstractC50963Ohj.A02(c2r7A00, videoPlayerParams, str2);
        A09(c2r7A00, fbUserSessionA03, c6i3, playerOrigin, this, abstractC38141kx, str2, null, z, false);
    }

    public final void A0n(C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, String str, String str2, int i) {
        VideoDataSource videoDataSource;
        Uri uri;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A0T), "replica_switch_failed");
        if (!c62112rgA0A.isSampled() || str2 == null) {
            return;
        }
        c62112rgA0A.A7f(TraceFieldType.VideoId, videoPlayerParams != null ? videoPlayerParams.A0u : "");
        c62112rgA0A.A7f("reason", str2);
        String string = null;
        if (videoPlayerParams != null && (videoDataSource = videoPlayerParams.A0a) != null && (uri = videoDataSource.A07) != null) {
            string = uri.toString();
        }
        c62112rgA0A.A7f("url", string);
        c62112rgA0A.A6X("event_creation_time", AnonymousClass002.A06());
        A0P(c62112rgA0A, c6i3, playerOrigin, i);
        if (str != null) {
            c62112rgA0A.A6X("event_id", C18N.A0l(this.A14.getAndIncrement()));
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "REPLICA_SWITCH_FAILED");
            A0Q(c62112rgA0A, AnonymousClass002.A06(), str);
        }
        c62112rgA0A.A7f("pigeon_reserved_keyword_module", "video");
        c62112rgA0A.Beo();
    }

    public final void A0o(C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, String str, String str2, String str3, String str4, int i) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A0T), "replica_switch_success");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.VideoId, videoPlayerParams != null ? videoPlayerParams.A0u : "");
            c62112rgA0A.A7f("original_url", str2);
            c62112rgA0A.A7f("replica", str3);
            c62112rgA0A.A7f("url", str4);
            A0P(c62112rgA0A, c6i3, playerOrigin, i);
            if (str != null) {
                c62112rgA0A.A6X("event_id", C18N.A0l(this.A14.getAndIncrement()));
                c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "REPLICA_SWITCH_SUCCESS");
                A0Q(c62112rgA0A, AnonymousClass002.A06(), str);
            }
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "video");
            c62112rgA0A.Beo();
        }
    }

    public final void A0p(C6I3 c6i3, PlayerOrigin playerOrigin, String str, String str2, String str3, long j, long j2, long j3, long j4) {
        C24750yX.A0G(c6i3, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A0W), "latency_jump");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("player_format", c6i3.value);
            c62112rgA0A.A7f("streaming_format", str);
            c62112rgA0A.A5g("video_time_position", Double.valueOf(j));
            c62112rgA0A.A5g("video_seek_source_time_position", Double.valueOf(j2));
            c62112rgA0A.A5g("playback_duration", Double.valueOf(j4));
            c62112rgA0A.A5g("total_loaded_time", Double.valueOf(j3));
            c62112rgA0A.A6X(TraceFieldType.VideoId, Long.valueOf(AbstractC50963Ohj.A00(str2)));
            c62112rgA0A.A7f("player_origin", playerOrigin != null ? playerOrigin.A00 : null);
            c62112rgA0A.A7f("debug_reason", str3);
            c62112rgA0A.Beo();
        }
    }

    public final void A0q(PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, EnumC51000OiK enumC51000OiK, EnumC51121OkR enumC51121OkR, String str, String str2, String str3, String str4, String str5, int i, long j, long j2) throws NumberFormatException {
        String typeName;
        C24750yX.A0G(enumC51121OkR, 1);
        C24750yX.A0G(enumC51000OiK, 2);
        C52R c52r = (C52R) C273418w.A0D(this.A0c);
        String strName = enumC51121OkR.name();
        String strName2 = enumC51000OiK.name();
        C24750yX.A0G(strName, 1);
        C24750yX.A0G(strName2, 2);
        C1BN.A0G(AbstractC272018e.A05(65552));
        if ((C52R.A06(c52r) || AbstractC131976Ja.A00()) && str != null) {
            int iHashCode = str.hashCode();
            QuickPerformanceLogger quickPerformanceLogger = c52r.A0F;
            quickPerformanceLogger.markerStart(1900578, iHashCode);
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("state", AbstractC53221Q7u.A00(C0RG.A05));
            mapA0w.put("time_ms", Long.toString(System.currentTimeMillis()));
            mapA0w.put(TraceFieldType.VideoId, str);
            mapA0w.put("player_id", ConstantsKt.CAMERA_ID_FRONT);
            mapA0w.put(TraceFieldType.ErrorDomain, strName);
            mapA0w.put(TraceFieldType.ErrorCode, strName2);
            mapA0w.put("error_details", str2);
            String str6 = c52r.A08.A01;
            if (str6 != null) {
                mapA0w.put("app_session_id", str6);
            }
            if (str3 != null) {
                mapA0w.put("player_id", str3);
            }
            if (str4 != null) {
                mapA0w.put("vp_session_id", str4);
            }
            C52R.A02(c52r, mapA0w, 1900578, iHashCode);
            quickPerformanceLogger.markerEnd(1900578, iHashCode, (short) 2);
            C52R.A03(c52r, (short) 2);
        }
        C143506nH c143506nH = (C143506nH) C273418w.A0D(this.A0b);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c143506nH.A04), "player_warning");
        if (c62112rgA0A.isSampled()) {
            long j3 = 0;
            if (str != null && !str.equals(StrictModeDI.empty)) {
                try {
                    j3 = Long.parseLong(str);
                } catch (NumberFormatException unused) {
                }
            }
            c62112rgA0A.A6X(TraceFieldType.VideoId, Long.valueOf(j3));
            c62112rgA0A.A7f(TraceFieldType.ErrorDomain, strName);
            c62112rgA0A.A6X(TraceFieldType.ErrorCode, C18N.A0l(enumC51000OiK.errorCode));
            c62112rgA0A.A7f("error", strName2);
            c62112rgA0A.A7f("reliability_label", enumC51000OiK.reliabilityLabel.A00());
            c62112rgA0A.A7f("error_type", AbstractC53222Q7v.A00(enumC51000OiK.reliabilityLabel.A01));
            C0M4 c0m4 = c143506nH.A02.A00;
            NetworkInfo networkInfoA0A = ((FbNetworkManager) c0m4.get()).A0A();
            if (networkInfoA0A == null) {
                typeName = "not_available";
            } else {
                typeName = networkInfoA0A.getTypeName();
                C24750yX.A0C(typeName);
            }
            c62112rgA0A.A7f("connection", typeName);
            c62112rgA0A.A5N("network_connected", Boolean.valueOf(FbNetworkManager.A07(c0m4)));
            c62112rgA0A.A7f("device_type", (C273418w.A0K(c143506nH.A01) ? EnumC51011OiV.A03 : EnumC51011OiV.A02).value);
            c62112rgA0A.A5g("video_time_position", Double.valueOf(i));
            c62112rgA0A.A5g("video_buffer_end_position", Double.valueOf(j / 1000.0d));
            c62112rgA0A.A5g("playback_duration", Double.valueOf(j2 / 1000.0d));
            c62112rgA0A.A6X("buffer_end_to_live_head_delta_ms", Long.valueOf((long) Math.max(0.0d, j2 - j)));
            if (playerOrigin != null) {
                c62112rgA0A.A7f("player_origin", playerOrigin.A00);
                c62112rgA0A.A7f("player_suborigin", playerOrigin.A01);
            }
            if (str5 != null) {
                c62112rgA0A.A7f("streaming_format", str5);
            }
            if (videoPlayerParams != null) {
                c62112rgA0A.A5N("playback_is_live_streaming", Boolean.valueOf(videoPlayerParams.A1a));
            }
            AbstractC93764aE.A0h();
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            if (mobileConfigUnsafeContext.Ac4(36314279200563442L)) {
                c62112rgA0A.A6X("elapsed_realtime_ms", Long.valueOf(SystemClock.elapsedRealtime()));
            }
            c62112rgA0A.A7f(mobileConfigUnsafeContext.Ac4(36311629229329960L) ? "debug_reason" : TraceFieldType.Error, str2);
            c62112rgA0A.Beo();
        }
    }

    public final void A0r(EnumC51000OiK enumC51000OiK, EnumC51121OkR enumC51121OkR, String str, String str2) {
        C24750yX.A0G(str2, 3);
        A0q(null, null, enumC51000OiK, enumC51121OkR, str, str2, null, null, null, 0, 0L, -1L);
    }

    public final void A0s(String str) {
        Integer num;
        C24750yX.A0G(str, 0);
        try {
            if (str.equals("NONE")) {
                num = C0RG.A00;
            } else if (str.equals("ONLY_CORE_ANALYTICS_EVENTS")) {
                num = C0RG.A01;
            } else {
                if (!str.equals("ALL")) {
                    throw new IllegalArgumentException(str);
                }
                num = C0RG.A0C;
            }
            this.A01 = num;
        } catch (IllegalArgumentException e) {
            AbstractC19000nL.A04("VideoLoggingUtils", AbstractC10760Rg.A0k("Invalid verbose logging parameter: '", str, "', defaulting to NONE"), e);
            this.A01 = C0RG.A00;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0t(PlayerOrigin playerOrigin, String str, String str2, String str3, int i, boolean z) {
        boolean zAcD;
        boolean z2;
        boolean zAcD2;
        String strA0b;
        boolean zAcD3;
        boolean zAcD4;
        String str4;
        String strBGU;
        boolean zAcD5;
        C24750yX.A0G(playerOrigin, 2);
        C115585c8 c115585c8 = this.A0g;
        if (c115585c8.A3i) {
            zAcD = c115585c8.A3h;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c115585c8.A4q).AcD(C1DO.A09, 36322632912096467L);
            c115585c8.A3h = zAcD;
            c115585c8.A3i = true;
        }
        if (zAcD && str3 != null) {
            return true;
        }
        if (str != null && str.length() != 0) {
            C17340kF c17340kF = this.A12;
            synchronized (c17340kF) {
                z2 = c17340kF.A03(str) == null;
                if (z) {
                    c17340kF.A05(str, str);
                }
            }
            if (c115585c8.A1Z) {
                zAcD2 = c115585c8.A1W;
            } else {
                zAcD2 = ((MobileConfigUnsafeContext) c115585c8.A4q).AcD(C1DO.A09, 36322632911572176L);
                c115585c8.A1W = zAcD2;
                c115585c8.A1Z = true;
            }
            if (zAcD2) {
                if (str2.length() == 0) {
                    strA0b = str;
                } else {
                    strA0b = AbstractC10760Rg.A0b(str, str2, ':');
                    String str5 = playerOrigin.A00;
                    if (str5 != null && str5.length() != 0) {
                        strA0b = AbstractC10760Rg.A0b(strA0b, str5, ':');
                    }
                    String str6 = playerOrigin.A01;
                    if (str6 != null && str6.length() != 0) {
                        strA0b = AbstractC10760Rg.A0b(strA0b, str6, ':');
                    }
                }
                C17340kF c17340kF2 = this.A13;
                synchronized (c17340kF2) {
                    z = c17340kF2.A03(strA0b) == null;
                    if (z) {
                        c17340kF2.A05(strA0b, str);
                    }
                }
                if (c115585c8.A1Z) {
                    zAcD3 = ((MobileConfigUnsafeContext) c115585c8.A4q).AcD(C1DO.A09, 36322632911572176L);
                    c115585c8.A1W = zAcD3;
                    c115585c8.A1Z = true;
                } else {
                    zAcD3 = c115585c8.A1W;
                }
                if (!zAcD3) {
                    if (c115585c8.A1Y) {
                        zAcD4 = c115585c8.A1X;
                    } else {
                        zAcD4 = ((MobileConfigUnsafeContext) c115585c8.A4q).AcD(C1DO.A09, 36322632911703249L);
                        c115585c8.A1X = zAcD4;
                        c115585c8.A1Y = true;
                    }
                    if (!zAcD4 || (str4 = playerOrigin.A01) == null) {
                        return z2;
                    }
                    if (c115585c8.A26) {
                        strBGU = c115585c8.A0C;
                    } else {
                        strBGU = ((MobileConfigUnsafeContext) c115585c8.A4q).BGU(C1DO.A09, 36885582865172092L);
                        c115585c8.A0C = strBGU;
                        c115585c8.A26 = true;
                    }
                    return (AbstractC18130li.A0V(strBGU, String.valueOf(str4), false) && ((C50962Ohi) C273418w.A0D(this.A0Y)).A02(str) == 0) ? z : z2;
                }
            } else {
                if (c115585c8.A1Y) {
                    zAcD5 = c115585c8.A1X;
                } else {
                    zAcD5 = ((MobileConfigUnsafeContext) c115585c8.A4q).AcD(C1DO.A09, 36322632911703249L);
                    c115585c8.A1X = zAcD5;
                    c115585c8.A1Y = true;
                }
                if (!zAcD5) {
                    z = false;
                }
                if (c115585c8.A1Z) {
                }
                if (!zAcD3) {
                }
            }
        } else if (i != 0) {
            return false;
        }
        return z;
    }
}
