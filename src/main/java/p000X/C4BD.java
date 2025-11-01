package p000X;

import android.os.Process;
import com.facebook.litho.ComponentsSystrace;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4BD, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4BD {
    public final RunnableFuture A00;
    public final AtomicInteger A01;
    public final AtomicInteger A02;
    public final AtomicInteger A03 = new AtomicInteger(-1);
    public final boolean A04;
    public final int A05;
    public volatile Object A06;
    public volatile Object A07;
    public volatile boolean A08;

    public C4BD(int i, boolean z) {
        this.A05 = i;
        this.A04 = z;
        this.A01 = z ? new AtomicInteger(0) : new AtomicInteger(2);
        this.A02 = new AtomicInteger(0);
        this.A00 = AbstractC29681Kj.A00("TreeFuture_calculateResult", new FutureTask(new Callable() { // from class: X.2u0
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                C2G6 c2g6;
                C4BD c4bd = this.A00;
                synchronized (c4bd) {
                    if (c4bd.A08) {
                        Integer num = C0RG.A0N;
                        C24750yX.A0G(num, 1);
                        c2g6 = new C2G6(null, num, 4);
                    } else {
                        AbstractC465923f.A00("Litho.TreeFuture.Run", new C22373AkZ(c4bd.A05(), 16), c4bd.A02());
                        InterfaceC88704Bn interfaceC88704BnA03 = c4bd.A03();
                        synchronized (c4bd) {
                            if (c4bd.A08) {
                                Integer num2 = C0RG.A0N;
                                C24750yX.A0G(num2, 1);
                                c2g6 = new C2G6(null, num2, 4);
                            } else {
                                c2g6 = new C2G6(interfaceC88704BnA03, C0RG.A00, 8);
                            }
                        }
                    }
                }
                return c2g6;
            }
        }));
    }

    @NeverInline
    public static final void A01(C4BD c4bd, String str) {
        String strA0x = AbstractC10760Rg.A0x("<cls>", AnonymousClass001.A0Y(c4bd), "</cls>.", str);
        C24750yX.A0G(strA0x, 0);
        C4Lt c4LtABL = ComponentsSystrace.A00.ABL(strA0x);
        c4LtABL.A9U("runningThreadId", c4bd.A03.get());
        c4LtABL.flush();
    }

    public int A02() {
        return this.A05;
    }

    public abstract InterfaceC88704Bn A03();

    public abstract InterfaceC88704Bn A04(InterfaceC88704Bn interfaceC88704Bn);

    public abstract String A05();

    public final synchronized void A06() {
        if (!this.A08) {
            this.A07 = null;
            this.A06 = null;
            this.A08 = true;
        }
    }

    public abstract boolean A07(C4BD c4bd);

    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A08(boolean z) {
        boolean z2;
        AtomicInteger atomicInteger;
        int i;
        if (z && this.A04 && !AbstractC42311tU.A01() && ((i = (atomicInteger = this.A01).get()) == 1 || (i == 0 && !atomicInteger.compareAndSet(0, 2) && atomicInteger.get() != 2))) {
            return false;
        }
        int i2 = this.A03.get();
        if (this.A00.isDone() || i2 == -1) {
            z2 = false;
        } else {
            z2 = true;
            if (i2 == Process.myTid()) {
            }
        }
        if (this.A04 && z2 && AbstractC42311tU.A01()) {
            AtomicInteger atomicInteger2 = this.A01;
            if (atomicInteger2.get() == 0) {
                atomicInteger2.compareAndSet(0, 1);
            }
        }
        this.A02.incrementAndGet();
        return true;
    }
}
