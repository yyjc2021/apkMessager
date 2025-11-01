package p000X;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.CxS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27556CxS {
    public long A00;
    public C0M4 A01;
    public InterfaceC30112E8y A02;
    public AnonymousClass451 A03;
    public AtomicBoolean A04;
    public AtomicReference A05;
    public AtomicReference A06;
    public AtomicReference A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public static void A00(C27556CxS c27556CxS, Object obj) {
        AtomicReference atomicReference = c27556CxS.A07;
        Future future = (Future) atomicReference.getAndSet(null);
        C27527Cwj c27527Cwj = (C27527Cwj) c27556CxS.A06.get();
        AbstractC22356AkH.A1W(future);
        ((Executor) c27556CxS.A01.get()).execute(new RunnableC28836DhZ(c27527Cwj, c27556CxS, obj));
        atomicReference.set(c27556CxS.A03.schedule(new CallableC28911Dim(c27556CxS, obj), TimeUnit.MILLISECONDS, c27556CxS.A00));
    }

    public void A01(Object obj) {
        Object andSet = this.A05.getAndSet(obj);
        if (andSet != null) {
            if (obj != null) {
            }
            A00(this, obj);
        } else if (obj == null) {
            return;
        }
        if (obj.equals(andSet)) {
            return;
        }
        A00(this, obj);
    }
}
