package p000X;

import com.facebook.proxygen.TraceFieldType;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Jrg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41916Jrg {
    public InterfaceC12540aG A00;
    public EnumC56830SXs A01;
    public EnumC56836SXz A02;
    public AnonymousClass473 A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public Map A0A;

    public static final void A00(EnumC40075Izp enumC40075Izp, EnumC40041IzH enumC40041IzH, EnumC40042IzI enumC40042IzI, EnumC40068Izi enumC40068Izi, CNK cnk, EnumC40043IzJ enumC40043IzJ, EnumC40057IzX enumC40057IzX, C41916Jrg c41916Jrg, Integer num, Integer num2, Integer num3, String str, JSONArray jSONArray, boolean z) throws JSONException {
        C62112rg c62112rgA0A = C18O.A0A(c41916Jrg.A00, AbstractC22351AkC.A00(170));
        if (c62112rgA0A.isSampled()) {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            if (z) {
                jSONObjectA15.put("has_extended_capture_photos", z);
            }
            if (num2 != null) {
                jSONObjectA15.put("success_count", num2.intValue());
            }
            if (num3 != null) {
                jSONObjectA15.put(AbstractC165597oP.A00(228), num3.intValue());
            }
            if (jSONArray != null) {
                jSONObjectA15.put("verification_results", jSONArray);
            }
            c62112rgA0A.A5q(enumC40075Izp, "event_type");
            c62112rgA0A.A7f("surface_session_id", c41916Jrg.A08);
            c62112rgA0A.A7f("bottom_sheet_session_id", c41916Jrg.A04);
            c62112rgA0A.A7f("intent_session_id", c41916Jrg.A06);
            Map map = c41916Jrg.A0A;
            c62112rgA0A.A6Z("app_context_data", map);
            c62112rgA0A.A7f("thread_type", map != null ? AnonymousClass001.A0c("thread_type", map) : null);
            String str2 = c41916Jrg.A09;
            c62112rgA0A.A5q(str2 != null ? str2.equals("AI_BOT") ? EnumC40058IzY.AI_BOT : str2.equals("GROUP") ? EnumC40058IzY.GROUP : EnumC40058IzY.ONE_TO_ONE : null, "thread_type_enum");
            c62112rgA0A.A5q(c41916Jrg.A01, "entry_point");
            c62112rgA0A.A7f("entry_point_string_override", c41916Jrg.A05);
            c62112rgA0A.A5q(enumC40068Izi, "exit_reason");
            c62112rgA0A.A5q(cnk, "onboarding_result");
            c62112rgA0A.A5q(enumC40042IzI, "capture_type");
            c62112rgA0A.A6X("num_images_selected", num != null ? C18O.A0b(num) : null);
            c62112rgA0A.A5q(enumC40041IzH, AbstractC22351AkC.A00(435));
            c62112rgA0A.A7f("extended_capture_extras", jSONObjectA15.length() > 0 ? jSONObjectA15.toString() : null);
            c62112rgA0A.A5q(c41916Jrg.A02, "surface");
            c62112rgA0A.A7f("surface_string_override", c41916Jrg.A07);
            c62112rgA0A.A7f("error_extras", str);
            c62112rgA0A.A5q(enumC40043IzJ, TraceFieldType.ErrorCode);
            c62112rgA0A.A5q(enumC40057IzX, "restart_reason");
            c62112rgA0A.Beo();
        }
    }

    public static final void A01(EnumC40075Izp enumC40075Izp, EnumC40043IzJ enumC40043IzJ, C41916Jrg c41916Jrg, Integer num, String str) throws JSONException {
        A00(enumC40075Izp, null, null, null, null, enumC40043IzJ, null, c41916Jrg, num, null, null, str, null, false);
    }

    @NeverInline
    public static final void A02(EnumC40075Izp enumC40075Izp, C41916Jrg c41916Jrg) throws JSONException {
        A00(enumC40075Izp, null, null, null, null, null, null, c41916Jrg, null, null, null, null, null, false);
    }

    public final void A03() {
        A01(EnumC40075Izp.A0K, EnumC40043IzJ.CAMERA_CAPTURE_ERROR, this, null, "Created bitmap is null");
    }

    public final void A04(CNK cnk, boolean z) throws JSONException {
        A00(EnumC40075Izp.A0J, null, null, null, cnk, null, null, this, null, null, null, null, null, z);
    }

    public final void A05(String str) throws JSONException {
        C24750yX.A0G(str, 0);
        A01(EnumC40075Izp.A0h, EnumC40043IzJ.CAMERA_CAPTURE_ERROR, this, null, str);
    }

    public final void A06(JSONArray jSONArray, int i, int i2) throws JSONException {
        A00(EnumC40075Izp.A0G, null, null, null, null, null, null, this, null, Integer.valueOf(i), Integer.valueOf(i2), null, jSONArray, false);
    }

    public final void A07(JSONArray jSONArray, int i, int i2) throws JSONException {
        A00(EnumC40075Izp.A0H, null, null, null, null, null, null, this, null, Integer.valueOf(i), Integer.valueOf(i2), null, jSONArray, false);
    }
}
