package p000X;

import java.util.ArrayList;

/* renamed from: X.QTm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53621QTm {
    public static void A00(InterfaceC56100Rvq interfaceC56100Rvq, InterfaceC55925RsY interfaceC55925RsY, int i) {
        long jAmy = interfaceC55925RsY.Amy(i);
        ArrayList arrayListAhS = interfaceC55925RsY.AhS(jAmy);
        if (arrayListAhS.isEmpty()) {
            return;
        }
        if (i == interfaceC55925RsY.Amz() - 1) {
            throw AbstractC50863Ofy.A0g();
        }
        long jAmy2 = interfaceC55925RsY.Amy(i + 1) - interfaceC55925RsY.Amy(i);
        if (jAmy2 > 0) {
            interfaceC56100Rvq.accept(new C53488QJr(arrayListAhS, jAmy, jAmy2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(InterfaceC56100Rvq interfaceC56100Rvq, InterfaceC55925RsY interfaceC55925RsY, QIQ qiq) {
        int iB1x;
        boolean z;
        long j = qiq.A00;
        if (j == -9223372036854775807L) {
            iB1x = 0;
        } else {
            iB1x = interfaceC55925RsY.B1x(j);
            if (iB1x == -1) {
                iB1x = interfaceC55925RsY.Amz();
            }
            if (iB1x > 0) {
                int i = iB1x - 1;
                if (interfaceC55925RsY.Amy(i) == j) {
                    iB1x = i;
                }
            }
        }
        if (j == -9223372036854775807L || iB1x >= interfaceC55925RsY.Amz()) {
            z = false;
        } else {
            ArrayList arrayListAhS = interfaceC55925RsY.AhS(j);
            long jAmy = interfaceC55925RsY.Amy(iB1x);
            if (!arrayListAhS.isEmpty() && j < jAmy) {
                interfaceC56100Rvq.accept(new C53488QJr(arrayListAhS, j, jAmy - j));
                z = true;
            }
        }
        for (int i2 = iB1x; i2 < interfaceC55925RsY.Amz(); i2++) {
            A00(interfaceC56100Rvq, interfaceC55925RsY, i2);
        }
        if (qiq.A01) {
            if (z) {
                iB1x--;
            }
            for (int i3 = 0; i3 < iB1x; i3++) {
                A00(interfaceC56100Rvq, interfaceC55925RsY, i3);
            }
            if (z) {
                interfaceC56100Rvq.accept(new C53488QJr(interfaceC55925RsY.AhS(j), interfaceC55925RsY.Amy(iB1x), j - interfaceC55925RsY.Amy(iB1x)));
            }
        }
    }
}
