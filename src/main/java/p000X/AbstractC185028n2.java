package p000X;

import java.util.HashMap;

/* renamed from: X.8n2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC185028n2 {
    public static final HashMap A00(String... strArr) {
        int length = strArr.length;
        if (length % 2 != 0) {
            throw AnonymousClass001.A0P("Arguments must be an even number");
        }
        HashMap map = new HashMap();
        for (int i = 0; i < length; i += 2) {
            String str = strArr[i];
            if (str == null) {
                throw AnonymousClass001.A0P("Key should not be null");
            }
            map.put(str, strArr[i + 1]);
        }
        return map;
    }
}
