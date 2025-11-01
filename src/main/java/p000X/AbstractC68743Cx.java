package p000X;

/* renamed from: X.3Cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC68743Cx {
    public C1D2 A00(AbstractC62992t9 future, C1D2 update) {
        C1D2 c1d2;
        if (!(this instanceof C679037r)) {
            return (C1D2) ((C679137s) this).A00.getAndSet(future, update);
        }
        synchronized (future) {
            boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
            c1d2 = future.listeners;
            if (c1d2 != update) {
                future.listeners = update;
            }
        }
        return c1d2;
    }

    public C1D1 A01(AbstractC62992t9 future, C1D1 update) {
        C1D1 c1d1;
        if (!(this instanceof C679037r)) {
            return (C1D1) ((C679137s) this).A04.getAndSet(future, update);
        }
        synchronized (future) {
            boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
            c1d1 = future.waiters;
            if (c1d1 != update) {
                future.waiters = update;
            }
        }
        return c1d1;
    }

    public void A02(C1D1 waiter, C1D1 newValue) {
        if (this instanceof C679037r) {
            waiter.next = newValue;
        } else {
            ((C679137s) this).A02.lazySet(waiter, newValue);
        }
    }

    public void A03(C1D1 waiter, Thread newValue) {
        if (this instanceof C679037r) {
            waiter.thread = newValue;
        } else {
            ((C679137s) this).A03.lazySet(waiter, newValue);
        }
    }

    public boolean A04(C1D2 future, C1D2 expect, AbstractC62992t9 update) {
        if (!(this instanceof C679037r)) {
            return AbstractC42711uA.A00(update, future, expect, ((C679137s) this).A00);
        }
        synchronized (update) {
            boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
            if (update.listeners != future) {
                return false;
            }
            update.listeners = expect;
            return true;
        }
    }

    public boolean A05(C1D1 future, C1D1 expect, AbstractC62992t9 update) {
        if (!(this instanceof C679037r)) {
            return AbstractC42711uA.A00(update, future, expect, ((C679137s) this).A04);
        }
        synchronized (update) {
            boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
            if (update.waiters != future) {
                return false;
            }
            update.waiters = expect;
            return true;
        }
    }

    public boolean A06(AbstractC62992t9 future, Object expect, Object update) {
        if (!(this instanceof C679037r)) {
            return AbstractC42711uA.A00(future, expect, update, ((C679137s) this).A01);
        }
        synchronized (future) {
            boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
            if (future.value != expect) {
                return false;
            }
            future.value = update;
            return true;
        }
    }
}
