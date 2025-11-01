package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class KK1 implements InterfaceC44484KxQ {
    public C36738HcQ A00;
    public C39366Inn A01;
    public C36878Hen A02;
    public String A03;
    public String A04;
    public Map A05;
    public Map A06;
    public Map A07;
    public Map A08;

    public static final Map A00(AbstractC36886Hev abstractC36886Hev, KK1 kk1, Integer num) {
        C03R[] c03rArr;
        C03R c03rA17;
        Integer num2 = num;
        if (!(abstractC36886Hev instanceof AbstractC36891Hf0)) {
            if (!(abstractC36886Hev instanceof C39368Inp)) {
                throw C18N.A16();
            }
            AbstractC36971HgL.A00(null, "BloksComponentQueryInitialData", AbstractC10760Rg.A0k("Network request failed for component query with app id ", kk1.A03, ". To find the server-side error trace, open Opes and filter to buenopaths containing that app id."), ((C39368Inp) abstractC36886Hev).A02);
            num2 = C0RG.A0C;
        }
        Map mapA00 = AbstractC36904HfE.A00(abstractC36886Hev, num2);
        if (abstractC36886Hev instanceof C36890Hez) {
            if (kk1.A08 == null) {
                Map map = ((C36890Hez) abstractC36886Hev).A00.A00;
                LinkedHashMap linkedHashMapA10 = AbstractC36438HSt.A10(map);
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entry = (Map.Entry) itA12.next();
                    linkedHashMapA10.put(entry.getKey(), new C39346InT((HYD) entry.getValue(), kk1.A04, C17700kr.A00, kk1.A05));
                }
                kk1.A08 = linkedHashMapA10;
            } else {
                AbstractC36971HgL.A01(null, "BloksComponentQueryInitialData", "Attempting to re-initialize component templates for bind-based AsyncComponents. Component templates should only be initialized once from the ParseResult response.", null, 1, true);
            }
            c03rArr = new C03R[2];
            Map map2 = kk1.A08;
            if (map2 == null) {
                C24750yX.A0O("componentTemplates");
                throw C0RU.createAndThrow();
            }
            c03rA17 = C18N.A17("components", map2);
        } else {
            c03rArr = new C03R[2];
            c03rA17 = C18N.A17("components", null);
        }
        c03rArr[0] = c03rA17;
        AbstractC36436HSr.A1V("info", mapA00, c03rArr, 1);
        return C05A.A0D(c03rArr);
    }

    @Override // p000X.InterfaceC44484KxQ
    public Runnable AH2(C118825ig c118825ig, HYP hyp, String str) {
        HYT hyt;
        C18P.A1I(str, hyp);
        if (this.A01 != null) {
            return null;
        }
        C36738HcQ c36738HcQ = this.A00;
        String str2 = this.A03;
        Map map = this.A07;
        AbstractC40088J0c abstractC40088J0cA02 = c36738HcQ.A02(new C36876Hel(LEF.A02, this.A02, str2, map), new HK8(hyp, this, str, 28), false);
        if (!(abstractC40088J0cA02 instanceof C39366Inn)) {
            if (abstractC40088J0cA02 instanceof C37002Hgr) {
                return ((C37002Hgr) abstractC40088J0cA02).A00;
            }
            throw C18N.A16();
        }
        synchronized (c36738HcQ.A0A) {
            hyt = c36738HcQ.A00;
        }
        hyp.A0G(new C36547HYa(hyt), A00(((C39366Inn) abstractC40088J0cA02).A00, this, C0RG.A01), "acq", str);
        return null;
    }

    @Override // p000X.InterfaceC44484KxQ
    public /* bridge */ /* synthetic */ Object At8() {
        return this.A06;
    }
}
