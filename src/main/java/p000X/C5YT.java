package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.5YT */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class C5YT {
    public static /* synthetic */ Map A00(Map.Entry[] entryArr) {
        HashMap map = new HashMap(entryArr.length);
        for (Map.Entry entry : entryArr) {
            Object key = entry.getKey();
            key.getClass();
            Object value = entry.getValue();
            value.getClass();
            if (map.put(key, value) != null) {
                throw AnonymousClass002.A05(key, "duplicate key: ", AnonymousClass001.A0k());
            }
        }
        return Collections.unmodifiableMap(map);
    }
}
