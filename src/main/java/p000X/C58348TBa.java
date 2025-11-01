package p000X;

import java.util.List;

/* renamed from: X.TBa, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58348TBa {
    public final S1G A00;
    public final C59567Tsa A01;

    public C58348TBa(THB thb, C58572TUr c58572TUr) {
        this.A01 = c58572TUr.A05;
        this.A00 = new S1G(c58572TUr.A0A(false, true).size());
        List listA0A = c58572TUr.A0A(false, true);
        int size = listA0A.size();
        for (int i = 0; i < size; i++) {
            C58572TUr c58572TUr2 = (C58572TUr) listA0A.get(i);
            if (thb.A03(c58572TUr2.A02)) {
                this.A00.A05(c58572TUr2.A02);
            }
        }
    }
}
