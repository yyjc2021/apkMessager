package p000X;

import java.util.IdentityHashMap;
import java.util.Map;

/* renamed from: X.2bK */
/* loaded from: classes2.dex */
public class C54202bK {
    public static final Map A03 = new IdentityHashMap();
    public int A00 = 1;
    public Object A01;
    public final C4AP A02;

    public C54202bK(C4AP c4ap, Object obj, boolean z) {
        this.A01 = obj;
        this.A02 = c4ap;
        if (z) {
            Map map = A03;
            synchronized (map) {
                Integer num = (Integer) map.get(obj);
                if (num == null) {
                    map.put(obj, 1);
                } else {
                    map.put(obj, Integer.valueOf(num.intValue() + 1));
                }
            }
        }
    }

    public synchronized Object A00() {
        return this.A01;
    }

    public void A01() {
        int i;
        Object obj;
        synchronized (this) {
            if (!A05()) {
                throw new C74483bE();
            }
            C0CO.A01(Boolean.valueOf(this.A00 > 0));
            i = this.A00 - 1;
            this.A00 = i;
        }
        if (i == 0) {
            synchronized (this) {
                obj = this.A01;
                this.A01 = null;
            }
            if (obj != null) {
                C4AP c4ap = this.A02;
                if (c4ap != null) {
                    c4ap.Cml(obj);
                }
                Map map = A03;
                synchronized (map) {
                    Integer num = (Integer) map.get(obj);
                    if (num == null) {
                        AbstractC17300kB.A0C("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
                    } else {
                        int iIntValue = num.intValue();
                        if (iIntValue == 1) {
                            map.remove(obj);
                        } else {
                            map.put(obj, Integer.valueOf(iIntValue - 1));
                        }
                    }
                }
            }
        }
    }

    public synchronized void A02() {
        if (!A05()) {
            throw new C74483bE();
        }
        this.A00++;
    }

    public synchronized void A03() {
        if (A05()) {
            A01();
        }
    }

    public synchronized boolean A04() {
        if (!A05()) {
            return false;
        }
        A02();
        return true;
    }

    public synchronized boolean A05() {
        return this.A00 > 0;
    }
}
