package p000X;

import android.webkit.MimeTypeMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.53X, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C53X {
    public static final MimeTypeMap A00 = MimeTypeMap.getSingleton();
    public static final Map A01;
    public static final Map A02;

    static {
        HashMap map = new HashMap(2);
        map.put("image/heif", "heif");
        map.put("image/heic", "heic");
        A02 = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap(2);
        map2.put("heif", "image/heif");
        map2.put("heic", "image/heic");
        A01 = Collections.unmodifiableMap(map2);
    }
}
