package p000X;

import android.view.View;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class DS4 implements S2B {

    /* renamed from: $t */
    public final int f1303$t;
    public final Object A00;
    public final String A01;

    public DS4(Cn2 cn2, String str, int i) {
        this.f1303$t = i;
        this.A00 = cn2;
        this.A01 = str;
    }

    @Override // p000X.S2B
    public void onClick(View view) {
        C8BY c8by;
        ImmutableList immutableListA0y;
        Integer num;
        int i = this.f1303$t;
        Cn2 cn2 = (Cn2) this.A00;
        if (i != 0) {
            if (cn2 != null) {
                String str = this.A01;
                C24750yX.A0G(str, 0);
                C5Y c5y = cn2.A00.A01;
                if (c5y != null) {
                    c8by = (C8BY) AbstractC29061Hl.A04(c5y.A00, c5y.A01, 66419);
                    immutableListA0y = AbstractC93734aB.A0y(str);
                    num = C0RG.A00;
                    c8by.A0k(num, "join_requests_drawer", immutableListA0y);
                    return;
                }
                AbstractC165607oQ.A1C();
                throw C0RU.createAndThrow();
            }
            return;
        }
        if (cn2 != null) {
            String str2 = this.A01;
            C24750yX.A0G(str2, 0);
            C5Y c5y2 = cn2.A00.A01;
            if (c5y2 != null) {
                c8by = (C8BY) AbstractC29061Hl.A04(c5y2.A00, c5y2.A01, 66419);
                immutableListA0y = AbstractC93734aB.A0y(str2);
                num = C0RG.A01;
                c8by.A0k(num, "join_requests_drawer", immutableListA0y);
                return;
            }
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
    }
}
