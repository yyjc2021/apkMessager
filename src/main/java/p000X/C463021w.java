package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.21w */
/* loaded from: classes2.dex */
public final class C463021w implements C4DE {
    public final C463121x A00 = new C463121x();

    public final void A00() {
        this.A00.A00.getAndSet(0);
    }

    @Override // p000X.C4DE
    public Object ABX(AbstractC63672uT abstractC63672uT) {
        C24750yX.A0G(abstractC63672uT, 1);
        if (abstractC63672uT instanceof C22W) {
            Cka(((C22W) abstractC63672uT).A00);
            throw C0RU.createAndThrow();
        }
        if (abstractC63672uT instanceof C22X) {
            return ((C22X) abstractC63672uT).A00;
        }
        throw C18N.A16();
    }

    @Override // p000X.C4DE
    public void Cka(Object obj) {
        AtomicInteger atomicInteger = this.A00.A00;
        C24750yX.A0G(atomicInteger, 0);
        if (atomicInteger.get() == 0) {
            throw new IllegalStateException() { // from class: X.39m
            };
        }
        throw new C22U(this, obj);
    }
}
