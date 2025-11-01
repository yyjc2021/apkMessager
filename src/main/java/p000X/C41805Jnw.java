package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.Map;

/* renamed from: X.Jnw */
/* loaded from: classes8.dex */
public final class C41805Jnw {
    public InterfaceC12540aG A00;
    public ImagineCreateParams A01;
    public C41803Jns A02;
    public Map A03;
    public C06E A04;

    public static final void A00(EnumC40060Iza enumC40060Iza, C41805Jnw c41805Jnw, String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        String str4 = str3;
        ImagineCreateParams imagineCreateParams = c41805Jnw.A01;
        ImagineSource imagineSource = imagineCreateParams.A06;
        String strA0E = AbstractC36441HSw.A0E(imagineSource);
        MetaAILoggingParams metaAILoggingParams = imagineCreateParams.A0A;
        C03R c03rA17 = C18N.A17("app_session_id", metaAILoggingParams.A02);
        String str5 = metaAILoggingParams.A09;
        Map mapA0D = C05A.A0D(c03rA17, C18N.A17("surface_session_id", str5), C18N.A17("entrypoint", metaAILoggingParams.A07), C18N.A17("camera_entry_point", metaAILoggingParams.A06), C18N.A17("camera_destination", metaAILoggingParams.A05), C18N.A17("unknown_source", strA0E));
        C62112rg c62112rgA0A = C18O.A0A(c41805Jnw.A00, "meta_ai_intents_image_creation_events");
        if (c62112rgA0A.isSampled()) {
            AbstractC36440HSv.A0z(c62112rgA0A, imagineSource, str);
            String str6 = (String) c41805Jnw.A04.A0S();
            if (str6 == null) {
                str6 = "";
            }
            c62112rgA0A.A7f("intent_session_id", str6);
            c62112rgA0A.A7f("bottom_sheet_session_id", metaAILoggingParams.A04);
            if (str5 == null) {
                str5 = "";
            }
            c62112rgA0A.A7f("surface_session_id", str5);
            c62112rgA0A.A7f("prompt_source", str2);
            if (str3 == null) {
                str4 = "";
            }
            c62112rgA0A.A7f("flash_session_id", str4);
            AbstractC36438HSt.A1I(c62112rgA0A, imagineCreateParams.A0T);
            c62112rgA0A.A5N("is_edited", Boolean.valueOf(z));
            c62112rgA0A.A5N("is_personalized", Boolean.valueOf(z2));
            c62112rgA0A.A6Z("app_context_data", mapA0D);
            c62112rgA0A.A7f("surface_string_override", imagineCreateParams.A0L);
            c62112rgA0A.A5N("is_ig_interest_personalized", Boolean.valueOf(z3));
            c62112rgA0A.A6X("image_index", C18N.A0l(i));
            c62112rgA0A.A5q(enumC40060Iza, "current_screen");
            c62112rgA0A.A5N("is_spotlight", Boolean.valueOf(z4));
            c62112rgA0A.A5q(imagineCreateParams.A01, "ls_thread_type");
            c62112rgA0A.A6Z("variant_metadata", C05A.A0A(c41805Jnw.A03));
            c62112rgA0A.Beo();
        }
    }

    public static final void A01(C41805Jnw c41805Jnw, String str) {
        A00(null, c41805Jnw, str, "suggested", null, -1, false, false, false, false);
    }

    public void A02() {
        EnumC40067Izh enumC40067Izh;
        ImagineCreateParams imagineCreateParams = this.A01;
        switch (imagineCreateParams.A05.ordinal()) {
            case 0:
            case 2:
                enumC40067Izh = EnumC40067Izh.CREATE;
                break;
            case 1:
            case 3:
            case 4:
            case 5:
                enumC40067Izh = EnumC40067Izh.EDIT;
                break;
            default:
                throw C18N.A16();
        }
        this.A02.A04(enumC40067Izh, TIM.A00(imagineCreateParams.A06), imagineCreateParams.A0L);
    }

    public void A03() {
        this.A04.add(C18P.A0i());
        C41803Jns c41803Jns = this.A02;
        ImagineCreateParams imagineCreateParams = this.A01;
        c41803Jns.A08(EnumC40067Izh.EDIT, TIM.A00(imagineCreateParams.A06), imagineCreateParams.A0L);
    }

    public void A04(EnumC40067Izh enumC40067Izh) {
        C41803Jns c41803Jns = this.A02;
        ImagineCreateParams imagineCreateParams = this.A01;
        c41803Jns.A06(enumC40067Izh, TIM.A00(imagineCreateParams.A06), imagineCreateParams.A0L);
    }

    public void A05(EnumC40067Izh enumC40067Izh) {
        C41803Jns c41803Jns = this.A02;
        ImagineCreateParams imagineCreateParams = this.A01;
        c41803Jns.A09(enumC40067Izh, TIM.A00(imagineCreateParams.A06), imagineCreateParams.A0L);
    }

    public void A06(EnumC40060Iza enumC40060Iza, String str, boolean z) {
        C24750yX.A0G(str, 0);
        A00(enumC40060Iza, this, "model_request_sent", str, null, -1, false, z, false, false);
    }

    public void A07(EnumC40060Iza enumC40060Iza, boolean z) {
        A00(enumC40060Iza, this, "scroll_content", "suggested", null, -1, false, false, false, z);
    }

    public void A08(String str, String str2, int i, boolean z, boolean z2) {
        C24750yX.A0G(str, 0);
        AbstractC36436HSr.A1U(str2, TraceFieldType.RequestID, this.A03);
        A00(null, this, "imagine_media_tap", str, null, i, false, z, z2, false);
    }

    public void A09(String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3) {
        AbstractC93754aD.A1M(str2, str3);
        Map map = this.A03;
        map.put("is_pregen", String.valueOf(z3));
        map.put("intent", str2);
        map.put("prompt_id", str3);
        A00(null, this, "suggestion_tile_impression", str, null, i, false, z, false, z2);
    }

    public void A0A(String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3) {
        AbstractC93754aD.A1M(str2, str3);
        Map map = this.A03;
        map.put("is_pregen", String.valueOf(z3));
        map.put("intent", str2);
        map.put("prompt_id", str3);
        A00(null, this, "suggestion_tile_tap", str, null, i, false, z, false, z2);
    }

    public void A0B(String str, String str2, String str3, String str4, String str5, int i, boolean z) {
        C24750yX.A0G(str, 0);
        Map map = this.A03;
        AbstractC36436HSr.A1U(str3, AbstractC22351AkC.A00(82), map);
        AbstractC36436HSr.A1U(str4, TraceFieldType.RequestID, map);
        AbstractC36436HSr.A1U(str5, "prompt_id", map);
        A00(null, this, "imagine_media_impression", str, str2, i, false, z, false, false);
    }

    public void A0C(String str, String str2, String str3, String str4, String str5, boolean z) {
        C24750yX.A0G(str, 0);
        Map map = this.A03;
        AbstractC36436HSr.A1U(str2, "prompt_id", map);
        AbstractC36436HSr.A1U(str3, TraceFieldType.RequestID, map);
        AbstractC36436HSr.A1U(str4, "response_id", map);
        AbstractC36436HSr.A1U(str5, "media_id", map);
        A00(null, this, "download_button_click", str, null, -1, false, z, false, false);
    }

    public void A0D(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        C24750yX.A0G(str, 0);
        Map map = this.A03;
        AbstractC36436HSr.A1U(str2, "prompt_id", map);
        AbstractC36436HSr.A1U(str3, TraceFieldType.RequestID, map);
        AbstractC36436HSr.A1U(str4, "response_id", map);
        AbstractC36436HSr.A1U(str5, "media_id", map);
        A00(null, this, "media_creation_finish", str, null, -1, z2, z, false, false);
    }

    public void A0E(String str, boolean z) {
        C24750yX.A0G(str, 0);
        A00(null, this, "model_response_received", str, null, -1, false, z, false, false);
    }
}
