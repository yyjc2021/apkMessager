package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.8Cj, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Cj implements InterfaceC22251AiW {
    public final QuickPerformanceLogger A00;
    public final UserFlowLoggerImpl A01;

    public C8Cj() {
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = qPLInstance;
        this.A01 = new UserFlowLoggerImpl(qPLInstance, true, false);
    }

    public static String A00(int i) {
        switch (i) {
            case 0:
                return "marker_start_zero";
            case 1:
                return "effect_fetched";
            case 2:
                return "effect_setting_started";
            case 3:
                return "effect_setting_finished";
            case 4:
                return "effect_first_frame_started";
            case 5:
                return "effect_first_frame_finished";
            case 6:
                return "effect_first_frame_async";
            case 7:
                return "effect_deselecting_started";
            case 8:
                return "new_effect_selected";
            case 9:
                return "new_effect_selection_requested";
            case 10:
                return "low_on_memory";
            case 11:
                return "camera_connect_started";
            case 12:
                return "camera_connect_finished";
            case 13:
                return "camera_swipe_to_open_finished";
            case 14:
                return "recording_start_finished";
            case 15:
                return "recording_rendered_first_frame_to_surface";
            case 16:
                return "recording_camera_switch";
            default:
                return "recording_stop_requested";
        }
    }

    @Override // p000X.InterfaceC22251AiW
    public void annotate(long j, String str, String str2) {
        C24750yX.A0G(str2, 2);
        if (str.length() == 0 || str2.length() == 0) {
            return;
        }
        this.A01.flowAnnotate(j, str, str2);
    }

    @Override // p000X.InterfaceC22251AiW
    public void endCancel(long j, String str) {
        this.A01.flowEndCancel(j, str);
    }

    @Override // p000X.InterfaceC22251AiW
    public void endFail(long j, String str, int i, String str2, String str3) {
        C24750yX.A0G(str2, 3);
        UserFlowLoggerImpl userFlowLoggerImpl = this.A01;
        userFlowLoggerImpl.flowAnnotate(j, "domain", "renderer");
        userFlowLoggerImpl.flowAnnotate(j, "code", i);
        userFlowLoggerImpl.flowAnnotate(j, "message", str2);
        userFlowLoggerImpl.flowAnnotate(j, "error_json", new JSONObject(AbstractC165637oT.A0z("message", str2, C18N.A17("domain", "renderer"), C18O.A0y("code", i))).toString());
        userFlowLoggerImpl.flowEndFail(j, "", null, str3);
    }

    @Override // p000X.InterfaceC22251AiW
    public void endSuccess(long j) {
        this.A01.flowEndSuccess(j);
    }

    @Override // p000X.InterfaceC22251AiW
    public long getInstanceIdWithString(int i, String str) {
        return this.A01.generateFlowId(i, str != null ? str.hashCode() : 0);
    }

    @Override // p000X.InterfaceC22251AiW
    public void markPoint(long j, int i, String str) {
        C24750yX.A0G(str, 2);
        UserFlowLoggerImpl userFlowLoggerImpl = this.A01;
        String strA00 = A00(i);
        userFlowLoggerImpl.flowMarkPoint(j, strA00, str);
        userFlowLoggerImpl.flowAnnotate(j, AbstractC10760Rg.A0Z("cp_", strA00), this.A00.currentMonotonicTimestamp(), str);
    }

    @Override // p000X.InterfaceC22251AiW
    public long start(int i, InterfaceC21884Ac3 interfaceC21884Ac3, long j) {
        long jGenerateNewFlowId = this.A01.generateNewFlowId(i);
        startWithFlowInstanceId(jGenerateNewFlowId, interfaceC21884Ac3, j);
        return jGenerateNewFlowId;
    }

    @Override // p000X.InterfaceC22251AiW
    public void startWithFlowInstanceId(long j, InterfaceC21884Ac3 interfaceC21884Ac3, long j2) {
        UserFlowLoggerImpl userFlowLoggerImpl = this.A01;
        UserFlowConfig userFlowConfig = new UserFlowConfig("arfx", false);
        userFlowConfig.mTtlMs = j2 * 1000;
        userFlowLoggerImpl.flowStart(j, userFlowConfig);
        AFP afp = (AFP) interfaceC21884Ac3;
        C03R c03rA17 = C18N.A17("onecamera_active_session_id", afp.A08);
        String str = afp.A0A;
        if (str == null) {
            str = "";
        }
        LinkedHashMap linkedHashMapA07 = C05A.A07(c03rA17, C18N.A17("product_session_id", str), C18N.A17("product_name", afp.A09));
        String str2 = afp.A05;
        if (str2 != null && str2.length() != 0) {
            linkedHashMapA07.put("entry_point", str2);
        }
        List list = afp.A0D;
        if (list != null && !list.isEmpty()) {
            linkedHashMapA07.put("effect_session_ids", C18O.A0j("|", list, null));
        }
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA07);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            userFlowLoggerImpl.flowAnnotateWithCrucialData(j, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        int i = afp.A00;
        if (i != -1) {
            linkedHashMapA10.put("camera_facing", i != 0 ? "Back" : "Front");
        }
        List list2 = afp.A0B;
        if (list2 != null && !list2.isEmpty()) {
            linkedHashMapA10.put("effect_ids", AbstractC12100Xa.A0b("|", "", "", list2, null, -1));
        }
        List list3 = afp.A0C;
        if (list3 != null && !list3.isEmpty()) {
            linkedHashMapA10.put("effect_instance_ids", AbstractC12100Xa.A0b("|", "", "", list3, null, -1));
        }
        long j3 = afp.A03;
        if (j3 > 0) {
            linkedHashMapA10.put("available_memory_mb", String.valueOf(j3));
        }
        long j4 = afp.A04;
        if (j4 > 0) {
            linkedHashMapA10.put("total_memory_mb", String.valueOf(j4));
        }
        int i2 = afp.A02;
        if (i2 != -1) {
            linkedHashMapA10.put("photo_capture_type", i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? "NativeLowLightPhoto" : "NativeFullSizeFile" : "NativeViewSizePhoto" : "PreviewBitmap" : "PreviewPhoto");
        }
        String str3 = afp.A06;
        if (str3.length() != 0) {
            linkedHashMapA10.put("is_camera_cold_start", str3);
        }
        int i3 = afp.A01;
        if (i3 != 0) {
            linkedHashMapA10.put("camera_type", i3 != 1 ? i3 != 2 ? i3 != 3 ? "OneCamera" : "LiteCamera" : "ARKCaptureSession" : "MultiCaptureManager");
        }
        String str4 = afp.A07;
        if (str4.length() != 0) {
            linkedHashMapA10.put(AbstractC93724aA.A00(1256), str4);
        }
        Iterator itA102 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA102.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA102);
            userFlowLoggerImpl.flowAnnotate(j, AnonymousClass001.A0j(entryA132), AnonymousClass001.A0i(entryA132));
        }
    }

    @Override // p000X.InterfaceC22251AiW
    public void annotate(long j, String str, String str2, String str3) {
        throw AnonymousClass001.A0T("Not yet implemented");
    }

    @Override // p000X.InterfaceC22251AiW
    public void endFail(long j, String str, int i, String str2) {
        C24750yX.A0G(str2, 3);
        UserFlowLoggerImpl userFlowLoggerImpl = this.A01;
        userFlowLoggerImpl.flowAnnotate(j, "domain", str);
        userFlowLoggerImpl.flowAnnotate(j, "code", i);
        userFlowLoggerImpl.flowAnnotate(j, "message", str2);
        userFlowLoggerImpl.flowAnnotate(j, "error_json", new JSONObject(AbstractC165637oT.A0z("message", str2, C18N.A17("domain", str), C18O.A0y("code", i))).toString());
        userFlowLoggerImpl.flowEndFail(j, "", null, null);
    }

    @Override // p000X.InterfaceC22251AiW
    public void endSuccess(long j, String str) {
        this.A01.flowEndSuccess(j, str);
    }

    @Override // p000X.InterfaceC22251AiW
    public void markPoint(long j, int i) {
        UserFlowLoggerImpl userFlowLoggerImpl = this.A01;
        String strA00 = A00(i);
        userFlowLoggerImpl.flowMarkPoint(j, strA00);
        userFlowLoggerImpl.flowAnnotate(j, AbstractC10760Rg.A0Z("cp_", strA00), this.A00.currentMonotonicTimestamp());
    }

    @Override // p000X.InterfaceC22251AiW
    public void startWithFlowInstanceId(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        throw C0RU.createAndThrow();
    }
}
