package p000X;

import android.os.Handler;
import java.util.LinkedHashMap;

/* renamed from: X.Otp */
/* loaded from: classes10.dex */
public final class C51468Otp extends C6NR {
    public long A00;
    public Handler A01;
    public QG2 A02;
    public LinkedHashMap A03;

    @Override // p000X.C6NR, p000X.AbstractC51152Ol3, p000X.AbstractC50896Oga
    public void A0i(C132756Mc[] c132756McArr, long j, long j2) {
        super.A0i(c132756McArr, j, j2);
        this.A00 = j2;
    }

    @Override // p000X.C6NR, p000X.AbstractC51152Ol3
    public void A0q(long j) {
        QJM qjmA00;
        super.A0q(j);
        LinkedHashMap linkedHashMap = this.A03;
        Long lValueOf = Long.valueOf(j);
        Number numberA0j = AbstractC50863Ofy.A0j(lValueOf, linkedHashMap);
        if (numberA0j != null) {
            j = numberA0j.longValue();
            linkedHashMap.remove(lValueOf);
        }
        QG2 qg2 = this.A02;
        if (qg2 == null || (qjmA00 = qg2.A00.A0B.A00(j)) == null) {
            return;
        }
        this.A01.post(new RunnableC54889RRo(qjmA00, this));
    }

    @Override // p000X.C6NR, p000X.AbstractC51152Ol3
    public void A0x(C6KI c6ki) {
        LinkedHashMap linkedHashMap = this.A03;
        long j = c6ki.A00;
        AbstractC93734aB.A1T(Long.valueOf(j), linkedHashMap, j - this.A00);
        while (true) {
            LinkedHashMap linkedHashMap2 = this.A03;
            if (linkedHashMap2.size() <= 1000 || linkedHashMap2.isEmpty()) {
                break;
            } else {
                linkedHashMap2.remove(AbstractC50864Ofz.A0x(AnonymousClass001.A10(linkedHashMap2)));
            }
        }
        super.A0x(c6ki);
    }
}
