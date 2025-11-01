package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.JYn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40933JYn {
    public InterfaceC12540aG A00;
    public MetaAILoggingParams A01;

    public static final void A00(EnumC40064Ize enumC40064Ize, C40933JYn c40933JYn, String str, Map map) {
        MetaAILoggingParams metaAILoggingParams = c40933JYn.A01;
        if (metaAILoggingParams == null) {
            throw new InternalError("Logging params are null for MetaAI logger");
        }
        C03R c03rA17 = C18N.A17("app_session_id", metaAILoggingParams.A02);
        String str2 = metaAILoggingParams.A09;
        LinkedHashMap linkedHashMapA07 = C05A.A07(c03rA17, C18N.A17("surface_session_id", str2), C18N.A17("entrypoint", metaAILoggingParams.A07), C18N.A17("camera_entry_point", metaAILoggingParams.A06), C18N.A17("camera_destination", metaAILoggingParams.A05));
        if (!map.isEmpty()) {
            linkedHashMapA07.putAll(map);
        }
        C62112rg c62112rgA0A = C18O.A0A(c40933JYn.A00, C18M.A00(1787));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(enumC40064Ize, TraceFieldType.AdhocEventName);
            c62112rgA0A.A7f("destination_session_id", metaAILoggingParams.A04);
            if (str2 == null) {
                str2 = "";
            }
            c62112rgA0A.A7f("referrer_session_id", str2);
            if (str == null && (str = metaAILoggingParams.A03) == null) {
                str = "";
            }
            c62112rgA0A.A7f("bot_response_id", str);
            c62112rgA0A.A5q(metaAILoggingParams.A00, "destination_name");
            c62112rgA0A.A6Z("app_context_data", linkedHashMapA07);
            c62112rgA0A.Beo();
        }
    }

    public void A01(String str) {
        A00(EnumC40064Ize.FIRST_RESPONSE_TOKEN_VPV, this, str, C05A.A0E());
    }

    public void A02(String str) {
        A00(EnumC40064Ize.LAST_RESPONSE_TOKEN_VPV, this, str, C05A.A0E());
    }

    @NeverInline
    public void A03(String str) {
        A00(EnumC40064Ize.RESPONSE_VPV, this, str, C05A.A0E());
    }
}
