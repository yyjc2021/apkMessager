package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.GJw */
/* loaded from: classes7.dex */
public final class C34361GJw {
    public final C273418w A00 = AbstractC22354AkF.A0B();
    public final Map A01 = new WeakHashMap();

    public static final void A00(ThreadKey threadKey, C34361GJw c34361GJw) {
        Map map = c34361GJw.A01;
        synchronized (map) {
            map.remove(threadKey);
        }
    }

    public final GQJ A01(ThreadKey threadKey) {
        GQJ gqj;
        Map map = this.A01;
        synchronized (map) {
            gqj = (GQJ) map.get(threadKey);
        }
        return gqj;
    }
}
