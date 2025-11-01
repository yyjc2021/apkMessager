package p000X;

import android.os.Handler;
import java.util.LinkedHashMap;

/* renamed from: X.P5k */
/* loaded from: classes10.dex */
public final class C51831P5k extends C51467Oto {
    public long A00;
    public Handler A01;
    public QG1 A02;
    public LinkedHashMap A03;

    @Override // p000X.AbstractC51441OtO, p000X.AbstractC50896Oga
    public void A0i(C132756Mc[] c132756McArr, long j, long j2) {
        super.A0i(c132756McArr, j, j2);
        this.A00 = j2;
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC51441OtO
    public void A0s(long j) {
        QJM qjmA00;
        super.A0s(j);
        LinkedHashMap linkedHashMap = this.A03;
        Long lValueOf = Long.valueOf(j);
        Number numberA0j = AbstractC50863Ofy.A0j(lValueOf, linkedHashMap);
        if (numberA0j != null) {
            j = numberA0j.longValue();
            linkedHashMap.remove(lValueOf);
        }
        QG1 qg1 = this.A02;
        if (qg1 == null || (qjmA00 = qg1.A00.A0B.A00(j)) == null) {
            return;
        }
        this.A01.post(new RunnableC54891RRq(qjmA00, this));
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC51441OtO
    public void A0w(C6KI c6ki) {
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
        super.A0w(c6ki);
    }
}
