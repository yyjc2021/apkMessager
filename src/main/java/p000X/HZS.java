package p000X;

import android.util.SparseBooleanArray;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class HZS {
    public static final InterfaceC44076Kqh A05 = new HZU();
    public final C41791Jne A01;
    public final List A02;
    public final List A03;
    public final SparseBooleanArray A00 = new SparseBooleanArray();
    public final Map A04 = new C06A(0);

    public HZS(List list, List list2) {
        this.A02 = list;
        this.A03 = list2;
        List list3 = this.A02;
        int size = list3.size();
        int i = Integer.MIN_VALUE;
        C41791Jne c41791Jne = null;
        for (int i2 = 0; i2 < size; i2++) {
            C41791Jne c41791Jne2 = (C41791Jne) list3.get(i2);
            if (c41791Jne2.A04 > i) {
                i = c41791Jne2.A04;
                c41791Jne = c41791Jne2;
            }
        }
        this.A01 = c41791Jne;
    }
}
