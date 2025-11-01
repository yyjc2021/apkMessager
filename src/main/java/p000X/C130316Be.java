package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.6Be, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130316Be {
    public final Map A00 = new LinkedHashMap();

    public final synchronized C130326Bf A00(ThreadKey threadKey) {
        C130326Bf c130326Bf;
        Map map = this.A00;
        c130326Bf = (C130326Bf) map.get(threadKey);
        if (c130326Bf == null) {
            c130326Bf = new C130326Bf();
            map.put(threadKey, c130326Bf);
        }
        return c130326Bf;
    }
}
