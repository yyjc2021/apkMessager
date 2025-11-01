package p000X;

import android.content.Context;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.PointEditor;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.2FP */
/* loaded from: classes2.dex */
public final class C2FP {
    public final Context A00;
    public final InterfaceC90384Js A01;
    public final InterfaceC90384Js A02;
    public final InterfaceC90384Js A03;
    public final InterfaceC90384Js A04;
    public final InterfaceC90384Js A05;
    public final C2FM A06;
    public final C2FN A07;
    public final LightweightQuickPerformanceLogger A08;

    public C2FP(Context context, InterfaceC90384Js interfaceC90384Js, InterfaceC90384Js interfaceC90384Js2, InterfaceC90384Js interfaceC90384Js3, InterfaceC90384Js interfaceC90384Js4, InterfaceC90384Js interfaceC90384Js5, C2FM c2fm, C2FN c2fn, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger) {
        C24750yX.A0G(lightweightQuickPerformanceLogger, 1);
        C24750yX.A0G(c2fm, 4);
        this.A08 = lightweightQuickPerformanceLogger;
        this.A03 = interfaceC90384Js;
        this.A06 = c2fm;
        this.A04 = interfaceC90384Js2;
        this.A01 = interfaceC90384Js3;
        this.A02 = interfaceC90384Js4;
        this.A05 = interfaceC90384Js5;
        this.A07 = c2fn;
        this.A00 = context;
    }

    public static final void A00(C4Hb c4Hb, C2FP c2fp) {
        Map mapAnh = c4Hb.Anh();
        int iHashCode = ((C46J) c4Hb).A09.hashCode();
        Object obj = mapAnh.get("image_source_extras");
        if (obj != null) {
            Map map = (Map) obj;
            c2fp.A02("mimeType", iHashCode, map);
            c2fp.A02(AbstractC93724aA.A00(1313), iHashCode, map);
            c2fp.A02(AbstractC93724aA.A00(154), iHashCode, map);
            c2fp.A02("attachment_pk", iHashCode, map);
        }
        c2fp.A02("id", iHashCode, mapAnh);
        c2fp.A02("image_format", iHashCode, mapAnh);
        c2fp.A02("origin", iHashCode, mapAnh);
        c2fp.A02("origin_sub", iHashCode, mapAnh);
        c2fp.A02("encoded_width", iHashCode, mapAnh);
        c2fp.A02("encoded_height", iHashCode, mapAnh);
        c2fp.A02("encoded_size", iHashCode, mapAnh);
        c2fp.A02("last_scan_num", iHashCode, mapAnh);
        c2fp.A02("bitmap_config", iHashCode, mapAnh);
        c2fp.A02("multiplex_enc_cnt", iHashCode, mapAnh);
        c2fp.A02("multiplex_bmp_cnt", iHashCode, mapAnh);
        c2fp.A02("started_as_prefetch", iHashCode, mapAnh);
        c2fp.A02("viewport", iHashCode, mapAnh);
        Object obj2 = mapAnh.get("scaletype");
        String strAjd = obj2 instanceof InterfaceC84623wX ? ((InterfaceC84623wX) obj2).Ajd() : String.valueOf(obj2);
        if (strAjd != null) {
            c2fp.A08.markerAnnotate(41222145, iHashCode, "scaletype", strAjd);
        }
        c2fp.A02("sizing_hint", iHashCode, mapAnh);
        c2fp.A02("smart_variation", iHashCode, mapAnh);
        c2fp.A02("smart_query", iHashCode, mapAnh);
    }

    public static final void A01(C4Hb c4Hb, C2FP c2fp, String str, String str2, Throwable th, Map map) {
        int iHashCode = ((C46J) c4Hb).A09.hashCode();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c2fp.A08;
        if (lightweightQuickPerformanceLogger.isMarkerOn(41222145, iHashCode, true)) {
            String strA0Z = AbstractC10760Rg.A0Z(str, "_end");
            MarkerEditor markerEditorWithMarker = lightweightQuickPerformanceLogger.withMarker(41222145, iHashCode);
            PointEditor pointEditor = markerEditorWithMarker.pointEditor(strA0Z);
            C24750yX.A0C(pointEditor);
            pointEditor.pointCustomTimestamp(-1L);
            pointEditor.addPointData("status", str2);
            if (map != null) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    pointEditor.addPointData(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                }
            }
            if (th != null) {
                pointEditor.addPointData("failure_reason", th.getMessage());
            }
            pointEditor.markerEditingCompleted();
            markerEditorWithMarker.markerEditingCompleted();
        }
    }

    private final void A02(String str, int i, Map map) {
        Object obj = map.get(str);
        if (obj != null) {
            this.A08.markerAnnotate(41222145, i, str, obj.toString());
        }
    }

    public static final boolean A03(C2FP c2fp) {
        return !((Boolean) c2fp.A03.get()).booleanValue();
    }
}
