package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KK0 implements InterfaceC44484KxQ {
    public C36616HaR A00;
    public Object A01;
    public String A02;
    public List A03;

    @Override // p000X.InterfaceC44484KxQ
    public Runnable AH2(C118825ig c118825ig, HYP hyp, String str) {
        ArrayList arrayListA1R;
        int iA04 = AbstractC93754aD.A04(str, hyp, 1);
        C36616HaR c36616HaR = this.A00;
        Object obj = this.A01;
        String str2 = this.A02;
        List list = this.A03;
        C18O.A1M(str2, iA04, list);
        List<J98> listA01 = c36616HaR.A01(str2);
        if (!C24750yX.areEqual(listA01, obj)) {
            Object c36617HaS = new C36617HaS(c36616HaR.A00, c36616HaR.A01);
            if (listA01 != null) {
                arrayListA1R = AnonymousClass177.A1R(listA01);
                for (J98 j98 : listA01) {
                    arrayListA1R.add(new C39346InT(j98.A00, j98.A01, list, C05A.A0E()));
                }
            } else {
                arrayListA1R = null;
            }
            hyp.A0G(c36617HaS, arrayListA1R, "stream", str);
        }
        JSI jsiA00 = C36616HaR.A00(hyp, c36616HaR);
        synchronized (c36616HaR.A02) {
            Map map = jsiA00.A01;
            Object objA1B = map.get(str2);
            if (objA1B == null) {
                objA1B = AbstractC165607oQ.A1B();
                map.put(str2, objA1B);
            }
            J99 j99 = new J99();
            j99.A00 = str;
            j99.A01 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((Collection) objA1B).add(j99);
        }
        return new RunnableC42984KTk(jsiA00);
    }

    @Override // p000X.InterfaceC44484KxQ
    public Object At8() {
        return this.A01;
    }
}
