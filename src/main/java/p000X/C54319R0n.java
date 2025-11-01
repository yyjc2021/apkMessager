package p000X;

import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.R0n, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54319R0n implements InterfaceC55899Rs1 {
    public List A00;
    public long[] A01;
    public long[] A02;

    @Override // p000X.InterfaceC55899Rs1
    public List AhT(long j) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        int i = 0;
        while (true) {
            List list = this.A00;
            if (i >= list.size()) {
                break;
            }
            long[] jArr = this.A01;
            if (jArr[i * 2] <= j && j < jArr[(i * 2) + 1]) {
                C52523Poq c52523Poq = (C52523Poq) list.get(i);
                if (c52523Poq.A02.A01 == -3.4028235E38f) {
                    arrayListA0t2.add(c52523Poq);
                } else {
                    arrayListA0t.add(c52523Poq.A02);
                }
            }
            i++;
        }
        Collections.sort(arrayListA0t2, new C50913Ogt(7));
        for (int i2 = 0; i2 < arrayListA0t2.size(); i2++) {
            C53902QiI c53902QiI = new C53902QiI(((C52523Poq) arrayListA0t2.get(i2)).A02);
            c53902QiI.A01 = (-1) - i2;
            c53902QiI.A07 = 1;
            arrayListA0t.add(c53902QiI.A01());
        }
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC55899Rs1
    public long Amy(int i) {
        AbstractC116205dI.A05(C18O.A1S(i));
        long[] jArr = this.A02;
        AbstractC116205dI.A05(i < jArr.length);
        return jArr[i];
    }

    @Override // p000X.InterfaceC55899Rs1
    public int Amz() {
        return this.A02.length;
    }

    @Override // p000X.InterfaceC55899Rs1
    public int B1x(long j) {
        long[] jArr = this.A02;
        int iA06 = Util.A06(jArr, j, false);
        if (iA06 >= jArr.length) {
            return -1;
        }
        return iA06;
    }
}
