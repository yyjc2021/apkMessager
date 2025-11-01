package p000X;

import java.util.List;

/* renamed from: X.PvR, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52903PvR {
    public static void A00(InterfaceC56100Rvq interfaceC56100Rvq, InterfaceC55899Rs1 interfaceC55899Rs1, C53427QGw c53427QGw) {
        int iB1x;
        long j = c53427QGw.A00;
        if (j == -9223372036854775807L) {
            iB1x = 0;
        } else {
            iB1x = interfaceC55899Rs1.B1x(j);
            if (iB1x == -1) {
                iB1x = interfaceC55899Rs1.Amz();
            }
            if (iB1x > 0) {
                int i = iB1x - 1;
                if (interfaceC55899Rs1.Amy(i) == j) {
                    iB1x = i;
                }
            }
        }
        if (j != -9223372036854775807L && iB1x < interfaceC55899Rs1.Amz()) {
            List listAhT = interfaceC55899Rs1.AhT(j);
            long jAmy = interfaceC55899Rs1.Amy(iB1x);
            if (!listAhT.isEmpty() && j < jAmy) {
                interfaceC56100Rvq.accept(new QJT(listAhT, j, jAmy - j));
            }
        }
        while (iB1x < interfaceC55899Rs1.Amz()) {
            long jAmy2 = interfaceC55899Rs1.Amy(iB1x);
            List listAhT2 = interfaceC55899Rs1.AhT(jAmy2);
            if (!listAhT2.isEmpty()) {
                if (iB1x == interfaceC55899Rs1.Amz() - 1) {
                    throw AbstractC50863Ofy.A0g();
                }
                long jAmy3 = interfaceC55899Rs1.Amy(iB1x + 1) - interfaceC55899Rs1.Amy(iB1x);
                if (jAmy3 > 0) {
                    interfaceC56100Rvq.accept(new QJT(listAhT2, jAmy2, jAmy3));
                }
            }
            iB1x++;
        }
    }
}
