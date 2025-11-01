package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: X.Cw9 */
/* loaded from: classes6.dex */
public final class C27497Cw9 {
    public C273418w A00;
    public C273418w A01;

    public static final int A00(ImmutableSet immutableSet, int i) {
        int i2 = 0;
        if (!(immutableSet instanceof Collection) || !immutableSet.isEmpty()) {
            Iterator<E> it = immutableSet.iterator();
            while (it.hasNext()) {
                if (ThreadKey.A00(((ThreadKey) it.next()).A06) == i && (i2 = i2 + 1) < 0) {
                    AbstractC16250gj.A1K();
                    throw C0RU.createAndThrow();
                }
            }
        }
        return i2;
    }

    public final void A01(ImmutableSet immutableSet, C08R c08r) {
        C877146l c877146l = (C877146l) C273418w.A0D(this.A00);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        C4GG c4ggA0e = C18N.A0e(immutableSet);
        while (c4ggA0e.hasNext()) {
            ThreadKey threadKey = (ThreadKey) c4ggA0e.next();
            C112785Qg c112785Qg = (C112785Qg) C273418w.A0D(this.A01);
            C24750yX.A0F(threadKey);
            C18N.A1N(c112785Qg.A01(threadKey), linkedHashMapA10, ThreadKey.A00(threadKey.A06));
        }
        C22388Ako.A04(c877146l.A0K(linkedHashMapA10), c08r, 79);
    }
}
