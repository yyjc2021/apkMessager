package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.2eK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55712eK {
    @NeverInline
    public final String A00(Map map) {
        if (map.isEmpty()) {
            return null;
        }
        Object obj = map.get("marketplace_target_id");
        if (obj == null && (obj = map.get("marketplace_product_id")) == null) {
            obj = map.get("marketplace_id");
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
