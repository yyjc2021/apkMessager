package p000X;

import android.os.Process;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Hd6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class CallableC36776Hd6 implements Callable {

    /* renamed from: $t */
    public final int f2176$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public CallableC36776Hd6(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f2176$t = i;
        this.A00 = obj2;
        this.A04 = obj3;
        this.A01 = obj;
        this.A03 = obj4;
        this.A02 = obj5;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012d  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() throws ExecutionException, InterruptedException {
        boolean z;
        RunnableFuture runnableFuture;
        C36651Hb0 c36651Hb0;
        switch (this.f2176$t) {
            case 0:
                Future future = (Future) this.A01;
                Future future2 = (Future) this.A02;
                Future future3 = (Future) this.A03;
                Map map = (Map) this.A04;
                AnonymousClass540 anonymousClass540 = C5LL.A02;
                InterfaceC162197iL anonymousClass541 = anonymousClass540;
                List list = (List) future.get();
                C2CD c2cd = (C2CD) future2.get();
                C2CD c2cd2 = (C2CD) future3.get();
                if (list != null) {
                    z = list.isEmpty() ? false : true;
                }
                boolean zA1S = AnonymousClass001.A1S(c2cd2);
                boolean z2 = c2cd != null;
                if (zA1S) {
                    anonymousClass541 = C53Y.A01(c2cd2);
                }
                if (z) {
                    InterfaceC162197iL[] interfaceC162197iLArr = new InterfaceC162197iL[list.size()];
                    for (int i = 0; i < list.size(); i++) {
                        C2CD c2cd3 = (C2CD) list.get(i);
                        interfaceC162197iLArr[i] = c2cd3 != null ? new C53Z(EnumC49242Fa.FULL_FETCH, c2cd3, map) : anonymousClass540;
                    }
                    anonymousClass541 = new AnonymousClass541(interfaceC162197iLArr);
                }
                if (z2) {
                    return (z || zA1S) ? C5LL.A04(C53Y.A01(c2cd), anonymousClass541, map) : anonymousClass541;
                }
                return anonymousClass541;
            case 1:
                Object obj = ((Future) this.A04).get();
                if (obj != null) {
                    ((AbstractC41776JnM) this.A01).A03 = obj;
                }
                Object obj2 = ((Future) this.A03).get();
                if (obj2 != null) {
                    ((AbstractC41776JnM) this.A01).A02 = obj2;
                }
                List list2 = (List) ((Future) this.A02).get();
                if (list2 != null) {
                    AbstractC41776JnM abstractC41776JnM = (AbstractC41776JnM) this.A01;
                    Object[] array = list2.toArray(new C2CD[list2.size()]);
                    if (array != null) {
                        boolean z3 = array.length > 0;
                        C0CO.A05(z3, "No requests specified!");
                        abstractC41776JnM.A05 = array;
                    }
                }
                AbstractC41776JnM abstractC41776JnM2 = (AbstractC41776JnM) this.A01;
                abstractC41776JnM2.A00 = new HzD(abstractC41776JnM2.A00, 1);
                return abstractC41776JnM2;
            default:
                InterfaceC44130Kra interfaceC44130Kra = (InterfaceC44130Kra) this.A02;
                InterfaceC44333Kut interfaceC44333Kut = (InterfaceC44333Kut) this.A03;
                Object obj3 = this.A00;
                List list3 = (List) this.A04;
                C42643KFm c42643KFm = (C42643KFm) interfaceC44130Kra;
                C36648Hax c36648Hax = (C36648Hax) obj3;
                C36772Hd2 c36772Hd2 = c42643KFm.A01;
                C36626Hab c36626Hab = new C36626Hab(interfaceC44333Kut, c42643KFm.A00);
                synchronized (c36772Hd2) {
                    runnableFuture = c36772Hd2.A01;
                    c36651Hb0 = c36772Hd2.A00;
                }
                if (c36651Hb0 == null) {
                    if (runnableFuture == null) {
                        throw AnonymousClass001.A0P("The future task is null but there is no computed result");
                    }
                    AtomicInteger atomicInteger = c36772Hd2.A02;
                    if (atomicInteger.compareAndSet(-1, Process.myTid())) {
                        runnableFuture.run();
                    }
                    c36651Hb0 = (C36651Hb0) C2IO.A00(runnableFuture, atomicInteger.get());
                    synchronized (c36772Hd2) {
                        c36772Hd2.A00 = c36651Hb0;
                        c36772Hd2.A01 = null;
                    }
                }
                C36652Hb1 c36652Hb1A00 = AbstractC36649Hay.A00(c36626Hab, c36648Hax != null ? c36648Hax.A00 : null, c36651Hb0, C36704Hbr.A00, list3);
                C36648Hax c36648Hax2 = new C36648Hax(c36652Hb1A00, c36651Hb0);
                return new C36652Hb1(c36648Hax2.A00.A00, c36648Hax2, c36652Hb1A00.A02);
        }
    }
}
