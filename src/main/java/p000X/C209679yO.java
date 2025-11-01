package p000X;

import android.content.Context;
import com.facebook.graphql.calls.GraphQlCallInput;
import java.util.List;
import java.util.Map;

/* renamed from: X.9yO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209679yO {
    public static final synchronized C58472je A00(Context context, InterfaceC22254Aia interfaceC22254Aia) {
        C58472je c58472je;
        C24750yX.A0I(context, interfaceC22254Aia);
        Map mapA00 = AbstractC175188Fq.A00(context, interfaceC22254Aia);
        C24750yX.A0C(mapA00);
        c58472je = new C58472je(156);
        Object obj = mapA00.get("manifest_capabilities");
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        c58472je.A0B("manifest_capabilities", (List) obj);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        Object obj2 = mapA00.get("supported_sdk_versions");
        if (obj2 == null) {
            throw AnonymousClass001.A0O();
        }
        Map map = (Map) obj2;
        Object obj3 = map.get("min_version");
        if (obj3 == null) {
            throw AnonymousClass001.A0P("no minimum version found");
        }
        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, Double.valueOf(((Number) obj3).doubleValue()), "min_version");
        Object obj4 = map.get("max_version");
        if (obj4 == null) {
            throw AnonymousClass001.A0P("no maximum version found");
        }
        C06T.A00(c06tA0Q, Double.valueOf(((Number) obj4).doubleValue()), "max_version");
        c58472je.A03().A0I(c06tA0Q, "supported_sdk_versions");
        Object obj5 = mapA00.get("supported_beta_sdk_versions");
        if (obj5 == null) {
            throw AnonymousClass001.A0O();
        }
        Map map2 = (Map) obj5;
        Object obj6 = map2.get("beta_min_version");
        if (obj6 == null) {
            throw AnonymousClass001.A0P("no minimum beta version found");
        }
        C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, Double.valueOf(((Number) obj6).doubleValue()), "min_version");
        Object obj7 = map2.get("beta_max_version");
        if (obj7 == null) {
            throw AnonymousClass001.A0P("no maximum beta version found");
        }
        C06T.A00(c06tA0Q2, Double.valueOf(((Number) obj7).doubleValue()), "max_version");
        c58472je.A03().A0I(c06tA0Q2, "supported_beta_sdk_versions");
        String strA0c = AnonymousClass001.A0c("texture_compression", mapA00);
        c58472je.A0A("texture_compression", "etc2_compression".equals(strA0c) ? "ETC" : "pvr_compression".equals(strA0c) ? "PVR" : "UNCOMPRESSED");
        return c58472je;
    }
}
