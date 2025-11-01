package p000X;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function3;

/* renamed from: X.1uX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42911uX extends C4GC implements C48M {
    public static final /* synthetic */ AtomicReferenceFieldUpdater A01 = AtomicReferenceFieldUpdater.newUpdater(C42911uX.class, Object.class, "owner$volatile");
    public final Function3 A00;
    public volatile /* synthetic */ Object owner$volatile;

    public C42911uX() {
        super(1);
        this.owner$volatile = AbstractC42941ua.A00;
        this.A00 = new C74293as(this, 1);
    }

    @Override // p000X.C48M
    public boolean BYt() {
        return Math.max(C4GC.A02.get(this), 0) == 0;
    }

    @Override // p000X.C48M
    public Object Bej(InterfaceC09350Kg interfaceC09350Kg) {
        if (!DG7()) {
            C42811uK c42811uKA00 = AbstractC43171uy.A00(C0AV.A02(interfaceC09350Kg));
            try {
                A01(new C65162xG(c42811uKA00, this));
                Object objA0F = c42811uKA00.A0F();
                C0AY c0ay = C0AY.A02;
                if (objA0F != c0ay) {
                    objA0F = C0Es.A00;
                }
                if (objA0F == c0ay) {
                    return objA0F;
                }
            } catch (Throwable th) {
                c42811uKA00.A0I();
                throw th;
            }
        }
        return C0Es.A00;
    }

    @Override // p000X.C48M
    public boolean DG7() {
        int i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C4GC.A02;
            int i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = super.A00;
            if (i2 > i3) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i > i3) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i3));
            } else {
                if (i2 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    A01.set(this, null);
                    return true;
                }
            }
        }
    }

    @Override // p000X.C48M
    public void DGa(Object obj) {
        while (BYt()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A01;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C0AO c0ao = AbstractC42941ua.A00;
            if (obj2 != c0ao) {
                if (obj2 != obj && obj != null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("This mutex is locked by ");
                    sbA0k.append(obj2);
                    sbA0k.append(", but ");
                    sbA0k.append(obj);
                    throw AnonymousClass001.A0Q(" is expected", sbA0k);
                }
                if (AbstractC42711uA.A00(this, obj2, c0ao, atomicReferenceFieldUpdater)) {
                    release();
                    return;
                }
            }
        }
        throw AnonymousClass001.A0P("This mutex is not locked");
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AnonymousClass001.A1C(this, "Mutex@", sbA0k);
        sbA0k.append("[isLocked=");
        sbA0k.append(BYt());
        sbA0k.append(",owner=");
        sbA0k.append(A01.get(this));
        return C18P.A0p(sbA0k);
    }
}
