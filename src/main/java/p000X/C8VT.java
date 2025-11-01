package p000X;

import com.google.common.base.Objects;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.8VT, reason: invalid class name */
/* loaded from: classes5.dex */
public enum C8VT {
    JPG("jpg"),
    PNG("png"),
    GIF("gif"),
    WEBP("webp"),
    MP4("mp4");

    public static final Map A00 = ImmutableMap.m425of((Object) "image/webp", (Object) "webp", (Object) "video/mp4", (Object) "mp4");
    public final String stringValue;

    C8VT(String str) {
        this.stringValue = str;
    }

    public static C8VT A00(String str) {
        if (str != null) {
            Map map = A00;
            boolean zContainsKey = map.containsKey(str);
            Object obj = str;
            if (zContainsKey) {
                obj = map.get(str);
            }
            for (C8VT c8vt : values()) {
                if (Objects.equal(c8vt.stringValue, obj)) {
                    return c8vt;
                }
            }
        }
        return null;
    }
}
