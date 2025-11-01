package p000X;

import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* loaded from: classes9.dex */
public abstract class O9I implements Runnable {
    public static final String __redex_internal_original_name = "zaav";
    public final /* synthetic */ C49882O2j A00;

    public /* synthetic */ O9I(C49882O2j c49882O2j) {
        this.A00 = c49882O2j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Set setA0y;
        C49882O2j c49882O2j = this.A00;
        Lock lock = c49882O2j.A0C;
        lock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    if (this instanceof M8W) {
                        M8W m8w = (M8W) this;
                        C49882O2j c49882O2j2 = m8w.A01;
                        M8F m8f = c49882O2j2.A05.A05;
                        C34951f2 c34951f2 = c49882O2j2.A06;
                        if (c34951f2 == null) {
                            setA0y = Collections.emptySet();
                        } else {
                            setA0y = C18N.A0y(c34951f2.A04);
                            Map map = c34951f2.A03;
                            Iterator itA0v = C18O.A0v(map);
                            while (itA0v.hasNext()) {
                                C33511cA c33511cA = (C33511cA) itA0v.next();
                                if (!c49882O2j2.A05.A0A.containsKey(c33511cA.A01)) {
                                    map.get(c33511cA);
                                    throw AnonymousClass001.A0R("zaa");
                                }
                            }
                        }
                        m8f.A0J = setA0y;
                        ArrayList arrayList = m8w.A00;
                        int size = arrayList.size();
                        for (int i = 0; i < size; i++) {
                            ((InterfaceC880048b) arrayList.get(i)).B9V(c49882O2j2.A07, m8f.A0J);
                        }
                    } else {
                        M8V m8v = (M8V) this;
                        C49882O2j c49882O2j3 = m8v.A01;
                        C33711cW c33711cW = new C33711cW(c49882O2j3.A03);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        Map map2 = m8v.A00;
                        Iterator itA0v2 = C18O.A0v(map2);
                        while (itA0v2.hasNext()) {
                            Object next = itA0v2.next();
                            if (((C49888O2p) map2.get(next)).A02) {
                                arrayListA0t2.add(next);
                            } else {
                                arrayListA0t.add(next);
                            }
                        }
                        int i2 = 0;
                        int iA00 = -1;
                        if (arrayListA0t.isEmpty()) {
                            int size2 = arrayListA0t2.size();
                            while (i2 < size2) {
                                iA00 = c33711cW.A00(c49882O2j3.A01, (InterfaceC880048b) arrayListA0t2.get(i2));
                                i2++;
                                if (iA00 == 0) {
                                    if (c49882O2j3.A0E && (obj = c49882O2j3.A08) != null) {
                                        C4LL c4ll = (C4LL) obj;
                                        c4ll.A08 = new C72473Un(c4ll);
                                        C4LL.A00(null, c4ll, 2);
                                    }
                                    Iterator itA0v3 = C18O.A0v(map2);
                                    while (itA0v3.hasNext()) {
                                        InterfaceC880048b interfaceC880048b = (InterfaceC880048b) itA0v3.next();
                                        C4ES c4es = (C4ES) map2.get(interfaceC880048b);
                                        if (c33711cW.A00(c49882O2j3.A01, interfaceC880048b) != 0) {
                                            C18N.A1C(c49882O2j3.A05.A06, new M8Y(c49882O2j3, c4es), 1);
                                        } else {
                                            C4LL c4ll2 = (C4LL) interfaceC880048b;
                                            if (c4es == null) {
                                                C1ZW.A03(c4es, "Connection progress callbacks cannot be null.");
                                                throw C0RU.createAndThrow();
                                            }
                                            c4ll2.A08 = c4es;
                                            C4LL.A00(null, c4ll2, 2);
                                        }
                                    }
                                }
                            }
                            ConnectionResult connectionResult = new ConnectionResult(iA00, null);
                            C18N.A1C(c49882O2j3.A05.A06, new M8Z(connectionResult, m8v, c49882O2j3), 1);
                        } else {
                            int size3 = arrayListA0t.size();
                            while (true) {
                                if (i2 < size3) {
                                    iA00 = c33711cW.A00(c49882O2j3.A01, (InterfaceC880048b) arrayListA0t.get(i2));
                                    i2++;
                                    if (iA00 != 0) {
                                        break;
                                    }
                                } else if (iA00 != 0) {
                                }
                            }
                            ConnectionResult connectionResult2 = new ConnectionResult(iA00, null);
                            C18N.A1C(c49882O2j3.A05.A06, new M8Z(connectionResult2, m8v, c49882O2j3), 1);
                        }
                    }
                }
            } catch (RuntimeException e) {
                C18N.A1C(c49882O2j.A05.A06, e, 2);
            }
        } finally {
            lock.unlock();
        }
    }
}
