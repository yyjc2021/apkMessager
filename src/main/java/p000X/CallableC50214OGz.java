package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import com.android.billingclient.api.SkuDetails;
import com.google.android.gms.internal.play_billing.zzs;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.OGz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class CallableC50214OGz implements Callable {
    public /* synthetic */ C48736NPk A00;
    public /* synthetic */ InterfaceC50437OSq A01;
    public /* synthetic */ String A02;
    public /* synthetic */ List A03;

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0095, code lost:
    
        r5.A04.DNo(r2, r5.A00);
        r7 = null;
        r3 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x013b, code lost:
    
        throw p000X.AnonymousClass001.A0L("SKU cannot be empty.");
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        String strA07;
        int iA02;
        Bundle bundleDOf;
        PN9 pn9A00;
        C48736NPk c48736NPk = this.A00;
        String str = this.A02;
        List list = this.A03;
        InterfaceC50437OSq interfaceC50437OSq = this.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = list.size();
        int i = 0;
        loop0: while (true) {
            if (i >= size) {
                strA07 = "";
                iA02 = 0;
                break;
            }
            int i2 = i + 20;
            int i3 = i2;
            if (i2 > size) {
                i3 = size;
            }
            ArrayList<String> arrayListA0v = AnonymousClass001.A0v(list.subList(i, i3));
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putStringArrayList("ITEM_ID_LIST", arrayListA0v);
            String str2 = c48736NPk.A05;
            bundleA0G.putString("playBillingLibraryVersion", str2);
            try {
                if (c48736NPk.A0A) {
                    zzs zzsVar = c48736NPk.A0M;
                    C48736NPk.A03(c48736NPk);
                    int i4 = c48736NPk.A00;
                    boolean z = c48736NPk.A03.A00;
                    Bundle bundleA0G2 = C18N.A0G();
                    if (i4 >= 9) {
                        bundleA0G2.putString("playBillingLibraryVersion", str2);
                        if (z) {
                            bundleA0G2.putBoolean("enablePendingPurchases", true);
                        }
                    }
                    bundleDOf = zzsVar.DOi(bundleA0G, bundleA0G2, str, 10);
                } else {
                    zzs zzsVar2 = c48736NPk.A0M;
                    C48736NPk.A03(c48736NPk);
                    bundleDOf = zzsVar2.DOf(bundleA0G, str);
                }
                strA07 = "Item is unavailable for purchase.";
                if (bundleDOf == null) {
                    NQ8.A0A("BillingClient", "querySkuDetailsAsync got null sku details list");
                    pn9A00 = NH8.A00(AbstractC47632Mlb.A01, 44, 8);
                    break;
                }
                if (bundleDOf.containsKey("DETAILS_LIST")) {
                    ArrayList<String> stringArrayList = bundleDOf.getStringArrayList("DETAILS_LIST");
                    if (stringArrayList == null) {
                        NQ8.A0A("BillingClient", "querySkuDetailsAsync got null response list");
                        pn9A00 = NH8.A00(AbstractC47632Mlb.A01, 46, 8);
                        break;
                    }
                    for (int i5 = 0; i5 < stringArrayList.size(); i5++) {
                        String strA0t = AbstractC44810L6p.A0t(stringArrayList, i5);
                        try {
                            SkuDetails skuDetails = new SkuDetails();
                            skuDetails.A00 = strA0t;
                            JSONObject jSONObjectA18 = C18N.A18(strA0t);
                            skuDetails.A01 = jSONObjectA18;
                            if (TextUtils.isEmpty(jSONObjectA18.optString("productId"))) {
                                break loop0;
                            }
                            if (TextUtils.isEmpty(jSONObjectA18.optString("type"))) {
                                throw AnonymousClass001.A0L("SkuType cannot be empty.");
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            NQ8.A09("BillingClient", "Got sku details: ".concat(skuDetails.toString()));
                            arrayListA0t.add(skuDetails);
                        } catch (JSONException e) {
                            NQ8.A0B("BillingClient", "Got a JSON exception trying to decode SkuDetails.", e);
                            strA07 = "Error trying to decode SkuDetails.";
                            NEj nEj = AbstractC47632Mlb.A00;
                            C48736NPk.A06(c48736NPk, NEj.A00("Error trying to decode SkuDetails.", 6), 47, 8);
                            arrayListA0t = null;
                            iA02 = 6;
                            NEj nEj2 = AbstractC47632Mlb.A00;
                            interfaceC50437OSq.CUr(NEj.A00(strA07, iA02), arrayListA0t);
                            return null;
                        }
                    }
                    i = i2;
                } else {
                    iA02 = NQ8.A02(bundleDOf, "BillingClient");
                    strA07 = NQ8.A07(bundleDOf, "BillingClient");
                    if (iA02 != 0) {
                        NQ8.A0A("BillingClient", AbstractC10760Rg.A0V("getSkuDetails() failed. Response code: ", iA02));
                        NEj nEj3 = AbstractC47632Mlb.A00;
                        C48736NPk.A06(c48736NPk, NEj.A00(strA07, iA02), 23, 8);
                    } else {
                        NQ8.A0A("BillingClient", "getSkuDetails() returned a bundle with neither an error nor a detail list.");
                        NEj nEj4 = AbstractC47632Mlb.A00;
                        C48736NPk.A06(c48736NPk, NEj.A00(strA07, 6), 45, 8);
                    }
                }
            } catch (Exception e2) {
                NQ8.A0B("BillingClient", "querySkuDetailsAsync got a remote exception (try to reconnect).", e2);
                C48736NPk.A06(c48736NPk, AbstractC47632Mlb.A0E, 43, 8);
                strA07 = "Service connection is disconnected.";
                iA02 = -1;
                arrayListA0t = null;
            }
        }
    }
}
