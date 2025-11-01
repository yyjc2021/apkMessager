package p000X;

import com.facebook.messaging.model.send.PendingSendQueueKey;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.2U7 */
/* loaded from: classes2.dex */
public final class C2U7 {
    public final Map A00 = new ConcurrentHashMap();
    public final C0Js A01;

    public C2U7(C0Js c0Js) {
        this.A01 = c0Js;
    }

    public C2UC A00(PendingSendQueueKey pendingSendQueueKey) {
        Map map = this.A00;
        C2UC c2uc = (C2UC) map.get(pendingSendQueueKey);
        if (c2uc != null) {
            return c2uc;
        }
        C0Js c0Js = this.A01;
        C2UC c2uc2 = new C2UC();
        c2uc2.A06 = C18N.A11();
        c2uc2.A00 = 0;
        c2uc2.A03 = c0Js;
        c2uc2.A04 = pendingSendQueueKey;
        c2uc2.A01 = c0Js.now();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(pendingSendQueueKey, c2uc2);
        return c2uc2;
    }
}
