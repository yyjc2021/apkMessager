package p000X;

import com.google.common.collect.ImmutableList;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qk6 */
/* loaded from: classes10.dex */
public final class C53969Qk6 {
    public List A00 = ImmutableList.m410of();

    public C53969Qk6() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C52775PtB A00(C53969Qk6 c53969Qk6, C52781PtH c52781PtH) {
        List listA02 = A02(c53969Qk6, c52781PtH);
        final C52775PtB c52775PtB = new C52775PtB();
        c52775PtB.A02 = listA02;
        c52775PtB.A01 = "video/mp2t";
        c52775PtB.A03 = new InterfaceC56102Rvs[listA02.size()];
        c52775PtB.A00 = new QZi(new InterfaceC55765Rp0() { // from class: X.RH4
            @Override // p000X.InterfaceC55765Rp0
            public final void AHx(C6OJ c6oj, long j) {
                AbstractC53619QTk.A00(c6oj, c52775PtB.A03, j);
            }
        });
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52775PtB;
    }

    public static C52827Pu6 A01(C53969Qk6 c53969Qk6, C52781PtH c52781PtH) {
        List listA02 = A02(c53969Qk6, c52781PtH);
        final C52827Pu6 c52827Pu6 = new C52827Pu6();
        c52827Pu6.A02 = listA02;
        c52827Pu6.A01 = "video/mp2t";
        c52827Pu6.A03 = new InterfaceC56102Rvs[listA02.size()];
        QZi qZi = new QZi(new InterfaceC55765Rp0() { // from class: X.RH5
            @Override // p000X.InterfaceC55765Rp0
            public final void AHx(C6OJ c6oj, long j) {
                AbstractC53619QTk.A01(c6oj, c52827Pu6.A03, j);
            }
        });
        c52827Pu6.A00 = qZi;
        qZi.A01(3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52827Pu6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static List A02(C53969Qk6 c53969Qk6, C52781PtH c52781PtH) {
        boolean z;
        String str;
        int i;
        List listSingletonList;
        C6OJ c6ojA0P = AbstractC50865Og0.A0P(c52781PtH.A04);
        ?? A0t = c53969Qk6.A00;
        while (c6ojA0P.A05() > 0) {
            int iA0B = c6ojA0P.A0B();
            int iA0B2 = c6ojA0P.A01 + c6ojA0P.A0B();
            if (iA0B == 134) {
                A0t = AnonymousClass001.A0t();
                int iA0B3 = c6ojA0P.A0B() & 31;
                for (int i2 = 0; i2 < iA0B3; i2++) {
                    String strA0Q = c6ojA0P.A0Q(StandardCharsets.UTF_8, 3);
                    int iA0B4 = c6ojA0P.A0B();
                    if ((iA0B4 & 128) != 0) {
                        z = true;
                        i = iA0B4 & 63;
                        str = "application/cea-708";
                    } else {
                        z = false;
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bA0B = (byte) c6ojA0P.A0B();
                    c6ojA0P.A0Y(1);
                    if (z) {
                        boolean z2 = (bA0B & 64) != 0;
                        byte[] bArr = new byte[1];
                        if (z2) {
                            bArr[0] = 1;
                        } else {
                            bArr[0] = 0;
                        }
                        listSingletonList = Collections.singletonList(bArr);
                    } else {
                        listSingletonList = null;
                    }
                    C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                    c133136NoA0M.A02(str);
                    c133136NoA0M.A0Y = strA0Q;
                    c133136NoA0M.A02 = i;
                    c133136NoA0M.A0a = listSingletonList;
                    A0t.add(AbstractC50863Ofy.A0O(c133136NoA0M));
                }
            }
            c6ojA0P.A0X(iA0B2);
            A0t = A0t;
        }
        return A0t;
    }
}
