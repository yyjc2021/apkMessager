package p000X;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: X.4rN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C102954rN {
    public static final /* synthetic */ AtomicIntegerFieldUpdater A01 = AtomicIntegerFieldUpdater.newUpdater(C102954rN.class, "_size$volatile");
    public InterfaceC75503dA[] A00;
    public volatile /* synthetic */ int _size$volatile;

    public static int A00(InterfaceC75503dA[] interfaceC75503dAArr, int i, int i2) {
        InterfaceC75503dA interfaceC75503dA = interfaceC75503dAArr[i];
        C24750yX.A0F(interfaceC75503dA);
        InterfaceC75503dA interfaceC75503dA2 = interfaceC75503dAArr[i2];
        C24750yX.A0F(interfaceC75503dA2);
        return ((Comparable) interfaceC75503dA).compareTo(interfaceC75503dA2);
    }

    private final void A01(int i, int i2) {
        InterfaceC75503dA[] interfaceC75503dAArr = this.A00;
        C24750yX.A0F(interfaceC75503dAArr);
        InterfaceC75503dA interfaceC75503dA = interfaceC75503dAArr[i2];
        C24750yX.A0F(interfaceC75503dA);
        InterfaceC75503dA interfaceC75503dA2 = interfaceC75503dAArr[i];
        C24750yX.A0F(interfaceC75503dA2);
        interfaceC75503dAArr[i] = interfaceC75503dA;
        interfaceC75503dAArr[i2] = interfaceC75503dA2;
        ((AbstractRunnableC64402vu) interfaceC75503dA).A00 = i;
        ((AbstractRunnableC64402vu) interfaceC75503dA2).A00 = i2;
    }

    public static final void A02(C102954rN c102954rN, int i) {
        while (i > 0) {
            InterfaceC75503dA[] interfaceC75503dAArr = c102954rN.A00;
            C24750yX.A0F(interfaceC75503dAArr);
            int i2 = (i - 1) / 2;
            if (A00(interfaceC75503dAArr, i2, i) <= 0) {
                return;
            }
            c102954rN.A01(i, i2);
            i = i2;
        }
    }

    public final InterfaceC75503dA A03(int i) {
        InterfaceC75503dA[] interfaceC75503dAArr = this.A00;
        C24750yX.A0F(interfaceC75503dAArr);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = A01;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            A01(i, atomicIntegerFieldUpdater.get(this));
            int i2 = (i - 1) / 2;
            if (i <= 0 || A00(interfaceC75503dAArr, i, i2) >= 0) {
                while (true) {
                    int i3 = (i * 2) + 1;
                    if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                    }
                    InterfaceC75503dA[] interfaceC75503dAArr2 = this.A00;
                    C24750yX.A0F(interfaceC75503dAArr2);
                    if (i3 + 1 < atomicIntegerFieldUpdater.get(this) && A00(interfaceC75503dAArr2, i3 + 1, i3) < 0) {
                        i3++;
                    }
                    if (A00(interfaceC75503dAArr2, i, i3) <= 0) {
                        break;
                    }
                    A01(i, i3);
                    i = i3;
                }
            } else {
                A01(i, i2);
                A02(this, i2);
            }
        }
        InterfaceC75503dA interfaceC75503dA = interfaceC75503dAArr[atomicIntegerFieldUpdater.get(this)];
        C24750yX.A0F(interfaceC75503dA);
        AbstractRunnableC64402vu abstractRunnableC64402vu = (AbstractRunnableC64402vu) interfaceC75503dA;
        if (abstractRunnableC64402vu._heap == C4rO.A01) {
            throw AbstractC93744aC.A0V();
        }
        abstractRunnableC64402vu._heap = null;
        abstractRunnableC64402vu.A00 = -1;
        interfaceC75503dAArr[atomicIntegerFieldUpdater.get(this)] = null;
        return interfaceC75503dA;
    }
}
