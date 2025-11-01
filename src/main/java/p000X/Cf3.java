package p000X;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class Cf3 {
    public static void A00(Context context, C23959BSw c23959BSw) {
        String str = c23959BSw.A05;
        boolean z = c23959BSw.A06;
        String str2 = c23959BSw.A02;
        Object obj = c23959BSw.A00;
        Object obj2 = c23959BSw.A01;
        String str3 = c23959BSw.A03;
        String str4 = c23959BSw.A04;
        C18O.A1L(str, 0, str2);
        C18P.A1K(obj, obj2);
        AbstractC22360AkL.A1P(str3, str4);
        Map mapA0D = C05A.A0D(C18N.A17("header", str), C18N.A17("hide_back_button", null), AbstractC22357AkI.A13("is_likely_scam", z), C18N.A17("other_user_id", str2), C18N.A17("recommendations", obj), C18N.A17("scam_signs", obj2), C18N.A17("subheading", str3), C18N.A17("thread_id", str4));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHC.A00);
        }
        new C48944Ndo(true, "com.bloks.www.safety_check.automated_scam_review", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(context, new LFO(new BTE(null, true), null, null, null, null, false), AbstractC40364JBh.A00(context, null, true));
    }
}
