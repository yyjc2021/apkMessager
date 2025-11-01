package p000X;

import android.content.Context;
import android.hardware.SensorManager;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.8Fq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC175188Fq {
    public static final Object A00 = new Object();
    public static volatile Map A01;

    /* JADX WARN: Removed duplicated region for block: B:57:0x00f0 A[Catch: all -> 0x015b, TryCatch #0 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0024, B:11:0x0029, B:13:0x002f, B:14:0x0034, B:16:0x003a, B:17:0x003f, B:19:0x0045, B:20:0x004a, B:22:0x0050, B:23:0x0055, B:25:0x005b, B:26:0x0060, B:28:0x0066, B:29:0x006b, B:31:0x0071, B:32:0x0076, B:34:0x007c, B:35:0x0081, B:37:0x0087, B:38:0x008c, B:40:0x0092, B:41:0x0097, B:43:0x009d, B:44:0x00a2, B:46:0x00a8, B:47:0x00ad, B:49:0x00b3, B:50:0x00b8, B:52:0x00d2, B:55:0x00e1, B:57:0x00f0, B:58:0x00f6, B:61:0x0156, B:54:0x00de, B:59:0x0154), top: B:67:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0156 A[Catch: all -> 0x015b, TryCatch #0 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0024, B:11:0x0029, B:13:0x002f, B:14:0x0034, B:16:0x003a, B:17:0x003f, B:19:0x0045, B:20:0x004a, B:22:0x0050, B:23:0x0055, B:25:0x005b, B:26:0x0060, B:28:0x0066, B:29:0x006b, B:31:0x0071, B:32:0x0076, B:34:0x007c, B:35:0x0081, B:37:0x0087, B:38:0x008c, B:40:0x0092, B:41:0x0097, B:43:0x009d, B:44:0x00a2, B:46:0x00a8, B:47:0x00ad, B:49:0x00b3, B:50:0x00b8, B:52:0x00d2, B:55:0x00e1, B:57:0x00f0, B:58:0x00f6, B:61:0x0156, B:54:0x00de, B:59:0x0154), top: B:67:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map A00(Context context, InterfaceC22254Aia interfaceC22254Aia) {
        if (A01 == null) {
            synchronized (A00) {
                if (A01 == null) {
                    Map mapA00 = AbstractC175198Fr.A00();
                    HashMap map = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("faceTracker");
                    if (interfaceC22254Aia.Bb6()) {
                        arrayList.add("segmentation");
                    }
                    if (interfaceC22254Aia.BXy()) {
                        arrayList.add("hairSegmentation");
                    }
                    if (interfaceC22254Aia.BY2()) {
                        arrayList.add("handTracker");
                    }
                    if (interfaceC22254Aia.Bci()) {
                        arrayList.add("worldTracker");
                    }
                    if (interfaceC22254Aia.BaQ(context)) {
                        arrayList.add("realScaleEstimation");
                    }
                    if (interfaceC22254Aia.Baw(context)) {
                        arrayList.add("sceneDepth");
                    }
                    if (interfaceC22254Aia.BXx()) {
                        arrayList.add("geoanchor");
                    }
                    if (interfaceC22254Aia.BZP()) {
                        arrayList.add("multiplane");
                    }
                    if (interfaceC22254Aia.BVi()) {
                        arrayList.add("bodyTracking");
                    }
                    if (A02(context)) {
                        arrayList.add("deviceMotion");
                    }
                    if (interfaceC22254Aia.BXz()) {
                        arrayList.add("halfFloatRenderPass");
                    }
                    if (interfaceC22254Aia.BWS()) {
                        arrayList.add("depthShaderRead");
                    }
                    if (interfaceC22254Aia.BZR()) {
                        arrayList.add("multipleRenderTargets");
                    }
                    if (interfaceC22254Aia.BcZ()) {
                        arrayList.add("vertexTextureFetch");
                    }
                    arrayList.add("renderSettingsHigh");
                    map.put("manifest_capabilities", arrayList);
                    Boolean bool = Boolean.TRUE;
                    String str = "etc2_compression";
                    if (!bool.equals(mapA00.get("etc2_compression"))) {
                        str = "pvr_compression";
                        if (bool.equals(mapA00.get("pvr_compression"))) {
                        }
                        String[] strArr = C92G.A00;
                        Pair pair = new Pair(Double.valueOf(Double.parseDouble(strArr[0])), Double.valueOf(Double.parseDouble(!interfaceC22254Aia.BWr() ? String.valueOf(204) : strArr[53])));
                        Pair pair2 = new Pair(Double.valueOf(182.0d), Double.valueOf(202.0d));
                        HashMap map2 = new HashMap();
                        map2.put("beta_min_version", pair2.first);
                        map2.put("beta_max_version", pair2.second);
                        map.put("supported_beta_sdk_versions", map2);
                        HashMap map3 = new HashMap();
                        map3.put("min_version", pair.first);
                        map3.put("max_version", pair.second);
                        map.put("supported_sdk_versions", map3);
                        A01 = Collections.unmodifiableMap(map);
                    }
                    map.put("texture_compression", str);
                    String[] strArr2 = C92G.A00;
                    Pair pair3 = new Pair(Double.valueOf(Double.parseDouble(strArr2[0])), Double.valueOf(Double.parseDouble(!interfaceC22254Aia.BWr() ? String.valueOf(204) : strArr2[53])));
                    Pair pair22 = new Pair(Double.valueOf(182.0d), Double.valueOf(202.0d));
                    HashMap map22 = new HashMap();
                    map22.put("beta_min_version", pair22.first);
                    map22.put("beta_max_version", pair22.second);
                    map.put("supported_beta_sdk_versions", map22);
                    HashMap map32 = new HashMap();
                    map32.put("min_version", pair3.first);
                    map32.put("max_version", pair3.second);
                    map.put("supported_sdk_versions", map32);
                    A01 = Collections.unmodifiableMap(map);
                }
            }
        }
        return A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0020 A[PHI: r3
      0x0020: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:3:0x0012, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map A01(Context context, InterfaceC22254Aia interfaceC22254Aia, Map map) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Boolean bool = Boolean.TRUE;
        String str = "etc2_compression";
        if (!bool.equals(map.get("etc2_compression"))) {
            str = "pvr_compression";
            if (bool.equals(map.get("pvr_compression"))) {
                mapA0w.put("compression", str);
            }
        }
        mapA0w.put("gyroscope", A02(context) ? "gyroscope_enabled" : "gyroscope_disabled");
        mapA0w.put("supported_sdk_versions", TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, Arrays.asList(C92G.A00)));
        mapA0w.put("supported_beta_sdk_versions", TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, Arrays.asList(String.valueOf(182), String.valueOf(202))));
        mapA0w.put("world_tracker", interfaceC22254Aia.Bci() ? "world_tracker_enabled" : "world_tracker_disabled");
        mapA0w.put("real_scale_estimation", interfaceC22254Aia.BaQ(context) ? "real_scale_estimation_enabled" : "real_scale_estimation_disabled");
        mapA0w.put("scene_depth", interfaceC22254Aia.Baw(context) ? "scene_depth_enabled" : "scene_depth_disabled");
        mapA0w.put("geoanchor", interfaceC22254Aia.BXx() ? "geoanchor_enabled" : "geoanchor_disabled");
        mapA0w.put("multiplane", interfaceC22254Aia.BZP() ? "multiplane_enabled" : "multiplane_disabled");
        mapA0w.put("world_tracking", "world_tracking_disabled");
        mapA0w.put("segmentation", interfaceC22254Aia.Bb6() ? "segmentation_enabled" : "segmentation_disabled");
        mapA0w.put("hair_segmentation", interfaceC22254Aia.BXy() ? "hair_segmentation_enabled" : "hair_segmentation_disabled");
        mapA0w.put("render_settings_high", "render_settings_high_enabled");
        mapA0w.put("hand_tracking", interfaceC22254Aia.BY2() ? "hand_tracking_enabled" : "hand_tracking_disabled");
        mapA0w.put("xray", "xray_disabled");
        mapA0w.put("body_tracking", interfaceC22254Aia.BVi() ? "body_tracking_enabled" : "body_tracking_disabled");
        mapA0w.put("half_float_render_pass", interfaceC22254Aia.BXz() ? "half_float_render_pass_enabled" : "half_float_render_pass_disabled");
        mapA0w.put("depth_shader_read", interfaceC22254Aia.BWS() ? "depth_shader_read_enabled" : "depth_shader_read_disabled");
        mapA0w.put("multiple_render_targets", interfaceC22254Aia.BZR() ? "multiple_render_targets_enabled" : "multiple_render_targets_disabled");
        mapA0w.put("vertex_texture_fetch", interfaceC22254Aia.BcZ() ? "vertex_texture_fetch_enabled" : "vertex_texture_fetch_disabled");
        mapA0w.put("face_tracker_version", AbstractC93734aB.A10());
        return Collections.unmodifiableMap(mapA0w);
    }

    public static boolean A02(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        if (sensorManager != null) {
            return (sensorManager.getSensorList(11).isEmpty() && sensorManager.getSensorList(15).isEmpty() && sensorManager.getSensorList(20).isEmpty()) ? false : true;
        }
        return false;
    }
}
