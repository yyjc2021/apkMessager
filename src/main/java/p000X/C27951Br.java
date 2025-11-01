package p000X;

import android.view.View;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1Br */
/* loaded from: classes2.dex */
public final class C27951Br {
    public final C0M4 A00 = new C271818c(65944);
    public final C0M4 A01 = new C271818c(65727);

    @Deprecated
    public void A00() {
        WeakHashMap weakHashMap;
        final C27961Bs c27961Bs = (C27961Bs) this.A00.get();
        C18O.A12(c27961Bs.A03);
        final Semaphore semaphore = new Semaphore(0);
        InterfaceC89054Dg interfaceC89054Dg = new InterfaceC89054Dg() { // from class: X.3Pd
            @Override // p000X.InterfaceC89054Dg
            public void Cd1(boolean z) {
                if (z) {
                    return;
                }
                semaphore.release();
            }
        };
        try {
            System.currentTimeMillis();
            c27961Bs.A02(interfaceC89054Dg);
            if (!semaphore.tryAcquire(10000L, TimeUnit.MILLISECONDS)) {
                long jA0E = C18P.A0E(c27961Bs.A05);
                WeakHashMap weakHashMap2 = new WeakHashMap();
                Object obj = c27961Bs.A06;
                synchronized (obj) {
                    try {
                        weakHashMap = c27961Bs.A08;
                        weakHashMap2.putAll(weakHashMap);
                    } finally {
                    }
                }
                Iterator itA10 = AnonymousClass001.A10(weakHashMap2);
                LinkedList linkedListA11 = null;
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    if (jA0E - AnonymousClass001.A07(entryA13.getValue()) >= 60000) {
                        if (linkedListA11 == null) {
                            linkedListA11 = C18N.A11();
                        }
                        linkedListA11.add(entryA13.getKey());
                        C18N.A0I(c27961Bs.A04).DBI("DefaultUserInteractionController", AbstractC10760Rg.A0k(AnonymousClass000.A00(56), AnonymousClass001.A0Y(entryA13.getKey()), " may not have ended it's user interaction event"));
                    }
                }
                if (linkedListA11 != null) {
                    synchronized (obj) {
                        try {
                            Iterator it = linkedListA11.iterator();
                            while (it.hasNext()) {
                                weakHashMap.remove((View) it.next());
                            }
                            weakHashMap.size();
                        } finally {
                        }
                    }
                    C27961Bs.A01(c27961Bs);
                }
            }
            System.currentTimeMillis();
            synchronized (c27961Bs.A07) {
                try {
                    c27961Bs.A09.remove(interfaceC89054Dg);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e) {
            C18960nH.A05(C27961Bs.class, "Exception when the user interaction to be finished.", e);
        }
    }

    public void A01(View view) {
        if (view == null) {
            C18N.A0I(this.A01).DBI("BusySignalHandlerMigrationHelper", "Null key is always considered same with other null key, which is highly not recommended.");
        }
        C27961Bs c27961Bs = (C27961Bs) this.A00.get();
        ((C1CI) c27961Bs.A03.get()).A01();
        synchronized (c27961Bs.A06) {
            WeakHashMap weakHashMap = c27961Bs.A08;
            weakHashMap.remove(view);
            weakHashMap.size();
        }
        C27961Bs.A01(c27961Bs);
    }

    public void A02(View view, Integer num) {
        if (view == null) {
            C18N.A0I(this.A01).DBI("BusySignalHandlerMigrationHelper", AbstractC10760Rg.A0Z("Null key is always considered same with other null key, which is highly not recommended. signalType = ", 5 - num.intValue() != 0 ? "MAP_CAMERA_MOVE" : "SCROLLING"));
        }
        C27961Bs c27961Bs = (C27961Bs) this.A00.get();
        ((C1CI) c27961Bs.A03.get()).A01();
        synchronized (c27961Bs.A06) {
            WeakHashMap weakHashMap = c27961Bs.A08;
            weakHashMap.put(view, Long.valueOf(C18P.A0E(c27961Bs.A05)));
            weakHashMap.size();
        }
        C1BN.A0B();
        C27961Bs.A00(c27961Bs);
    }
}
