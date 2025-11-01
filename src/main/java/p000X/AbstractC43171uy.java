package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.1uy */
/* loaded from: classes2.dex */
public abstract class AbstractC43171uy {
    public static final C42811uK A00(InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        if (interfaceC09350Kg instanceof C42731uC) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C42731uC.A04;
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(interfaceC09350Kg);
                if (obj == null) {
                    atomicReferenceFieldUpdater.set(interfaceC09350Kg, AbstractC42741uD.A00);
                    break;
                }
                if (obj instanceof C42811uK) {
                    if (AbstractC42711uA.A00(interfaceC09350Kg, obj, AbstractC42741uD.A00, atomicReferenceFieldUpdater)) {
                        C42811uK c42811uK = (C42811uK) obj;
                        if (c42811uK != null) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C42811uK.A04;
                            Object obj2 = atomicReferenceFieldUpdater2.get(c42811uK);
                            if (!(obj2 instanceof C43291vI) || ((C43291vI) obj2).A00 == null) {
                                C42811uK.A02.set(c42811uK, 536870911);
                                atomicReferenceFieldUpdater2.set(c42811uK, C42881uU.A00);
                                return c42811uK;
                            }
                            c42811uK.A0H();
                        }
                    }
                } else if (obj != AbstractC42741uD.A00 && !(obj instanceof Throwable)) {
                    throw C18P.A0d(obj, "Inconsistent state ", AnonymousClass001.A0k());
                }
            }
            i = 2;
        } else {
            i = 1;
        }
        return new C42811uK(i, interfaceC09350Kg);
    }

    public static final void A01(InterfaceC76783hN interfaceC76783hN, InterfaceC89104Dm interfaceC89104Dm) {
        if (!(interfaceC89104Dm instanceof C42811uK)) {
            throw AnonymousClass001.A0q("third-party implementation of CancellableContinuation is not supported");
        }
        C42811uK.A04(interfaceC76783hN, (C42811uK) interfaceC89104Dm);
    }

    public static final void A02(InterfaceC89104Dm interfaceC89104Dm, InterfaceC76093eU interfaceC76093eU) {
        A01(new InterfaceC76783hN(interfaceC76093eU) { // from class: X.2CC
            public final InterfaceC76093eU A00;

            public C2CC(InterfaceC76093eU interfaceC76093eU2) {
                this.A00 = interfaceC76093eU2;
            }

            @Override // p000X.InterfaceC76783hN
            public void BUl(Throwable th) {
                this.A00.dispose();
            }

            public String toString() {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("DisposeOnCancel[");
                sbA0k.append(this.A00);
                return C18P.A0p(sbA0k);
            }
        }, interfaceC89104Dm);
    }
}
