package p000X;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class MCC extends O6K {
    public int A00;
    public MBq A01;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        O6K o6k = (O6K) obj;
        int iA01 = o6k.A01();
        int size = 4;
        if (4 == iA01) {
            MBq mBq = this.A01;
            int size2 = mBq.size();
            MBq mBq2 = ((MCC) o6k).A01;
            if (size2 == mBq2.size()) {
                for (int i = 0; i < mBq.size(); i++) {
                    int iCompareTo = ((O6K) mBq.get(i)).compareTo(mBq2.get(i));
                    if (iCompareTo != 0) {
                        return iCompareTo;
                    }
                }
                return 0;
            }
            size = mBq.size();
            iA01 = mBq2.size();
        }
        return size - iA01;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.A01.equals(((MCC) obj).A01);
    }

    public final int hashCode() {
        return AbstractC93744aC.A03(4, this.A01);
    }

    public final String toString() {
        MBq mBq = this.A01;
        if (mBq.isEmpty()) {
            return "[]";
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = mBq.size();
        for (int i = 0; i < size; i++) {
            arrayListA0t.add(mBq.get(i).toString().replace("\n", "\n  "));
        }
        StringBuilder sbA0o = AnonymousClass001.A0o("[\n  ");
        Iterator it = arrayListA0t.iterator();
        try {
            if (it.hasNext()) {
                Object next = it.next();
                sbA0o.append(AbstractC44815L6u.A0c(next, next));
                while (it.hasNext()) {
                    sbA0o.append((CharSequence) ",\n  ");
                    Object next2 = it.next();
                    sbA0o.append(AbstractC44815L6u.A0c(next2, next2));
                }
            }
            return AnonymousClass001.A0e("\n]", sbA0o);
        } catch (IOException e) {
            throw AnonymousClass001.A0J(e);
        }
    }
}
