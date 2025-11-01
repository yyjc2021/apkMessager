package p000X;

import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.Map;

/* renamed from: X.Jqc */
/* loaded from: classes8.dex */
public final class C41857Jqc {
    public InterfaceC12540aG A00;
    public EnumC40059IzZ A01;
    public ImagineEditCanvasParams A02;
    public C41803Jns A03;
    public Map A04;

    public static void A00(C41857Jqc c41857Jqc) {
        A01(c41857Jqc);
        c41857Jqc.A04.put("current_screen", "landing_page");
    }

    public static final void A01(C41857Jqc c41857Jqc) {
        Map map = c41857Jqc.A04;
        map.clear();
        map.put("intents_version", "2");
    }

    public static final void A02(C41857Jqc c41857Jqc, String str) {
        ImagineEditCanvasParams imagineEditCanvasParams = c41857Jqc.A02;
        ImagineSource imagineSource = imagineEditCanvasParams.A03;
        String strA0E = AbstractC36441HSw.A0E(imagineSource);
        MetaAILoggingParams metaAILoggingParams = imagineEditCanvasParams.A04;
        Map mapA0J = AbstractC36441HSw.A0J(metaAILoggingParams, strA0E);
        C62112rg c62112rgA0A = C18O.A0A(c41857Jqc.A00, "meta_ai_intents_image_editing_events");
        if (c62112rgA0A.isSampled()) {
            AbstractC36440HSv.A0z(c62112rgA0A, imagineSource, str);
            c62112rgA0A.A5q(c41857Jqc.A01, "source_image_type");
            c62112rgA0A.A7f("bottom_sheet_session_id", metaAILoggingParams.A04);
            c62112rgA0A.A7f("response_image_type", "");
            c62112rgA0A.A6Z("app_context_data", mapA0J);
            c62112rgA0A.A7f("surface_string_override", imagineEditCanvasParams.A09);
            c62112rgA0A.A5q(imagineEditCanvasParams.A00, "ls_thread_type");
            c62112rgA0A.A6Z("variant_metadata", C05A.A0A(c41857Jqc.A04));
            c62112rgA0A.Beo();
        }
    }
}
