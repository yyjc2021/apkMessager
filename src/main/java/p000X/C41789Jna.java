package p000X;

import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.Map;

/* renamed from: X.Jna */
/* loaded from: classes8.dex */
public final class C41789Jna {
    public InterfaceC12540aG A00;
    public ImagineCanvasParams A01;
    public C41803Jns A02;
    public Map A03;
    public C06E A04;

    public static final void A00(C41789Jna c41789Jna) {
        Map map = c41789Jna.A03;
        map.clear();
        map.put("intents_version", "2");
    }

    public static final void A01(C41789Jna c41789Jna, String str, boolean z) {
        ImagineCanvasParams imagineCanvasParams = c41789Jna.A01;
        ImagineSource imagineSource = imagineCanvasParams.A02;
        String strA0E = AbstractC36441HSw.A0E(imagineSource);
        MetaAILoggingParams metaAILoggingParams = imagineCanvasParams.A04;
        Map mapA10 = AbstractC165637oT.A10("unknown_source", strA0E, C18N.A17("app_session_id", metaAILoggingParams.A02), C18N.A17("surface_session_id", metaAILoggingParams.A09), C18N.A17("entrypoint", metaAILoggingParams.A07));
        C62112rg c62112rgA0A = C18O.A0A(c41789Jna.A00, "meta_ai_intents_image_creation_events");
        if (c62112rgA0A.isSampled()) {
            AbstractC36440HSv.A0z(c62112rgA0A, imagineSource, str);
            String str2 = (String) c41789Jna.A04.A0S();
            if (str2 == null) {
                str2 = "";
            }
            c62112rgA0A.A7f("intent_session_id", str2);
            c62112rgA0A.A7f("bottom_sheet_session_id", imagineCanvasParams.A08);
            c62112rgA0A.A7f("surface_session_id", imagineCanvasParams.A0E);
            c62112rgA0A.A7f("prompt_source", "suggested");
            c62112rgA0A.A7f("flash_session_id", "");
            AbstractC36438HSt.A1I(c62112rgA0A, imagineCanvasParams.A0K);
            c62112rgA0A.A0E("is_edited");
            c62112rgA0A.A5N("is_personalized", Boolean.valueOf(z));
            c62112rgA0A.A6Z("app_context_data", mapA10);
            c62112rgA0A.A7f("surface_string_override", imagineCanvasParams.A0D);
            c62112rgA0A.A5q(null, "current_screen");
            c62112rgA0A.A5q(imagineCanvasParams.A00, "ls_thread_type");
            c62112rgA0A.A6Z("variant_metadata", C05A.A0A(c41789Jna.A03));
            c62112rgA0A.Beo();
        }
    }

    public void A02() {
        C41803Jns c41803Jns = this.A02;
        ImagineCanvasParams imagineCanvasParams = this.A01;
        c41803Jns.A07(EnumC40067Izh.CREATE, TIM.A00(imagineCanvasParams.A02), imagineCanvasParams.A0D);
    }

    public void A03(String str) {
        A00(this);
        Map map = this.A03;
        map.put("current_screen", "results");
        map.put("button_name", str);
        A01(this, "ui_button_tap", false);
    }

    public void A04(String str) {
        C24750yX.A0G(str, 0);
        A00(this);
        Map map = this.A03;
        map.put("current_screen", "inspiration");
        map.put("toolbar_text", str);
        A01(this, "toolbar_tile_tap", false);
    }

    public void A05(boolean z) {
        A00(this);
        this.A03.put("current_screen", z ? "prompt" : "results");
        A01(this, "nav_button_tap", false);
    }
}
