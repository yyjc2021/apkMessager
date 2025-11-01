package p000X;

import android.app.Activity;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.8Ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175798Ik implements C8IQ {
    public final C175808Il A00;
    public final C8IQ A01;

    public C175798Ik(C8IQ c8iq) {
        C175808Il c175808Il = new C175808Il();
        this.A01 = c8iq;
        this.A00 = c175808Il;
    }

    public final void A00(Activity activity, C0U1 c0u1, Executor executor) {
        C24750yX.A0G(activity, 0);
        C24750yX.A0G(executor, 1);
        C24750yX.A0G(c0u1, 2);
        C175808Il c175808Il = this.A00;
        InterfaceC17500kW interfaceC17500kWDLr = this.A01.DLr(activity);
        C24750yX.A0G(interfaceC17500kWDLr, 2);
        ReentrantLock reentrantLock = c175808Il.A01;
        reentrantLock.lock();
        try {
            Map map = c175808Il.A00;
            if (map.get(c0u1) == null) {
                map.put(c0u1, AbstractC42681u7.A02(null, null, new C186478q6(interfaceC17500kWDLr, c0u1, null, 4), AbstractC42831uN.A02(AbstractC102594qe.A00(executor)), 3));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void A01(C0U1 c0u1) {
        C24750yX.A0G(c0u1, 0);
        C175808Il c175808Il = this.A00;
        ReentrantLock reentrantLock = c175808Il.A01;
        reentrantLock.lock();
        try {
            Map map = c175808Il.A00;
            InterfaceC880948m interfaceC880948m = (InterfaceC880948m) map.get(c0u1);
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            map.remove(c0u1);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000X.C8IQ
    public InterfaceC17500kW DLr(Activity activity) {
        return this.A01.DLr(activity);
    }
}
