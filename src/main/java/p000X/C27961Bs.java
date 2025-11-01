package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

@Deprecated
/* renamed from: X.1Bs */
/* loaded from: classes2.dex */
public final class C27961Bs {
    public boolean A02;
    public final C0M4 A03 = new C271818c(16424);
    public final C0M4 A05 = new C271818c(65750);
    public final C0M4 A04 = new C271818c(65727);
    public final Object A06 = new Object();
    public final Object A07 = new Object();
    public final WeakHashMap A08 = new WeakHashMap();
    public final WeakHashMap A09 = new WeakHashMap();
    public Handler A00 = new Handler(Looper.getMainLooper(), new C63102tK(this, 1));
    public List A01 = new ArrayList();

    public static void A00(C27961Bs c27961Bs) {
        boolean zA03;
        boolean z;
        ((C1CI) c27961Bs.A03.get()).A01();
        synchronized (c27961Bs.A06) {
            zA03 = c27961Bs.A03();
            if (zA03 != c27961Bs.A02) {
                c27961Bs.A02 = zA03;
                z = true;
            } else {
                zA03 = false;
                z = false;
            }
        }
        if (z) {
            List list = c27961Bs.A01;
            list.clear();
            synchronized (c27961Bs.A07) {
                Iterator it = c27961Bs.A09.keySet().iterator();
                while (it.hasNext()) {
                    list.add((InterfaceC89054Dg) it.next());
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((InterfaceC89054Dg) it2.next()).Cd1(zA03);
            }
            list.clear();
        }
    }

    public static void A01(C27961Bs c27961Bs) {
        synchronized (c27961Bs.A06) {
            if (c27961Bs.A03() != c27961Bs.A02) {
                c27961Bs.A00.sendEmptyMessageDelayed(0, 100L);
            }
        }
    }

    public void A02(InterfaceC89054Dg interfaceC89054Dg) {
        synchronized (this.A07) {
            this.A09.put(interfaceC89054Dg, true);
        }
        interfaceC89054Dg.Cd1(A03());
    }

    public boolean A03() {
        boolean z;
        synchronized (this.A06) {
            z = !this.A08.isEmpty();
        }
        return z;
    }
}
