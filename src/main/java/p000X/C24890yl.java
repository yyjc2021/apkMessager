package p000X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.0yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24890yl {
    public int A00 = 0;
    public final ArrayList A01 = AnonymousClass001.A0t();

    public int A00(Iterable iterable) {
        int iA01 = 0;
        if (iterable == null) {
            return 0;
        }
        synchronized (this.A01) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                iA01 |= A01(it.next());
            }
        }
        return iA01;
    }

    public int A01(Object obj) {
        int i;
        ArrayList arrayList = this.A01;
        synchronized (arrayList) {
            Iterator it = arrayList.iterator();
            i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                if (it.next().equals(obj)) {
                    i |= 1 << i2;
                }
                i2++;
            }
        }
        return i;
    }

    public int A02(Object obj) {
        int i;
        ArrayList arrayList = this.A01;
        synchronized (arrayList) {
            int i2 = this.A00;
            if (i2 >= 32) {
                throw AnonymousClass001.A0P("Attempting to newEntry more than 32 entries.");
            }
            arrayList.add(obj);
            i = 1 << i2;
            this.A00 = i2 + 1;
        }
        return i;
    }

    public HashSet A03(int i) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ArrayList arrayList = this.A01;
        synchronized (arrayList) {
            Iterator it = arrayList.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                Object next = it.next();
                if ((i2 & i) != 0) {
                    hashSetA0x.add(next);
                }
                i2 <<= 1;
            }
        }
        return hashSetA0x;
    }
}
