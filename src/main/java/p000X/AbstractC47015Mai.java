package p000X;

import android.content.Context;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Iterator;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mai */
/* loaded from: classes9.dex */
public abstract class AbstractC47015Mai {
    public static final MYA A00(Context context) {
        MYA mya = MYA.A08;
        if (mya != null) {
            return mya;
        }
        MYA mya2 = new MYA();
        mya2.A00 = context;
        LinkedHashMap linkedHashMapA0w = AbstractC165637oT.A0w("autofill_test_android", OPS.A00, C18N.A17("autofill_contact_enhanced", OPR.A00));
        linkedHashMapA0w.put("ai_agent_web_chat_suppression_ota", OPO.A00);
        linkedHashMapA0w.put("ai_agent_web_context_ota", OPP.A00);
        linkedHashMapA0w.put("browser_declutter", OPQ.A00);
        mya2.A06 = linkedHashMapA0w;
        LinkedHashMap linkedHashMapA0w2 = AbstractC165637oT.A0w("autofill_test_android", "20d54f9811342faeb3868f2b0a79929a394dd128.js", C18N.A17("autofill_contact_enhanced", "80a627fe78ffc546051fe99aeb5223c9874f0787.js"));
        linkedHashMapA0w2.put("ai_agent_web_chat_suppression_ota", "f6b02df5baf23e15db556a2cfd4565fd935a4d93.js");
        linkedHashMapA0w2.put("ai_agent_web_context_ota", "df10306f98c16f4e81de6cffc4b50b81746c50f3.js");
        linkedHashMapA0w2.put("browser_declutter", "5a67b5d9924f1736ac6e7ff4647006638e310749.js");
        mya2.A07 = linkedHashMapA0w2;
        mya2.A05 = C05A.A07(AbstractC93754aD.A1b("promo_v2", "476891694f77870f9412e06ed70b3444c49361c3.js"));
        C29051Hk c29051Hk = AbstractC47556MkM.A01;
        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
        C24750yX.A0C(quickPerformanceLoggerA0m);
        mya2.A01 = quickPerformanceLoggerA0m;
        C0NX c0nxA0X = C18P.A0X();
        C24750yX.A0C(c0nxA0X);
        mya2.A02 = c0nxA0X;
        mya2.A04 = C18N.A10();
        mya2.A03 = C18N.A10();
        Iterator itA0t = C18O.A0t(linkedHashMapA0w2);
        while (itA0t.hasNext()) {
            Object next = itA0t.next();
            mya2.A04.put(next, AnonymousClass001.A0t());
            C18N.A1O(next, false, mya2.A03);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MYA.A08 = mya2;
        return mya2;
    }
}
