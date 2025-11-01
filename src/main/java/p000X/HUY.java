package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.dextricks.DexErrorRecoveryInfo;
import com.facebook.common.dextricks.verifier.Verifier;
import com.facebook.common.jit.JitUtilsNative;
import com.facebook.common.jit.common.JitDisabledChecker;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class HUY extends L7C {
    public static final String __redex_internal_original_name = "FrameRateLogger$ScrollPerfRunnable";
    public final FbUserSession A00;
    public final /* synthetic */ C36477HUt A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HUY(FbUserSession fbUserSession, C36477HUt c36477HUt) {
        super(HUY.class, "ScrollPerfRunnable");
        this.A01 = c36477HUt;
        this.A00 = fbUserSession;
    }

    private JSONObject A00(JKX jkx, Map map) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        double d = jkx.A00;
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            Object obj = map.get(itA0v.next());
            Preconditions.checkNotNull(obj);
            double d2 = ((JKX) obj).A00;
            if (d2 > 0.0d) {
                jSONObjectA15.put("gc", d2);
                d -= d2;
            }
        }
        if (d > 0.0d) {
            jSONObjectA15.put(XplatRemoteAsset.UNKNOWN, d);
        }
        return jSONObjectA15;
    }

    private JSONObject A01(Map map) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            Object obj = map.get(itA0v.next());
            Preconditions.checkNotNull(obj);
            double d = ((JKX) obj).A00;
            if (d > 0.0d) {
                jSONObjectA15.put("gc", d);
            }
        }
        return jSONObjectA15;
    }

    public static void A02(HUX hux, String str) {
        hux.A04(AbstractC10760Rg.A0Z(str, "sum"), 0L);
        hux.A04(AbstractC10760Rg.A0Z(str, "sum_squared"), 0L);
        hux.A04(AbstractC10760Rg.A0Z(str, "max"), 0L);
        hux.A04(AbstractC10760Rg.A0Z(str, "count"), 0L);
    }

    public static void A03(HUX hux, String str) {
        long jA00 = AbstractC12590aM.A00(str, Long.MIN_VALUE);
        hux.A05(str, jA00 != Long.MIN_VALUE ? Long.toString(jA00) : "");
    }

    public static void A04(StringBuilder sb, String str) {
        if (sb.length() != 0) {
            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        }
        sb.append(str);
    }

    public static void A05(Map map) {
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            ((JKX) itA0u.next()).A00 = 0;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List listSingletonList;
        boolean z;
        boolean z2;
        C6HV c6hv;
        C36477HUt c36477HUt = this.A01;
        HUX hux = c36477HUt.A09;
        hux.A00();
        hux.A04("time_since_startup", ((C113605Un) c36477HUt.A0K.get()).A00());
        C40893JWw c40893JWw = c36477HUt.A0B;
        hux.A02("1_frame_drop", c40893JWw.A01.A00);
        hux.A02("2_frame_drop", c40893JWw.A05.A00);
        hux.A02("4_frame_drop", C36477HUt.A00(c40893JWw.A00.A00));
        hux.A03("total_time_spent", c40893JWw.A04.A00);
        Preconditions.checkNotNull(hux.A04);
        Preconditions.checkState(hux.A06);
        hux.A04.markerEditingCompleted();
        hux.A04 = null;
        hux.A06 = false;
        long j = c36477HUt.A02;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = hux.A03;
        int i = hux.A00;
        int i2 = hux.A01;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        lightweightQuickPerformanceLogger.markerEnd(i, i2, (short) 2, j, timeUnit);
        HUX hux2 = c36477HUt.A08;
        hux2.A00();
        hux2.A03("total_time_spent", c36477HUt.A0B.A04.A00);
        hux2.A03("total_time_spent_uncapped", c36477HUt.A0C.A04.A00);
        hux2.A04("time_since_startup", ((C113605Un) c36477HUt.A0K.get()).A00());
        hux2.A04("time_since_resume", ((C1GO) c36477HUt.A0G.get()).A0B());
        hux2.A02("total_frames", r10.A03.A00);
        hux2.A02("total_frames_uncapped", r9.A03.A00);
        hux2.A03("scroll_action", 0);
        C40893JWw c40893JWw2 = c36477HUt.A0B;
        hux2.A02("total_skipped_frames", c40893JWw2.A02.A00);
        hux2.A02("1_frame_drop", c40893JWw2.A01.A00);
        hux2.A02("4_frame_drop", C36477HUt.A00(c40893JWw2.A00.A00));
        C40893JWw c40893JWw3 = c36477HUt.A0C;
        hux2.A02("total_skipped_frames_uncapped", c40893JWw3.A02.A00);
        hux2.A02("1_frame_drop_uncapped", c40893JWw3.A01.A00);
        hux2.A02("4_frame_drop_uncapped", C36477HUt.A00(c40893JWw3.A00.A00));
        A02(hux2, "large_frame_drop_input_time_");
        A02(hux2, "large_frame_drop_animation_time_");
        A02(hux2, "large_frame_drop_traversal_time_");
        A02(hux2, "large_frame_drop_commit_to_input_time_");
        C36474HUq c36474HUq = c36477HUt.A0E;
        C36474HUq.A00(c36474HUq);
        hux2.A03(AbstractC93724aA.A00(331), (int) Math.floor(c36474HUq.A00));
        C36474HUq.A00(c36474HUq);
        hux2.A03("sanitized_display_refresh_rate", (int) Math.floor(c36474HUq.A01));
        C36474HUq.A00(c36474HUq);
        hux2.A03("approximate_vsync_rate", (int) Math.floor(c36474HUq.A02));
        try {
            Map map = c36477HUt.A0P;
            C40893JWw c40893JWw4 = c36477HUt.A0B;
            JSONObject jSONObjectA00 = A00(c40893JWw4.A02, map);
            JSONObject jSONObjectA002 = A00(c40893JWw4.A00, c36477HUt.A0O);
            hux2.A05("frame_drop_by_autoblame", jSONObjectA00.toString());
            hux2.A05("large_frame_drop_by_autoblame", jSONObjectA002.toString());
            hux2.A05("frame_drop_by_autoblame_overlapped", A01(c36477HUt.A0Q).toString());
            hux2.A05("large_frame_drop_by_autoblame_overlapped", A01(c36477HUt.A0N).toString());
            hux2.A05("total_frames_with_marker", A01(c36477HUt.A0R).toString());
        } catch (JSONException unused) {
        }
        A03(hux2, "ro.hwui.texture_cache_size");
        c36477HUt.A08.A05("ro.hwui.texture_cache_flushrate", AbstractC12590aM.A02("ro.hwui.texture_cache_flushrate"));
        A03(hux2, "ro.hwui.layer_cache_size");
        A03(hux2, "ro.hwui.r_buffer_cache_size");
        A03(hux2, "ro.hwui.gradient_cache_size");
        A03(hux2, "ro.hwui.path_cache_size");
        A03(hux2, "ro.hwui.vertex_cache_size");
        A03(hux2, "ro.hwui.patch_cache_size");
        A03(hux2, "ro.hwui.drop_shadow_cache_size");
        A03(hux2, "ro.hwui.fbo_cache_size");
        c36477HUt.A0J.get();
        String strNativeGetErrorMessage = (AbstractC17250jz.A01 && JitUtilsNative.PLATFORM_SUPPORTED) ? JitUtilsNative.nativeGetErrorMessage() : null;
        String strA0k = AbstractC17250jz.A00;
        if (strNativeGetErrorMessage != null) {
            strA0k = strA0k != null ? AbstractC10760Rg.A0k(strA0k, " / ", strNativeGetErrorMessage) : strNativeGetErrorMessage;
        }
        C24750yX.A0F(strA0k);
        if (strA0k != null && strA0k.length() > 0) {
            hux2.A05("JIT_ERRMSG", strA0k);
        }
        JM6 jm6 = c36477HUt.A0L;
        if (jm6 != null) {
            JM3 jm3 = jm6.A00.A0C;
            listSingletonList = Collections.singletonList((jm3 == null || (c6hv = jm3.A00.A0U) == null) ? "" : c6hv.name());
        } else {
            listSingletonList = null;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C36474HUq c36474HUq2 = c36477HUt.A0E;
        C36474HUq.A00(c36474HUq2);
        if (c36474HUq2.A00 != c36474HUq2.A01) {
            A04(sbA0k, "fps_guessed");
        }
        if (DexErrorRecoveryInfo.sDeoptTaint) {
            A04(sbA0k, "dex_unopt");
        }
        if ((DexErrorRecoveryInfo.getMainDexStoreLoadInformation().loadResult & 131072) != 0) {
            A04(sbA0k, "periodic_pgo_profile_set");
        }
        synchronized (Verifier.class) {
            z = Verifier.sTriedDisableRuntimeVerification;
        }
        if (z) {
            synchronized (Verifier.class) {
                z2 = Verifier.sDisabledRuntimeVerification;
            }
            A04(sbA0k, z2 ? C18M.A00(1232) : C18M.A00(1277));
        }
        c36477HUt.A0J.get();
        boolean zNativeIsJitEnabled = (AbstractC17250jz.A02 && JitUtilsNative.PLATFORM_SUPPORTED) ? JitUtilsNative.nativeIsJitEnabled() : !JitDisabledChecker.sIsJitDisabled;
        A04(sbA0k, zNativeIsJitEnabled ? "jit_enabled" : "jit_disabled");
        JTE jte = c36477HUt.A07;
        A04(sbA0k, jte.A02 ? "dalvik.vm.usejit.enabled" : "dalvik.vm.usejit.disabled");
        A04(sbA0k, jte.A03 ? "dalvik.vm.usejitprofiles.enabled" : "dalvik.vm.usejitprofiles.disabled");
        A04(sbA0k, AbstractC10760Rg.A0Z("pm.dexopt.bg-dexopt.", jte.A00));
        A04(sbA0k, AbstractC10760Rg.A1D("VmSafeFlagMode.", jte.A01));
        if (listSingletonList != null) {
            Iterator it = listSingletonList.iterator();
            while (it.hasNext()) {
                A04(sbA0k, AnonymousClass001.A0h(it));
            }
        }
        hux2.A05("trace_tags", sbA0k.toString());
        Preconditions.checkNotNull(hux2.A04);
        Preconditions.checkState(hux2.A06);
        hux2.A04.markerEditingCompleted();
        hux2.A04 = null;
        hux2.A06 = false;
        hux2.A03.markerEnd(hux2.A00, hux2.A01, (short) 2, c36477HUt.A02, timeUnit);
        A05(c36477HUt.A0P);
        A05(c36477HUt.A0O);
        A05(c36477HUt.A0Q);
        A05(c36477HUt.A0N);
        A05(c36477HUt.A0R);
        c36477HUt.A0C.A00();
        c36477HUt.A0B.A00();
    }
}
