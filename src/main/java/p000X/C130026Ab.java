package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.6Ab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130026Ab {
    public final Map A00 = new LinkedHashMap();

    public final synchronized C130036Ac A00(ThreadKey threadKey) {
        Object c130036Ac;
        Map map = this.A00;
        c130036Ac = map.get(threadKey);
        if (c130036Ac == null) {
            c130036Ac = new C130036Ac();
            map.put(threadKey, c130036Ac);
        }
        return (C130036Ac) c130036Ac;
    }
}
