package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.4E8 */
/* loaded from: classes3.dex */
public abstract class C4E8 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater A00 = AtomicReferenceFieldUpdater.newUpdater(C4E8.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A01 = AtomicReferenceFieldUpdater.newUpdater(C4E8.class, Object.class, "_prev$volatile");
    public volatile /* synthetic */ Object _next$volatile;
    public volatile /* synthetic */ Object _prev$volatile;

    public final C4E8 A00() {
        Object obj = A00.get(this);
        if (obj == AbstractC43181uz.A00) {
            return null;
        }
        return (C4E8) obj;
    }

    public final void A01() {
        A01.set(this, null);
    }

    public final void A02() {
        C4E8 c4e8;
        Object obj;
        C4E8 c4e82;
        C4E8 c4e8A00;
        if (A00() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A01;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            while (true) {
                c4e8 = (C4E8) obj2;
                if (c4e8 == null || !c4e8.A03()) {
                    break;
                } else {
                    obj2 = atomicReferenceFieldUpdater.get(c4e8);
                }
            }
            C4E8 c4e8A002 = A00();
            C24750yX.A0F(c4e8A002);
            while (c4e8A002.A03() && (c4e8A00 = c4e8A002.A00()) != null) {
                c4e8A002 = c4e8A00;
            }
            do {
                obj = atomicReferenceFieldUpdater.get(c4e8A002);
                c4e82 = c4e8;
                if (obj == null) {
                    c4e82 = null;
                }
            } while (!AbstractC42711uA.A00(c4e8A002, obj, c4e82, atomicReferenceFieldUpdater));
            if (c4e8 != null) {
                A00.set(c4e8, c4e8A002);
            }
            if (!c4e8A002.A03() || c4e8A002.A00() == null) {
                if (c4e8 == null || !c4e8.A03()) {
                    return;
                }
            }
        }
    }

    public boolean A03() {
        AbstractC878247c abstractC878247c = (AbstractC878247c) this;
        return AbstractC878247c.A01.get(abstractC878247c) == abstractC878247c.A04() && abstractC878247c.A00() != null;
    }
}
