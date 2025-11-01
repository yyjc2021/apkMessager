package p000X;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.1ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42991ug implements C4ZK {
    public final C42961ud A00;
    public volatile /* synthetic */ Object _exceptionsHolder$volatile;
    public volatile /* synthetic */ int _isCompleting$volatile = 0;
    public volatile /* synthetic */ Object _rootCause$volatile;
    public static final /* synthetic */ AtomicIntegerFieldUpdater A01 = AtomicIntegerFieldUpdater.newUpdater(C42991ug.class, "_isCompleting$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A03 = AtomicReferenceFieldUpdater.newUpdater(C42991ug.class, Object.class, "_rootCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A02 = AtomicReferenceFieldUpdater.newUpdater(C42991ug.class, Object.class, "_exceptionsHolder$volatile");

    public C42991ug(Throwable th, C42961ud c42961ud) {
        this.A00 = c42961ud;
        this._rootCause$volatile = th;
    }

    public final void A00(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A03;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj != null) {
            if (th == obj) {
                return;
            }
            atomicReferenceFieldUpdater = A02;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 != null) {
                if (!(obj2 instanceof Throwable)) {
                    if (!(obj2 instanceof ArrayList)) {
                        throw C18P.A0d(obj2, "State is ", AnonymousClass001.A0k());
                    }
                    ((AbstractCollection) obj2).add(th);
                    return;
                } else {
                    if (th != obj2) {
                        ArrayList arrayListA0u = AnonymousClass001.A0u(4);
                        arrayListA0u.add(obj2);
                        arrayListA0u.add(th);
                        atomicReferenceFieldUpdater.set(this, arrayListA0u);
                        return;
                    }
                    return;
                }
            }
        }
        atomicReferenceFieldUpdater.set(this, th);
    }

    @Override // p000X.C4ZK
    public C42961ud AwI() {
        return this.A00;
    }

    @Override // p000X.C4ZK
    public boolean BV1() {
        return A03.get(this) == null;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Finishing[cancelling=");
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A03;
        sbA0k.append(AnonymousClass001.A1S(atomicReferenceFieldUpdater.get(this)));
        sbA0k.append(", completing=");
        sbA0k.append(AnonymousClass001.A1N(A01.get(this)));
        sbA0k.append(", rootCause=");
        sbA0k.append(atomicReferenceFieldUpdater.get(this));
        sbA0k.append(", exceptions=");
        sbA0k.append(A02.get(this));
        sbA0k.append(", list=");
        sbA0k.append(this.A00);
        return C18P.A0p(sbA0k);
    }
}
