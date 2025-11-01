package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.2Q9 */
/* loaded from: classes2.dex */
public final class C2Q9 {
    public static final List A08 = new ArrayList();
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final C4Ln A04;
    public final List A05;
    public final List A06;
    public final List A07;

    public C2Q9(C4Ln c4Ln, List list, List list2, List list3, int i, int i2, int i3, int i4) {
        this.A03 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A00 = i4;
        this.A04 = c4Ln == null ? C2Q6.A02.A00() : c4Ln;
        if (list == null) {
            this.A07 = A08;
        } else {
            int size = list.size();
            this.A07 = new ArrayList(size);
            for (int i5 = 0; i5 < size; i5++) {
                Object objA00 = list.get(i5);
                List list4 = this.A07;
                if (objA00 == null) {
                    objA00 = C2Q6.A02.A00();
                }
                list4.add(objA00);
            }
        }
        this.A06 = list2 != null ? Collections.unmodifiableList(list2) : null;
        this.A05 = list3 != null ? Collections.unmodifiableList(list3) : null;
    }

    public static C2Q9 A00(C4Ln c4Ln, Object obj, Object obj2, int i, int i2) {
        return new C2Q9(c4Ln, null, obj != null ? Collections.singletonList(obj) : null, obj2 != null ? Collections.singletonList(obj2) : null, i, i2, -1, 1);
    }
}
