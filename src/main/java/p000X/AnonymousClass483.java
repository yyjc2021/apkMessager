package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.483, reason: invalid class name */
/* loaded from: classes3.dex */
public class AnonymousClass483 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater A00 = AtomicReferenceFieldUpdater.newUpdater(AnonymousClass483.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A01 = AtomicReferenceFieldUpdater.newUpdater(AnonymousClass483.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A02 = AtomicReferenceFieldUpdater.newUpdater(AnonymousClass483.class, Object.class, "_removedRef$volatile");
    public volatile /* synthetic */ Object _next$volatile = this;
    public volatile /* synthetic */ Object _prev$volatile = this;
    public volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (p000X.AbstractC42711uA.A00(r4, r1, ((p000X.C42971ue) r2).A00, r3) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AnonymousClass483 A00(AnonymousClass483 anonymousClass483) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A01;
            AnonymousClass483 anonymousClass4832 = (AnonymousClass483) atomicReferenceFieldUpdater.get(anonymousClass483);
            AnonymousClass483 anonymousClass4833 = anonymousClass4832;
            while (true) {
                AnonymousClass483 anonymousClass4834 = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = A00;
                    Object obj = atomicReferenceFieldUpdater2.get(anonymousClass4833);
                    if (obj == anonymousClass483) {
                        if (anonymousClass4832 == anonymousClass4833 || AbstractC42711uA.A00(anonymousClass483, anonymousClass4832, anonymousClass4833, atomicReferenceFieldUpdater)) {
                            break;
                        }
                    } else {
                        if (anonymousClass483.A03()) {
                            return null;
                        }
                        if (obj instanceof C42971ue) {
                            if (anonymousClass4834 != null) {
                                break;
                            }
                            anonymousClass4833 = (AnonymousClass483) atomicReferenceFieldUpdater.get(anonymousClass4833);
                        } else {
                            if (obj == null) {
                                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                                throw C0RU.createAndThrow();
                            }
                            anonymousClass4834 = anonymousClass4833;
                            anonymousClass4833 = (AnonymousClass483) obj;
                        }
                    }
                }
                anonymousClass4833 = anonymousClass4834;
            }
        }
    }

    public static final void A01(AnonymousClass483 anonymousClass483, AnonymousClass483 anonymousClass4832) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A01;
        do {
            obj = atomicReferenceFieldUpdater.get(anonymousClass4832);
            if (A00.get(anonymousClass483) != anonymousClass4832) {
                return;
            }
        } while (!AbstractC42711uA.A00(anonymousClass4832, obj, anonymousClass483, atomicReferenceFieldUpdater));
        if (anonymousClass483.A03()) {
            A00(anonymousClass4832);
        }
    }

    public final AnonymousClass483 A02() {
        C42971ue c42971ue;
        AnonymousClass483 anonymousClass483;
        Object obj = A00.get(this);
        if ((obj instanceof C42971ue) && (c42971ue = (C42971ue) obj) != null && (anonymousClass483 = c42971ue.A00) != null) {
            return anonymousClass483;
        }
        if (obj != null) {
            return (AnonymousClass483) obj;
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        throw C0RU.createAndThrow();
    }

    public boolean A03() {
        return A00.get(this) instanceof C42971ue;
    }

    public final boolean A04(AnonymousClass483 anonymousClass483, int i) {
        AnonymousClass483 anonymousClass483A00;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            anonymousClass483A00 = A00(this);
            if (anonymousClass483A00 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = A01;
                Object obj = atomicReferenceFieldUpdater2.get(this);
                while (true) {
                    anonymousClass483A00 = (AnonymousClass483) obj;
                    if (!anonymousClass483A00.A03()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater2.get(anonymousClass483A00);
                }
            }
            if (anonymousClass483A00 instanceof C42981uf) {
                return (((C42981uf) anonymousClass483A00).A00 & i) == 0 && anonymousClass483A00.A04(anonymousClass483, i);
            }
            A01.set(anonymousClass483, anonymousClass483A00);
            atomicReferenceFieldUpdater = A00;
            atomicReferenceFieldUpdater.set(anonymousClass483, this);
        } while (!AbstractC42711uA.A00(anonymousClass483A00, this, anonymousClass483, atomicReferenceFieldUpdater));
        A01(anonymousClass483, this);
        return true;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(new HT3(this, 1));
        sbA0k.append('@');
        C18N.A1Q(sbA0k, System.identityHashCode(this));
        return sbA0k.toString();
    }
}
