package p000X;

import android.os.Bundle;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class Ma8 {
    public static C46784MPq A00(Bundle bundle, String str) {
        C46784MPq c46784MPq;
        NEj nEj = AbstractC47632Mlb.A0C;
        int i = 1;
        if (bundle != null) {
            int iA02 = NQ8.A02(bundle, "BillingClient");
            NEj nEjA00 = NEj.A00(NQ8.A07(bundle, "BillingClient"), iA02);
            if (iA02 != 0) {
                NQ8.A0A("BillingClient", String.format("%s failed. Response code: %s", AnonymousClass001.A1a(str, iA02)));
                i = 23;
            } else if (bundle.containsKey("INAPP_PURCHASE_ITEM_LIST") && bundle.containsKey("INAPP_PURCHASE_DATA_LIST") && bundle.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                if (stringArrayList == null) {
                    NQ8.A0A("BillingClient", String.format("Bundle returned from %s contains null SKUs list.", str));
                    i = 56;
                } else if (stringArrayList2 == null) {
                    NQ8.A0A("BillingClient", String.format("Bundle returned from %s contains null purchases list.", str));
                    i = 57;
                } else if (stringArrayList3 == null) {
                    NQ8.A0A("BillingClient", String.format("Bundle returned from %s contains null signatures list.", str));
                    i = 58;
                } else {
                    nEjA00 = AbstractC47632Mlb.A0D;
                }
            } else {
                NQ8.A0A("BillingClient", String.format("Bundle returned from %s doesn't contain required fields.", str));
                i = 55;
            }
            c46784MPq = new C46784MPq();
            c46784MPq.A01 = nEjA00;
            c46784MPq.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c46784MPq;
        }
        NQ8.A0A("BillingClient", String.format("%s got null owned items list", str));
        i = 54;
        c46784MPq = new C46784MPq();
        c46784MPq.A01 = nEj;
        c46784MPq.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46784MPq;
    }
}
