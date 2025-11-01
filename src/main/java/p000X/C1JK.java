package p000X;

import com.facebook.mobileconfig.MobileConfigCxxChangeListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1JK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1JK implements MobileConfigCxxChangeListener {
    public ExecutorService A01 = null;
    public Map A00 = new HashMap();

    public synchronized void A00(C4EA c4ea, InterfaceC88754Bt interfaceC88754Bt) {
        int iAfn = c4ea.Afn();
        Map map = this.A00;
        Integer numValueOf = Integer.valueOf(iAfn);
        if (!map.containsKey(numValueOf)) {
            map.put(numValueOf, new HashMap());
        }
        if (map.containsKey(numValueOf)) {
            C1JM c1jm = new C1JM();
            c1jm.A01 = interfaceC88754Bt;
            c1jm.A00 = c4ea;
            Map map2 = (Map) map.get(numValueOf);
            Class<?> cls = c4ea.getClass();
            if (map2.containsKey(cls)) {
                cls.toString();
            } else {
                ((Map) map.get(numValueOf)).put(cls, c1jm);
            }
        }
    }

    public synchronized void A01(String[] strArr) {
        int length;
        Map map = this.A00;
        if (map.containsKey(-2)) {
            Iterator itA0u = C18O.A0u(C18N.A12(-2, map));
            while (itA0u.hasNext()) {
                ((C1JM) itA0u.next()).A00.Bx0();
            }
        }
        if (strArr != null && (length = strArr.length) != 0) {
            int i = 0;
            do {
                try {
                    int i2 = Integer.parseInt(strArr[i]);
                    if (map.containsKey(Integer.valueOf(i2))) {
                        Iterator itA0u2 = C18O.A0u(C18N.A12(Integer.valueOf(i2), map));
                        while (itA0u2.hasNext()) {
                            ((C1JM) itA0u2.next()).A00.Bx0();
                        }
                    }
                    if (map.containsKey(-1)) {
                        Iterator itA0u3 = C18O.A0u(C18N.A12(-1, map));
                        while (itA0u3.hasNext()) {
                            ((C1JM) itA0u3.next()).A00.Bx0();
                        }
                    }
                } catch (NumberFormatException e) {
                    e.toString();
                }
                i++;
            } while (i < length);
        }
    }

    @Override // com.facebook.mobileconfig.MobileConfigCxxChangeListener
    public synchronized void onConfigChanged(final String[] strArr) {
        ExecutorService executorService = this.A01;
        if (executorService == null) {
            A01(strArr);
        } else {
            executorService.execute(new Runnable() { // from class: X.3YM
                public static final String __redex_internal_original_name = "MobileConfigChangeRegistryBase$1";

                @Override // java.lang.Runnable
                public void run() {
                    this.A00.A01(strArr);
                }
            });
        }
    }

    @Override // com.facebook.mobileconfig.MobileConfigCxxChangeListener
    public /* synthetic */ void onConfigChanged(String[] strArr, String str) {
        onConfigChanged(strArr);
    }
}
