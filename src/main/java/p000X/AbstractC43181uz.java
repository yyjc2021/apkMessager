package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;

/* renamed from: X.1uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC43181uz {
    public static final C0AO A00 = new C0AO("CLOSED");

    public static final Object A00(Function2 function2, AbstractC878247c abstractC878247c, long j) {
        while (true) {
            if (abstractC878247c.A00 >= j && !abstractC878247c.A03()) {
                return abstractC878247c;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4E8.A00;
            Object obj = atomicReferenceFieldUpdater.get(abstractC878247c);
            C0AO c0ao = A00;
            if (obj == c0ao) {
                return c0ao;
            }
            AbstractC878247c abstractC878247c2 = (AbstractC878247c) ((C4E8) obj);
            if (abstractC878247c2 == null) {
                abstractC878247c2 = (AbstractC878247c) function2.invoke(Long.valueOf(abstractC878247c.A00 + 1), abstractC878247c);
                if (AbstractC42711uA.A00(abstractC878247c, null, abstractC878247c2, atomicReferenceFieldUpdater)) {
                    if (abstractC878247c.A03()) {
                        abstractC878247c.A02();
                    }
                }
            }
            abstractC878247c = abstractC878247c2;
        }
    }
}
