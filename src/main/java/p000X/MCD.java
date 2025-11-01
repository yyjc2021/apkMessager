package p000X;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class MCD extends O6K {
    public int A00;
    public MBr A01;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int iCompareTo;
        O6K o6k = (O6K) obj;
        int iA01 = o6k.A01();
        int size = 5;
        if (5 == iA01) {
            MBr mBr = this.A01;
            int size2 = mBr.size();
            MBr mBr2 = ((MCD) o6k).A01;
            if (size2 == mBr2.size()) {
                AbstractC50195OGd abstractC50195OGdA07 = mBr.entrySet().A07();
                AbstractC50195OGd abstractC50195OGdA072 = mBr2.entrySet().A07();
                do {
                    if (!abstractC50195OGdA07.hasNext() && !abstractC50195OGdA072.hasNext()) {
                        return 0;
                    }
                    Map.Entry entryA13 = AnonymousClass001.A13(abstractC50195OGdA07);
                    Map.Entry entryA132 = AnonymousClass001.A13(abstractC50195OGdA072);
                    int iCompareTo2 = ((O6K) entryA13.getKey()).compareTo(entryA132.getKey());
                    if (iCompareTo2 != 0) {
                        return iCompareTo2;
                    }
                    iCompareTo = ((O6K) entryA13.getValue()).compareTo(entryA132.getValue());
                } while (iCompareTo == 0);
                return iCompareTo;
            }
            size = mBr.size();
            iA01 = mBr2.size();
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
        return this.A01.equals(((MCD) obj).A01);
    }

    public final int hashCode() {
        return AbstractC93744aC.A03(5, this.A01);
    }

    public final String toString() {
        MBr mBr = this.A01;
        if (mBr.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        AbstractC50195OGd abstractC50195OGdA07 = mBr.entrySet().A07();
        while (abstractC50195OGdA07.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(abstractC50195OGdA07);
            linkedHashMapA10.put(entryA13.getKey().toString().replace("\n", "\n  "), entryA13.getValue().toString().replace("\n", "\n  "));
        }
        StringBuilder sbA0o = AnonymousClass001.A0o("{\n  ");
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        try {
            if (itA10.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA10);
                Object key = entryA132.getKey();
                sbA0o.append(AbstractC44815L6u.A0c(key, key));
                while (true) {
                    sbA0o.append((CharSequence) " : ");
                    Object value = entryA132.getValue();
                    sbA0o.append(AbstractC44815L6u.A0c(value, value));
                    if (!itA10.hasNext()) {
                        break;
                    }
                    sbA0o.append((CharSequence) ",\n  ");
                    entryA132 = AnonymousClass001.A13(itA10);
                    Object key2 = entryA132.getKey();
                    sbA0o.append(AbstractC44815L6u.A0c(key2, key2));
                }
            }
            return AnonymousClass001.A0e("\n}", sbA0o);
        } catch (IOException e) {
            throw AnonymousClass001.A0J(e);
        }
    }
}
