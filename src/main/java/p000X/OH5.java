package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.internal.play_billing.zzs;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OH5 implements Callable {
    public final /* synthetic */ C48736NPk A00;
    public final /* synthetic */ InterfaceC50435OSo A01;
    public final /* synthetic */ String A02;

    public OH5(C48736NPk c48736NPk, InterfaceC50435OSo interfaceC50435OSo, String str) {
        this.A02 = str;
        this.A01 = interfaceC50435OSo;
        this.A00 = c48736NPk;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0132  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object call() {
        NEj nEj;
        C46783MPp c46783MPp;
        List list;
        Bundle bundleDOY;
        C46784MPq c46784MPqA00;
        NEj nEj2;
        NEj nEj3;
        C48736NPk c48736NPk = this.A00;
        String str = this.A02;
        NQ8.A09("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Bundle bundleA03 = NQ8.A03(c48736NPk.A05, c48736NPk.A09, c48736NPk.A03.A00);
        String string = null;
        do {
            try {
                if (c48736NPk.A09) {
                    zzs zzsVar = c48736NPk.A0M;
                    int i = true != c48736NPk.A0G ? 9 : 19;
                    C48736NPk.A03(c48736NPk);
                    bundleDOY = zzsVar.DOc(bundleA03, str, string, i);
                } else {
                    zzs zzsVar2 = c48736NPk.A0M;
                    C48736NPk.A03(c48736NPk);
                    bundleDOY = zzsVar2.DOY(str, string);
                }
                c46784MPqA00 = Ma8.A00(bundleDOY, "getPurchase()");
                nEj2 = c46784MPqA00.A01;
                nEj3 = AbstractC47632Mlb.A0D;
            } catch (Exception e) {
                nEj = AbstractC47632Mlb.A0E;
                C48736NPk.A06(c48736NPk, nEj, 52, 9);
                NQ8.A0B("BillingClient", "Got exception trying to get purchasesm try to reconnect", e);
            }
            if (nEj2 != nEj3) {
                C48736NPk.A06(c48736NPk, nEj2, c46784MPqA00.A00, 9);
                c46783MPp = new C46783MPp();
                c46783MPp.A01 = null;
                c46783MPp.A00 = nEj2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                break;
            }
            ArrayList<String> stringArrayList = bundleDOY.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
            ArrayList<String> stringArrayList2 = bundleDOY.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
            ArrayList<String> stringArrayList3 = bundleDOY.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
            boolean z = false;
            for (int i2 = 0; i2 < stringArrayList2.size(); i2++) {
                String strA0t = AbstractC44810L6p.A0t(stringArrayList2, i2);
                String strA0t2 = AbstractC44810L6p.A0t(stringArrayList3, i2);
                NQ8.A09("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i2))));
                try {
                    Purchase purchase = new Purchase();
                    purchase.A00 = strA0t;
                    purchase.A01 = strA0t2;
                    JSONObject jSONObjectA18 = C18N.A18(strA0t);
                    purchase.A02 = jSONObjectA18;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (TextUtils.isEmpty(jSONObjectA18.optString("token", jSONObjectA18.optString("purchaseToken")))) {
                        NQ8.A0A("BillingClient", "BUG: empty/null token!");
                        z = true;
                    }
                    arrayListA0t.add(purchase);
                } catch (JSONException e2) {
                    NQ8.A0B("BillingClient", "Got an exception trying to decode the purchase!", e2);
                    nEj = AbstractC47632Mlb.A0C;
                    C48736NPk.A06(c48736NPk, nEj, 51, 9);
                    c46783MPp = new C46783MPp();
                    c46783MPp.A01 = null;
                    c46783MPp.A00 = nEj;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    list = c46783MPp.A01;
                    InterfaceC50435OSo interfaceC50435OSo = this.A01;
                    if (list == null) {
                    }
                }
            }
            if (z) {
                C48736NPk.A06(c48736NPk, AbstractC47632Mlb.A0C, 26, 9);
            }
            string = bundleDOY.getString("INAPP_CONTINUATION_TOKEN");
            NQ8.A09("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
        } while (!TextUtils.isEmpty(string));
        c46783MPp = new C46783MPp();
        c46783MPp.A01 = arrayListA0t;
        c46783MPp.A00 = nEj3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list = c46783MPp.A01;
        InterfaceC50435OSo interfaceC50435OSo2 = this.A01;
        if (list == null) {
            interfaceC50435OSo2.CNZ(c46783MPp.A00, list);
            return null;
        }
        interfaceC50435OSo2.CNZ(c46783MPp.A00, MD9.A00());
        return null;
    }
}
