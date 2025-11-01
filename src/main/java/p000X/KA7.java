package p000X;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class KA7 implements InterfaceC44258Ktf {
    public int A00;
    public final int A01;
    public final int A02;
    public final AtomicInteger A03;
    public final InterfaceC873444p[] A04;

    public KA7(int i, int i2) {
        this.A01 = i;
        this.A02 = i2;
        InterfaceC873444p[] interfaceC873444pArr = new InterfaceC873444p[i];
        for (int i3 = 0; i3 < i; i3++) {
            HandlerThread handlerThreadA08 = AbstractC93744aC.A08(AbstractC10760Rg.A0V("CollectionLayoutHandler_", i3), this.A02);
            handlerThreadA08.start();
            Looper looper = handlerThreadA08.getLooper();
            C24750yX.A0C(looper);
            interfaceC873444pArr[i3] = new HandlerC44511xU(looper);
        }
        this.A04 = interfaceC873444pArr;
        this.A03 = AbstractC36437HSs.A16();
        this.A00 = 2;
    }

    public final void A00(int i) {
        if (1 > i || i > this.A01) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(i, this.A01, "Active size cannot be 0 or greater than pool size. Active size: ", ", pool size: "));
        }
        this.A00 = i;
    }

    @Override // p000X.InterfaceC44258Ktf
    public InterfaceC873444p BBV() {
        return this.A04[(this.A03.getAndIncrement() & Integer.MAX_VALUE) % Math.min(this.A00, this.A01)];
    }

    public KA7() {
        this(5, 5);
    }
}
