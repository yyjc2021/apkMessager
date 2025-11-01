package p000X;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.0SG, reason: invalid class name */
/* loaded from: classes.dex */
public class C0SG implements Iterable {
    public C07F A01;
    public C07F A02;
    public final WeakHashMap A03 = new WeakHashMap();
    public int A00 = 0;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0SG) {
            C0SG c0sg = (C0SG) obj;
            if (this.A00 == c0sg.A00) {
                Iterator it = iterator();
                Iterator it2 = c0sg.iterator();
                while (it.hasNext() && it2.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(it);
                    Object next = it2.next();
                    if (entryA13 == null) {
                        if (next != null) {
                            break;
                        }
                    } else if (!entryA13.equals(next)) {
                        return false;
                    }
                }
                if (it.hasNext() || it2.hasNext()) {
                    break;
                }
                return true;
            }
        }
        return false;
    }

    public C07F A00(Object obj) {
        C07F c07f = this.A02;
        while (c07f != null && !c07f.A02.equals(obj)) {
            c07f = c07f.A00;
        }
        return c07f;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        C07F c07f = this.A02;
        C07F c07f2 = this.A01;
        C07650Bs c07650Bs = new C07650Bs();
        c07650Bs.A00 = c07f2;
        c07650Bs.A01 = c07f;
        this.A03.put(c07650Bs, false);
        return c07650Bs;
    }

    public Object A01(Object obj) {
        C07F c07fA00 = A00(obj);
        if (c07fA00 == null) {
            return null;
        }
        this.A00--;
        WeakHashMap weakHashMap = this.A03;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((C0M2) it.next()).A00(c07fA00);
            }
        }
        C07F c07f = c07fA00.A01;
        C07F c07f2 = c07fA00.A00;
        if (c07f != null) {
            c07f.A00 = c07f2;
        } else {
            this.A02 = c07f2;
        }
        C07F c07f3 = c07fA00.A00;
        if (c07f3 != null) {
            c07f3.A01 = c07f;
        } else {
            this.A01 = c07f;
        }
        c07fA00.A00 = null;
        c07fA00.A01 = null;
        return c07fA00.A03;
    }

    public Object A02(Object obj, Object obj2) {
        C07F c07fA00 = A00(obj);
        if (c07fA00 != null) {
            return c07fA00.A03;
        }
        C07F c07f = new C07F(obj, obj2);
        this.A00++;
        C07F c07f2 = this.A01;
        if (c07f2 == null) {
            this.A02 = c07f;
        } else {
            c07f2.A00 = c07f;
            c07f.A01 = c07f2;
        }
        this.A01 = c07f;
        return null;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += AnonymousClass001.A13(it).hashCode();
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            AnonymousClass001.A1H(sbA0k, it.next());
            if (it.hasNext()) {
                AnonymousClass001.A1G(sbA0k);
            }
        }
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
