package p000X;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: X.3hY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C76853hY extends C42841uO {
    public static final /* synthetic */ AtomicIntegerFieldUpdater A00 = AtomicIntegerFieldUpdater.newUpdater(C76853hY.class, "_decision$volatile");
    public volatile /* synthetic */ int _decision$volatile;

    @Override // p000X.C42841uO, p000X.AbstractC879847y
    public void A0L(Object obj) {
        A0Y(obj);
    }

    @Override // p000X.C42841uO, p000X.AbstractC63412tu
    public void A0Y(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = A00;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 1) {
                    throw AnonymousClass001.A0P(AnonymousClass000.A00(167));
                }
                InterfaceC09350Kg interfaceC09350KgA02 = C0AV.A02(((C42841uO) this).A00);
                if (obj instanceof C42821uL) {
                    obj = C0AX.A00(((C42821uL) obj).A00);
                }
                AbstractC42741uD.A00(obj, interfaceC09350KgA02);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
