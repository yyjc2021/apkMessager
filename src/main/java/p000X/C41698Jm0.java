package p000X;

import android.util.SparseIntArray;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Jm0 */
/* loaded from: classes8.dex */
public final class C41698Jm0 {
    public long A00;
    public boolean A01;
    public final Object A03 = AnonymousClass001.A0S();
    public final Object A04 = AnonymousClass001.A0S();
    public final Object A05 = AnonymousClass001.A0S();
    public final SparseIntArray A02 = new SparseIntArray();
    public final Set A08 = new HashSet(15);
    public final Map A06 = new HashMap(15);
    public final Set A07 = Collections.synchronizedSet(new HashSet(15));

    public static int A00(C41698Jm0 c41698Jm0, JII jii) {
        EnumC39828IvZ enumC39828IvZ = EnumC39828IvZ.GARBAGE_COLLECTION;
        Set set = c41698Jm0.A07;
        if (set.contains(jii)) {
            return 0;
        }
        synchronized (c41698Jm0.A03) {
            Map map = c41698Jm0.A06;
            if (!map.containsKey(enumC39828IvZ)) {
                map.put(enumC39828IvZ, jii);
                set.add(jii);
            } else if (!set.contains(jii)) {
                throw C18O.A0T("Marker %s cannot be added since marker with priority %s has already been seen", new Object[]{"gc", "GARBAGE_COLLECTION"});
            }
        }
        return 0;
    }

    public void A01() {
        synchronized (this.A05) {
            Set set = this.A08;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                int iA00 = A00(this, (JII) it.next());
                synchronized (this.A04) {
                    SparseIntArray sparseIntArray = this.A02;
                    int i = sparseIntArray.get(iA00) - 1;
                    if (i < 0) {
                        throw AnonymousClass001.A0P("Unset a marker which was not set.");
                    }
                    sparseIntArray.put(iA00, i);
                    if (i == 0) {
                        this.A00 = ((1 << iA00) ^ (-1)) & this.A00;
                    }
                }
            }
            set.clear();
        }
    }
}
