package p000X;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.8D3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8D3 {
    public final Map A00 = new HashMap();

    public static WeakReference A00(C8D3 c8d3, InterfaceC55821RqH interfaceC55821RqH, C8F8 c8f8) {
        Map map = c8d3.A00;
        synchronized (map) {
            C8F9 c8f9 = (C8F9) map.get(c8f8);
            if (c8f9 != null) {
                List list = c8f9.A00;
                for (int i = 0; i < list.size(); i++) {
                    WeakReference weakReference = (WeakReference) list.get(i);
                    if (weakReference.get() == interfaceC55821RqH) {
                        return weakReference;
                    }
                }
            }
            return null;
        }
    }

    public void A01(C8DP c8dp, InterfaceC55820RqG interfaceC55820RqG) {
        if (!(interfaceC55820RqG != null)) {
            throw AnonymousClass001.A0L("Null event passed in");
        }
        Map map = this.A00;
        synchronized (map) {
            if (!map.containsKey(interfaceC55820RqG.BLR()) || ((C8F9) map.get(interfaceC55820RqG.BLR())).A00.isEmpty()) {
                return;
            }
            C1921093p c1921093pA02 = c8dp.A02();
            c1921093pA02.A00 = interfaceC55820RqG;
            C8F9 c8f9 = (C8F9) map.get(interfaceC55820RqG.BLR());
            List list = c8f9.A00;
            for (int i = 0; i < list.size(); i++) {
                WeakReference weakReference = (WeakReference) list.get(i);
                if (((InterfaceC55821RqH) weakReference.get()) == null) {
                    c8f9.A02(weakReference);
                }
            }
            c1921093pA02.A02 = c8f9.A00;
            c8dp.A03(c1921093pA02);
        }
    }

    public void A02(InterfaceC55821RqH interfaceC55821RqH, C8F8 c8f8) {
        AnonymousClass066.A06(AnonymousClass001.A1S(interfaceC55821RqH), "Null listener unregistered");
        Map map = this.A00;
        synchronized (map) {
            if (map.containsKey(c8f8)) {
                ((C8F9) map.get(c8f8)).A02(A00(this, interfaceC55821RqH, c8f8));
            }
        }
    }

    public boolean A03(C8F8 c8f8) {
        boolean z;
        Map map = this.A00;
        synchronized (map) {
            C8F9 c8f9 = (C8F9) map.get(c8f8);
            z = false;
            if (c8f9 != null && c8f9.A00.size() > 0) {
                z = true;
            }
        }
        return z;
    }
}
