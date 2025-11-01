package p000X;

import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.Map;

/* loaded from: classes8.dex */
public final class JT5 {
    public InterfaceC12540aG A00;
    public EnumC40059IzZ A01;
    public ImagineEditParams A02;
    public Map A03;

    public static final void A00(JT5 jt5, String str) {
        ImagineEditParams imagineEditParams = jt5.A02;
        ImagineSource imagineSource = imagineEditParams.A03;
        String strA0E = AbstractC36441HSw.A0E(imagineSource);
        MetaAILoggingParams metaAILoggingParams = imagineEditParams.A07;
        Map mapA0J = AbstractC36441HSw.A0J(metaAILoggingParams, strA0E);
        C62112rg c62112rgA0A = C18O.A0A(jt5.A00, "meta_ai_intents_image_editing_events");
        if (c62112rgA0A.isSampled()) {
            AbstractC36440HSv.A0z(c62112rgA0A, imagineSource, str);
            c62112rgA0A.A5q(jt5.A01, "source_image_type");
            c62112rgA0A.A7f("bottom_sheet_session_id", metaAILoggingParams.A04);
            c62112rgA0A.A7f("response_image_type", "");
            c62112rgA0A.A6Z("app_context_data", mapA0J);
            c62112rgA0A.A7f("surface_string_override", imagineEditParams.A0C);
            c62112rgA0A.A5q(imagineEditParams.A00, "ls_thread_type");
            c62112rgA0A.A6Z("variant_metadata", C05A.A0A(jt5.A03));
            c62112rgA0A.Beo();
        }
    }
}
