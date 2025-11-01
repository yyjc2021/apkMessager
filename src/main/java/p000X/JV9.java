package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class JV9 {
    public final C273418w A00 = C273518x.A00(65723);

    public void A00(String str, Map map) {
        C35291fi c35291fiA08 = ECH.A08(this.A00);
        if (C37648HuN.A00 == null) {
            synchronized (C37648HuN.class) {
                if (C37648HuN.A00 == null) {
                    C37648HuN.A00 = new C37648HuN(c35291fiA08);
                }
            }
        }
        AbstractC62122ri abstractC62122riA3q = C37648HuN.A00.A00.A3q(str);
        if (abstractC62122riA3q.A0C()) {
            abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "gms_ls_upsell");
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                abstractC62122riA3q.A09(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
            abstractC62122riA3q.A03();
        }
    }
}
