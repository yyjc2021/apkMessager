package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes5.dex */
public final class A10 {
    public ThreadKey A00;
    public final Map A01;
    public final Map A02;
    public final C0WC A03;
    public final C0WF A04;

    public A10() {
        C0VW c0vwA00 = AbstractC07270Ab.A00(C18170lm.A00);
        this.A03 = c0vwA00;
        this.A04 = c0vwA00;
        this.A01 = C18N.A10();
        this.A02 = C18N.A10();
    }

    public static final void A00(A10 a10, Collection collection) {
        ThreadKey threadKey = a10.A00;
        if (threadKey != null) {
            Map map = a10.A01;
            Iterable iterable = (Iterable) map.get(threadKey);
            if (iterable == null) {
                iterable = C18170lm.A00;
            }
            Set setA0w = AbstractC12100Xa.A0w(iterable);
            setA0w.addAll(collection);
            a10.A03.D60(setA0w);
            map.put(threadKey, setA0w);
        }
    }
}
