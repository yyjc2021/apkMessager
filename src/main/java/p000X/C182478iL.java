package p000X;

import android.util.SparseIntArray;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;

/* renamed from: X.8iL */
/* loaded from: classes5.dex */
public final class C182478iL {
    public final SparseIntArray A00 = new SparseIntArray();
    public final C0M4 A01 = new C271918d(68234);

    public String A00() {
        SparseIntArray sparseIntArray = this.A00;
        int size = sparseIntArray.size();
        if (size <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(size * 50);
        sb.append('{');
        int i = 0;
        while (true) {
            sb.append(EnumC182458iJ.A00[sparseIntArray.keyAt(i)]);
            sb.append('=');
            sb.append(sparseIntArray.valueAt(i));
            i++;
            if (i >= size) {
                sb.append('}');
                return sb.toString();
            }
            if (i > 0) {
                sb.append(", ");
            }
        }
    }

    public HashMap A01() {
        SparseIntArray sparseIntArray = this.A00;
        int size = sparseIntArray.size();
        HashMap map = new HashMap();
        for (int i = 0; i < size; i++) {
            map.put(EnumC182458iJ.A00[sparseIntArray.keyAt(i)].toString(), Integer.valueOf(sparseIntArray.valueAt(i)));
        }
        return map;
    }

    public void A02(ImmutableList immutableList) {
        SparseIntArray sparseIntArray = this.A00;
        sparseIntArray.clear();
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            int iOrdinal = ((C6TM) this.A01.get()).A00((InterfaceC22329Ajq) immutableList.get(i)).ordinal();
            sparseIntArray.put(iOrdinal, sparseIntArray.get(iOrdinal, 0) + 1);
        }
    }
}
