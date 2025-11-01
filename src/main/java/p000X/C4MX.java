package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.4MX */
/* loaded from: classes3.dex */
public abstract class C4MX extends AnonymousClass483 implements InterfaceC76093eU, C4ZK {
    public AbstractC879847y A00;

    public final AbstractC879847y A05() {
        AbstractC879847y abstractC879847y = this.A00;
        if (abstractC879847y != null) {
            return abstractC879847y;
        }
        C24750yX.A0O("job");
        throw C0RU.createAndThrow();
    }

    public void A06(Throwable th) {
        if (!(this instanceof C4YU)) {
            C4YV c4yv = (C4YV) this;
            if (C4YV.A01.compareAndSet(c4yv, 0, 1)) {
                c4yv.A00.invoke(th);
                return;
            }
            return;
        }
        C4YU c4yu = (C4YU) this;
        AbstractC879847y abstractC879847y = c4yu.A01;
        Object objA00 = AbstractC879847y.A01.get(abstractC879847y);
        if (!(objA00 instanceof C42821uL)) {
            objA00 = AbstractC42461tk.A00(objA00);
        }
        C1vB.A00(abstractC879847y, objA00, c4yu.A00);
    }

    public boolean A07() {
        return !(this instanceof C4YU);
    }

    @Override // p000X.C4ZK
    public C42961ud AwI() {
        return null;
    }

    @Override // p000X.C4ZK
    public boolean BV1() {
        return true;
    }

    @Override // p000X.InterfaceC76093eU
    public void dispose() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        Object obj2;
        AnonymousClass483 anonymousClass483;
        Object c42971ue;
        AbstractC879847y abstractC879847yA05 = this.A00;
        if (abstractC879847yA05 == null) {
            abstractC879847yA05 = A05();
        }
        do {
            atomicReferenceFieldUpdater = AbstractC879847y.A01;
            obj = atomicReferenceFieldUpdater.get(abstractC879847yA05);
            if (!(obj instanceof C4MX)) {
                if (!(obj instanceof C4ZK) || ((C4ZK) obj).AwI() == null) {
                    return;
                }
                do {
                    atomicReferenceFieldUpdater2 = AnonymousClass483.A00;
                    obj2 = atomicReferenceFieldUpdater2.get(this);
                    if ((obj2 instanceof C42971ue) || obj2 == this) {
                        return;
                    }
                    if (obj2 == null) {
                        C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        throw C0RU.createAndThrow();
                    }
                    anonymousClass483 = (AnonymousClass483) obj2;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = AnonymousClass483.A02;
                    c42971ue = atomicReferenceFieldUpdater3.get(anonymousClass483);
                    if (c42971ue == null) {
                        c42971ue = new C42971ue(anonymousClass483);
                        atomicReferenceFieldUpdater3.set(anonymousClass483, c42971ue);
                    }
                } while (!AbstractC42711uA.A00(this, obj2, c42971ue, atomicReferenceFieldUpdater2));
                AnonymousClass483.A00(anonymousClass483);
                return;
            }
            if (obj != this) {
                return;
            }
        } while (!AbstractC42711uA.A00(abstractC879847yA05, obj, AbstractC42461tk.A00, atomicReferenceFieldUpdater));
    }

    @Override // p000X.AnonymousClass483
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass001.A0X(this));
        sbA0k.append('@');
        C18N.A1Q(sbA0k, System.identityHashCode(this));
        sbA0k.append("[job@");
        C18N.A1Q(sbA0k, System.identityHashCode(A05()));
        sbA0k.append(']');
        return sbA0k.toString();
    }
}
