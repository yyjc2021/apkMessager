package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.JnX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41786JnX {
    public InterfaceC12540aG A00;
    public String A01;

    public static final LinkedHashMap A00(Map map) {
        LinkedHashMap linkedHashMapA10 = AbstractC36438HSt.A10(map);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            linkedHashMapA10.put(((EnumC39911Iwu) entry.getKey()).value, entry.getValue());
        }
        return linkedHashMapA10;
    }

    private final void A01(EnumC40061Izb enumC40061Izb, C37732Hvj c37732Hvj, C37733Hvk c37733Hvk, C37734Hvl c37734Hvl, String str, String str2, String str3) {
        C62112rg c62112rgA0A = C18O.A0A(this.A00, C18M.A00(1788));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, enumC40061Izb.mValue);
            c62112rgA0A.A7f("video_gen_client_session_id", this.A01);
            c62112rgA0A.A7h(c37733Hvk, "navigation_payload");
            c62112rgA0A.A7h(c37732Hvj, "button_click_payload");
            c62112rgA0A.A7h(c37734Hvl, "server_response_payload");
            c62112rgA0A.A5q(enumC40061Izb, "event_type");
            AbstractC93734aB.A1M(c62112rgA0A, str);
            c62112rgA0A.A7f("external_conversation_id", str2);
            c62112rgA0A.A7f("preselected_prompt_id", str3);
            c62112rgA0A.Beo();
        }
    }

    public void A02(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map map, boolean z, boolean z2) {
        String strA00;
        String str9;
        C24750yX.A0G(num, 0);
        C37732Hvj c37732Hvj = new C37732Hvj();
        switch (num.intValue()) {
            case 0:
                strA00 = AbstractC76793hO.A00(6);
                break;
            case 1:
                strA00 = "done_button";
                break;
            case 2:
                strA00 = "download_button";
                break;
            case 3:
                strA00 = "edit_preset";
                break;
            case 4:
                strA00 = "generate";
                break;
            case 5:
                strA00 = AbstractC76793hO.A00(179);
                break;
            case 6:
                strA00 = "next_button";
                break;
            case 7:
                strA00 = "nux_continue_button";
                break;
            case 8:
                strA00 = "nux_dismiss_button";
                break;
            case 9:
                strA00 = "redo_button";
                break;
            case 10:
                strA00 = "stay_button";
                break;
            case 11:
                strA00 = AbstractC76793hO.A00(229);
                break;
            default:
                strA00 = "volume_button";
                break;
        }
        c37732Hvj.A07("button_name", strA00);
        c37732Hvj.A03("button_is_enabled", Boolean.valueOf(z2));
        c37732Hvj.A03("is_request_generation", Boolean.valueOf(z));
        c37732Hvj.A07("unique_click_event_id", str);
        if (num2 != null) {
            switch (num2.intValue()) {
                case 1:
                    str9 = "done_creation";
                    break;
                case 2:
                    str9 = "generate_mutation";
                    break;
                case 3:
                    str9 = "show_preset_details";
                    break;
                case 4:
                    str9 = "stay_in_creation";
                    break;
                case 5:
                    str9 = "trigger_trim";
                    break;
                default:
                    str9 = "close_creation";
                    break;
            }
        } else {
            str9 = null;
        }
        c37732Hvj.A07("action_type", str9);
        c37732Hvj.A07("prompt_piece_ent_id", str4);
        c37732Hvj.A07("button_label", str2);
        c37732Hvj.A07("project_title", str3);
        c37732Hvj.A07("src_media_upload_id", str5);
        c37732Hvj.A07("current_class_name", str6);
        c37732Hvj.A09("extra_data", A00(map));
        A01(EnumC40061Izb.BUTTON_CLICK, c37732Hvj, null, null, str7, str3, str8);
    }

    public final void A03(Integer num, String str, String str2, String str3, Map map) {
        A02(num, null, str, str2, null, null, null, null, str3, null, map, false, false);
    }

    public void A04(String str, String str2, String str3, String str4, String str5, Map map, boolean z) {
        C24750yX.A0G(str, 1);
        C37734Hvl c37734Hvl = new C37734Hvl();
        c37734Hvl.A03("success", Boolean.valueOf(z));
        c37734Hvl.A07("endpoint", str);
        c37734Hvl.A07(C18M.A00(548), str3);
        c37734Hvl.A07(AbstractC93724aA.A00(139), str2);
        c37734Hvl.A07(AbstractC93724aA.A00(199), null);
        c37734Hvl.A07("current_class_name", "ImagineVideoViewModel");
        c37734Hvl.A09("extra_data", A00(map));
        A01(EnumC40061Izb.SERVER_RESPONSE, null, null, c37734Hvl, str4, str3, str5);
    }

    public void A05(String str, String str2, String str3, Map map, boolean z) {
        C37733Hvk c37733Hvk = new C37733Hvk();
        c37733Hvk.A03("is_video_gen_entry_point", Boolean.valueOf(z));
        c37733Hvk.A03("is_video_gen_exit_point", false);
        c37733Hvk.A07("current_class_name", "ImagineVideoViewModel");
        c37733Hvk.A07("destination_class_name", null);
        c37733Hvk.A09("extra_data", A00(map));
        A01(EnumC40061Izb.NAVIGATION, null, c37733Hvk, null, str, str3, str2);
    }
}
