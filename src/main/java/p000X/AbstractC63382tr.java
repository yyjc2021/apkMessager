package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.2tr */
/* loaded from: classes2.dex */
public abstract class AbstractC63382tr extends AbstractC24390xg implements C17K {
    public static final C42521tq Key = new C0LU() { // from class: X.1tq
        public C42521tq() {
            C0AP c0ap = C17K.A00;
            new C62822sq(0);
        }
    };

    public AbstractC63382tr() {
        super(C17K.A00);
    }

    public abstract void dispatch(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable);

    public void dispatchYield(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        dispatch(interfaceC09530Lf, runnable);
    }

    @Override // p000X.AbstractC24390xg, p000X.C0LZ, p000X.InterfaceC09530Lf
    public C0LZ get(C0LO c0lo) {
        C0LZ c0lz;
        C24750yX.A0G(c0lo, 1);
        if (c0lo instanceof C0LU) {
            C0LU c0lu = (C0LU) c0lo;
            C0LO key = getKey();
            C24750yX.A0G(key, 0);
            if ((key == c0lu || c0lu.A00 == key) && (c0lz = (C0LZ) c0lu.A01.invoke(this)) != null) {
                return c0lz;
            }
        } else if (C17K.A00 == c0lo) {
            return this;
        }
        return null;
    }

    @Override // p000X.C17K
    public final InterfaceC09350Kg interceptContinuation(InterfaceC09350Kg interfaceC09350Kg) {
        return new C42731uC(interfaceC09350Kg, this);
    }

    public boolean isDispatchNeeded(InterfaceC09530Lf interfaceC09530Lf) {
        return true;
    }

    public AbstractC63382tr limitedParallelism(int i, String str) {
        if (i >= 1) {
            return new C78373kY(str, this, i);
        }
        C8RW.A01(i);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC24390xg, p000X.C0LZ, p000X.InterfaceC09530Lf
    public InterfaceC09530Lf minusKey(C0LO c0lo) {
        InterfaceC09530Lf interfaceC09530Lf = this;
        C24750yX.A0G(c0lo, 1);
        if (!(c0lo instanceof C0LU)) {
            if (C17K.A00 == c0lo) {
                interfaceC09530Lf = C0AR.A00;
            }
            return interfaceC09530Lf;
        }
        C0LU c0lu = (C0LU) c0lo;
        C0LO key = getKey();
        C24750yX.A0G(key, 0);
        if ((key == c0lu || c0lu.A00 == key) && c0lu.A01.invoke(this) != null) {
            interfaceC09530Lf = C0AR.A00;
        }
        return interfaceC09530Lf;
    }

    @Override // p000X.C17K
    public final void releaseInterceptedContinuation(InterfaceC09350Kg interfaceC09350Kg) {
        C42811uK c42811uK;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C42731uC.A04;
        while (atomicReferenceFieldUpdater.get(interfaceC09350Kg) == AbstractC42741uD.A00) {
        }
        Object obj = atomicReferenceFieldUpdater.get(interfaceC09350Kg);
        if (!(obj instanceof C42811uK) || (c42811uK = (C42811uK) obj) == null) {
            return;
        }
        c42811uK.A0H();
    }

    public String toString() {
        return AbstractC10760Rg.A0b(AnonymousClass001.A0X(this), Integer.toHexString(System.identityHashCode(this)), '@');
    }
}
