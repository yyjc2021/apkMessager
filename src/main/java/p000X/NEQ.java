package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NEQ {
    public static final NEQ A00 = new NEQ();

    public final LinkedHashMap A00(NG9 ng9, Integer num) {
        C48213Mw2 c48213Mw2 = ng9.A07;
        LinkedHashMap linkedHashMapA05 = C05A.A05(N4V.A01(c48213Mw2), C05A.A0D(C18N.A17("cc_num_from_ml_regex_used", NQJ.A03(c48213Mw2, C0RG.A0Y)), C18N.A17("cc_csc_from_ml_regex_used", NQJ.A03(c48213Mw2, C0RG.A1G)), C18N.A17("cc_exp_month_from_ml_regex_used", NQJ.A03(c48213Mw2, C0RG.A0u)), C18N.A17("cc_exp_year_from_ml_regex_used", NQJ.A03(c48213Mw2, C0RG.A15)), C18N.A17("cc_exp_from_ml_regex_used", NQJ.A03(c48213Mw2, C0RG.A0j))));
        Map mapA0z = AbstractC165637oT.A0z("time_elapsed", num, C18N.A17("use_ptt", "true"), C18N.A17("DECLINED_AUTOFILL_COUNT", String.valueOf(c48213Mw2.A03.A00)));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(mapA0z);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (entryA13.getValue() != null) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        return C05A.A05(linkedHashMapA05, linkedHashMapA10);
    }
}
