package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public final class RKP implements Iterable {
    public final Object A02 = AnonymousClass001.A0S();
    public final Map A03 = AnonymousClass001.A0w();
    public Set A01 = Collections.emptySet();
    public List A00 = Collections.emptyList();

    public int A00(Object obj) {
        int iIntValue;
        synchronized (this.A02) {
            Map map = this.A03;
            iIntValue = map.containsKey(obj) ? ((Integer) map.get(obj)).intValue() : 0;
        }
        return iIntValue;
    }

    public Set A01() {
        Set set;
        synchronized (this.A02) {
            set = this.A01;
        }
        return set;
    }

    public void A02(Object obj) {
        synchronized (this.A02) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(this.A00);
            arrayListA0v.add(obj);
            this.A00 = Collections.unmodifiableList(arrayListA0v);
            Map map = this.A03;
            Integer num = (Integer) map.get(obj);
            if (num == null) {
                HashSet hashSetA0y = C18N.A0y(this.A01);
                hashSetA0y.add(obj);
                this.A01 = Collections.unmodifiableSet(hashSetA0y);
            }
            C18N.A1N(obj, map, num != null ? 1 + num.intValue() : 1);
        }
    }

    public void A03(Object obj) {
        synchronized (this.A02) {
            Map map = this.A03;
            Integer num = (Integer) map.get(obj);
            if (num != null) {
                ArrayList arrayListA0v = AnonymousClass001.A0v(this.A00);
                arrayListA0v.remove(obj);
                this.A00 = Collections.unmodifiableList(arrayListA0v);
                int iIntValue = num.intValue();
                if (iIntValue == 1) {
                    map.remove(obj);
                    HashSet hashSetA0y = C18N.A0y(this.A01);
                    hashSetA0y.remove(obj);
                    this.A01 = Collections.unmodifiableSet(hashSetA0y);
                } else {
                    C18N.A1N(obj, map, iIntValue - 1);
                }
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it;
        synchronized (this.A02) {
            it = this.A00.iterator();
        }
        return it;
    }
}
