package p000X;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.android.billingclient.api.PurchaseHistoryRecord;
import com.google.android.gms.internal.play_billing.zzs;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OH6 implements Callable {
    public final /* synthetic */ C48736NPk A00;
    public final /* synthetic */ InterfaceC50434OSn A01;
    public final /* synthetic */ String A02;

    public OH6(C48736NPk c48736NPk, InterfaceC50434OSn interfaceC50434OSn, String str) {
        this.A02 = str;
        this.A01 = interfaceC50434OSn;
        this.A00 = c48736NPk;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        C47887Mpx c47887Mpx;
        C48736NPk c48736NPk = this.A00;
        String str = this.A02;
        NQ8.A09("BillingClient", "Querying purchase history, item type: ".concat(String.valueOf(str)));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Bundle bundleA03 = NQ8.A03(c48736NPk.A05, c48736NPk.A09, c48736NPk.A03.A00);
        String string = null;
        while (true) {
            if (!c48736NPk.A08) {
                NQ8.A0A("BillingClient", "getPurchaseHistory is not supported on current device");
                c47887Mpx = new C47887Mpx(AbstractC47632Mlb.A0H, null);
                break;
            }
            try {
                zzs zzsVar = c48736NPk.A0M;
                C48736NPk.A03(c48736NPk);
                Bundle bundleDOV = zzsVar.DOV(str, string, bundleA03);
                C46784MPq c46784MPqA00 = Ma8.A00(bundleDOV, "getPurchaseHistory()");
                NEj nEj = c46784MPqA00.A01;
                NEj nEj2 = AbstractC47632Mlb.A0D;
                if (nEj != nEj2) {
                    C48736NPk.A06(c48736NPk, nEj, c46784MPqA00.A00, 11);
                    c47887Mpx = new C47887Mpx(nEj, null);
                    break;
                }
                ArrayList<String> stringArrayList = bundleDOV.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = bundleDOV.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = bundleDOV.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                boolean z = false;
                for (int i = 0; i < stringArrayList2.size(); i++) {
                    String strA0t = AbstractC44810L6p.A0t(stringArrayList2, i);
                    String strA0t2 = AbstractC44810L6p.A0t(stringArrayList3, i);
                    NQ8.A09("BillingClient", "Purchase record found for sku : ".concat(String.valueOf(stringArrayList.get(i))));
                    try {
                        PurchaseHistoryRecord purchaseHistoryRecord = new PurchaseHistoryRecord();
                        purchaseHistoryRecord.A00 = strA0t;
                        purchaseHistoryRecord.A01 = strA0t2;
                        JSONObject jSONObjectA18 = C18N.A18(strA0t);
                        purchaseHistoryRecord.A02 = jSONObjectA18;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (TextUtils.isEmpty(jSONObjectA18.optString("token", jSONObjectA18.optString("purchaseToken")))) {
                            NQ8.A0A("BillingClient", "BUG: empty/null token!");
                            z = true;
                        }
                        arrayListA0t.add(purchaseHistoryRecord);
                    } catch (JSONException e) {
                        NQ8.A0B("BillingClient", "Got an exception trying to decode the purchase!", e);
                        NEj nEj3 = AbstractC47632Mlb.A0C;
                        C48736NPk.A06(c48736NPk, nEj3, 51, 11);
                        c47887Mpx = new C47887Mpx(nEj3, null);
                    }
                }
                if (z) {
                    C48736NPk.A06(c48736NPk, AbstractC47632Mlb.A0C, 26, 11);
                }
                string = bundleDOV.getString("INAPP_CONTINUATION_TOKEN");
                NQ8.A09("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                if (TextUtils.isEmpty(string)) {
                    c47887Mpx = new C47887Mpx(nEj2, arrayListA0t);
                    break;
                }
            } catch (RemoteException e2) {
                NQ8.A0B("BillingClient", "Got exception trying to get purchase history, try to reconnect", e2);
                NEj nEj4 = AbstractC47632Mlb.A0E;
                C48736NPk.A06(c48736NPk, nEj4, 59, 11);
                c47887Mpx = new C47887Mpx(nEj4, null);
            }
        }
        this.A01.CNQ(c47887Mpx.A00, c47887Mpx.A01);
        return null;
    }
}
