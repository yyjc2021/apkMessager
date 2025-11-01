package p000X;

import java.util.List;

/* renamed from: X.Smh */
/* loaded from: classes11.dex */
public abstract class AbstractC57403Smh {
    public static final void A00(C57329SlT c57329SlT, C58423TEr c58423TEr, long j) {
        if (!c57329SlT.A0E && c57329SlT.A0D) {
            c58423TEr.A00();
        }
        if (!c57329SlT.A0E || c57329SlT.A0D) {
            List list = c57329SlT.A0A;
            if (list == null) {
                list = C17700kr.A00;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C57250Sjf c57250Sjf = (C57250Sjf) list.get(i);
                long j2 = c57250Sjf.A02;
                long jA02 = C58570TUn.A02(c57250Sjf.A00, j);
                c58423TEr.A01.A01(j2, AbstractC36440HSv.A00(jA02));
                c58423TEr.A02.A01(j2, AbstractC56224RyX.A03(jA02));
            }
            long j3 = c57329SlT.A08;
            long jA022 = C58570TUn.A02(c57329SlT.A03, j);
            c58423TEr.A01.A01(j3, AbstractC36440HSv.A00(jA022));
            c58423TEr.A02.A01(j3, AbstractC56224RyX.A03(jA022));
        } else if (c57329SlT.A08 - c58423TEr.A00 > 40) {
            c58423TEr.A00();
        }
        c58423TEr.A00 = c57329SlT.A08;
    }
}
