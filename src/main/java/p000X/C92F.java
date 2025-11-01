package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.92F, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C92F {
    public static C58472je A00(Map map) {
        C58472je c58472je = new C58472je(0);
        Object obj = map.get("manifest_capabilities");
        if (obj != null) {
            c58472je.A0B("manifest_capabilities", (List) obj);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            Object obj2 = map.get("supported_sdk_versions");
            if (obj2 != null) {
                Map map2 = (Map) obj2;
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, map2.get("min_version"), "min_version");
                C06T.A00(c06tA0Q, map2.get("max_version"), "max_version");
                c58472je.A03().A0I(c06tA0Q, "supported_sdk_versions");
                Object obj3 = map.get("texture_compression");
                c58472je.A0A("texture_compression", "etc2_compression".equals(obj3) ? "ETC" : "pvr_compression".equals(obj3) ? "PVR" : "UNCOMPRESSED");
                return c58472je;
            }
            Preconditions.checkNotNull(obj2);
        } else {
            Preconditions.checkNotNull(obj);
        }
        throw C0RU.createAndThrow();
    }

    public static ImmutableList A01(Map map) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            C58472je c58472je = new C58472je(55);
            c58472je.A0A("name", strA0h);
            c58472je.A0A("value", String.valueOf(map.get(strA0h)));
            builderA0x.add((Object) c58472je);
        }
        return builderA0x.build();
    }
}
