package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.61v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1281761v {
    public List A00;
    public Object A01;
    public final C4CM A02 = AbstractC29461Jl.A02();
    public final AtomicInteger A03 = new AtomicInteger(0);

    public static void A00(InterfaceC163837l8 interfaceC163837l8, C1281761v c1281761v, Object obj) {
        List arrayList = c1281761v.A00;
        if (interfaceC163837l8 == null) {
            if (arrayList != null) {
                arrayList.clear();
                return;
            }
            return;
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
            c1281761v.A00 = arrayList;
        }
        arrayList.add(interfaceC163837l8);
        synchronized (c1281761v) {
            Object obj2 = c1281761v.A01;
            if (obj2 == null || obj2 == obj) {
                return;
            }
            C1279160u.A00();
            try {
                interfaceC163837l8.ClC(obj2);
            } finally {
                C1279160u.A00();
            }
        }
    }

    public static void A01(C1281761v c1281761v, Object obj, int i) {
        int i2 = c1281761v.A03.get();
        synchronized (c1281761v) {
            if (i2 != i) {
                return;
            }
            c1281761v.A01 = obj;
            List list = c1281761v.A00;
            if (list == null || list.isEmpty()) {
                return;
            }
            Iterator it = new ArrayList(c1281761v.A00).iterator();
            while (it.hasNext()) {
                InterfaceC163837l8 interfaceC163837l8 = (InterfaceC163837l8) it.next();
                if (interfaceC163837l8 != null) {
                    C1279160u.A00();
                    try {
                        interfaceC163837l8.ClC(obj);
                    } finally {
                        C1279160u.A00();
                    }
                }
            }
        }
    }

    @NeverInline
    public synchronized Object A02() {
        return this.A01;
    }

    public void A03() {
        synchronized (this) {
            this.A01 = null;
        }
        A04();
    }

    public void A04() {
        C4CM c4cm = this.A02;
        if (!c4cm.BZf()) {
            c4cm.Chr(new Runnable() { // from class: X.86t
                public static final String __redex_internal_original_name = "DataSynchronizer$3";

                @Override // java.lang.Runnable
                public void run() {
                    List list = this.A00.A00;
                    if (list != null) {
                        list.clear();
                    }
                }
            }, "DataSynchronizer_removeAllDataObserver");
            return;
        }
        List list = this.A00;
        if (list != null) {
            list.clear();
        }
    }

    @NeverInline
    public synchronized void A05() {
        this.A01 = null;
    }

    public void A06(final InterfaceC163837l8 interfaceC163837l8) {
        C4CM c4cm = this.A02;
        if (!c4cm.BZf()) {
            c4cm.Chr(new Runnable() { // from class: X.6er
                public static final String __redex_internal_original_name = "DataSynchronizer$2";

                @Override // java.lang.Runnable
                public void run() {
                    C1281761v c1281761v = this;
                    InterfaceC163837l8 interfaceC163837l82 = interfaceC163837l8;
                    List list = c1281761v.A00;
                    if (list != null) {
                        if (interfaceC163837l82 == null) {
                            list.clear();
                        } else {
                            list.remove(interfaceC163837l82);
                        }
                    }
                }
            }, "DataSynchronizer_removeDataObserver");
            return;
        }
        List list = this.A00;
        if (list != null) {
            if (interfaceC163837l8 == null) {
                list.clear();
            } else {
                list.remove(interfaceC163837l8);
            }
        }
    }

    public void A07(final InterfaceC163837l8 interfaceC163837l8) {
        final Object obj;
        synchronized (this) {
            obj = this.A01;
        }
        if (interfaceC163837l8 != null) {
            C1279160u.A00();
            try {
                interfaceC163837l8.ClG(obj);
            } finally {
                C1279160u.A00();
            }
        }
        C4CM c4cm = this.A02;
        if (c4cm.BZf()) {
            A00(interfaceC163837l8, this, obj);
        } else {
            c4cm.Chr(new Runnable() { // from class: X.6Bu
                public static final String __redex_internal_original_name = "DataSynchronizer$1";

                @Override // java.lang.Runnable
                public void run() {
                    C1281761v.A00(interfaceC163837l8, this, obj);
                }
            }, "DataSynchronizer_setDataObserver");
        }
    }

    public void A08(Object obj) {
        int iIncrementAndGet = this.A03.incrementAndGet();
        C4CM c4cm = this.A02;
        if (c4cm.BZf()) {
            A01(this, obj, iIncrementAndGet);
        } else {
            c4cm.Chr(new RunnableC59702Tvo(this, obj, iIncrementAndGet), "DataSynchronizer_sendNewResult");
        }
    }

    @NeverInline
    public synchronized void A09(Object obj) {
        if (this.A01 == obj) {
            A05();
        }
    }
}
