package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.Jns, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41803Jns {
    public InterfaceC12540aG A00;
    public MetaAILoggingParams A01;

    public static final void A00(C2ON c2on, EnumC77263iL enumC77263iL, C23261Azt c23261Azt, C41803Jns c41803Jns, String str, String str2, int i, int i2, int i3) {
        if (c23261Azt != null) {
            Map map = c23261Azt.A00;
            map.get(C18M.A00(405));
            map.get(C18M.A00(571));
            map.get(C18M.A00(1377));
            map.get(C18M.A00(1442));
            map.get("local_call_id");
        }
        C62112rg c62112rgA0A = C18O.A0A(c41803Jns.A00, C18M.A00(212));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A07(c62112rgA0A, "action_type", i);
            C62112rg.A07(c62112rgA0A, "view_name", i2);
            c62112rgA0A.A7f("selected_item", str);
            c62112rgA0A.A7f("agent_id", null);
            c62112rgA0A.A7f("agent_personality", null);
            c62112rgA0A.A7f(C18M.A00(105), null);
            AbstractC93734aB.A1K(enumC77263iL, c62112rgA0A);
            c62112rgA0A.A7f("thread_session_id", str2);
            c62112rgA0A.A5N("is_e2ee", null);
            c62112rgA0A.A5q(c2on, "entry_point");
            String strA00 = C18M.A00(241);
            if (i3 != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA0A, strA00, i3);
            } else {
                c62112rgA0A.A7f(strA00, null);
            }
            c62112rgA0A.A7f("bot_response_id", null);
            c62112rgA0A.A5q(null, C18M.A00(238));
            AbstractC36435HSq.A1T(c62112rgA0A, null);
            c62112rgA0A.A7h(null, "tab_card_info");
            c62112rgA0A.A7h(null, "entity_info");
            c62112rgA0A.A7h(c23261Azt, "ai_voice");
            c62112rgA0A.Beo();
        }
    }

    public static final void A01(EnumC40067Izh enumC40067Izh, EnumC56836SXz enumC56836SXz, C41803Jns c41803Jns, String str, String str2, String str3, Map map) {
        MetaAILoggingParams metaAILoggingParams = c41803Jns.A01;
        LinkedHashMap linkedHashMapA07 = C05A.A07(C18N.A17("app_session_id", metaAILoggingParams != null ? metaAILoggingParams.A02 : null), C18N.A17("surface_session_id", metaAILoggingParams != null ? metaAILoggingParams.A09 : null), C18N.A17("entrypoint", metaAILoggingParams != null ? metaAILoggingParams.A07 : null), C18N.A17("camera_entry_point", metaAILoggingParams != null ? metaAILoggingParams.A06 : null), C18N.A17("camera_destination", metaAILoggingParams != null ? metaAILoggingParams.A05 : null));
        if (!map.isEmpty()) {
            linkedHashMapA07.putAll(map);
        }
        C62112rg c62112rgA0A = C18O.A0A(c41803Jns.A00, C18M.A00(1789));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, str);
            c62112rgA0A.A5q(enumC56836SXz, "surface");
            c62112rgA0A.A5q(enumC40067Izh, "intent_name");
            if (metaAILoggingParams == null) {
                throw AnonymousClass001.A0O();
            }
            c62112rgA0A.A7f("bottom_sheet_session_id", metaAILoggingParams.A04);
            String str4 = metaAILoggingParams.A09;
            if (str4 == null) {
                str4 = "";
            }
            c62112rgA0A.A7f("surface_session_id", str4);
            c62112rgA0A.A7f(AbstractC76793hO.A00(69), str3);
            c62112rgA0A.A5q(metaAILoggingParams.A01, "ls_thread_type");
            c62112rgA0A.A6Z("app_context_data", linkedHashMapA07);
            c62112rgA0A.A7f("surface_string_override", str2);
            c62112rgA0A.A5q(C24750yX.areEqual(metaAILoggingParams.A08, "fb_reshare") ? EnumC40044IzK.A01 : null, "entrypoint");
            c62112rgA0A.Beo();
        }
    }

    public void A02(C2ON c2on, boolean z) {
        A00(c2on, null, null, this, z ? AbstractC22351AkC.A00(141) : "cancel", null, 0, 38, Integer.MIN_VALUE);
    }

    public void A03(C2ON c2on, boolean z) {
        A00(c2on, EnumC77263iL.A01, null, this, z ? "allow" : "deny", null, 0, 63, Integer.MIN_VALUE);
    }

    public void A04(EnumC40067Izh enumC40067Izh, EnumC56836SXz enumC56836SXz, String str) {
        A01(enumC40067Izh, enumC56836SXz, this, "close_bottom_sheet", str, null, C05A.A0E());
    }

    public void A05(EnumC40067Izh enumC40067Izh, EnumC56836SXz enumC56836SXz, String str) {
        AbstractC93754aD.A1K(enumC56836SXz, enumC40067Izh);
        A01(enumC40067Izh, enumC56836SXz, this, "feedback_menu_click", str, null, C05A.A0E());
    }

    public void A06(EnumC40067Izh enumC40067Izh, EnumC56836SXz enumC56836SXz, String str) {
        AbstractC93754aD.A1K(enumC56836SXz, enumC40067Izh);
        A01(enumC40067Izh, enumC56836SXz, this, "negative_feedback_click", str, null, C05A.A0E());
    }

    public void A07(EnumC40067Izh enumC40067Izh, EnumC56836SXz enumC56836SXz, String str) {
        AbstractC93754aD.A1K(enumC56836SXz, enumC40067Izh);
        A01(enumC40067Izh, enumC56836SXz, this, "bottom_sheet_open", str, null, C05A.A0E());
    }

    public void A08(EnumC40067Izh enumC40067Izh, EnumC56836SXz enumC56836SXz, String str) {
        A01(enumC40067Izh, enumC56836SXz, this, "open_intent", str, null, C05A.A0E());
    }

    public void A09(EnumC40067Izh enumC40067Izh, EnumC56836SXz enumC56836SXz, String str) {
        AbstractC93754aD.A1K(enumC56836SXz, enumC40067Izh);
        A01(enumC40067Izh, enumC56836SXz, this, "feedback_submitted", str, "thumbs_up", C05A.A0E());
    }
}
