package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.zzs;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.OGv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class CallableC50212OGv implements Callable {
    public /* synthetic */ C48736NPk A00;
    public /* synthetic */ InterfaceC50433OSm A01;
    public /* synthetic */ MOG A02;

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0316, code lost:
    
        throw p000X.AnonymousClass001.A0L("Product type cannot be empty.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ca, code lost:
    
        p000X.AbstractC48727NNs.A04(null, "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d5, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fd, code lost:
    
        p000X.C48736NPk.A06(r12, p000X.AbstractC47632Mlb.A01, r1, 7);
        r2 = 4;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() throws JSONException {
        String strA07;
        int iA02;
        int i;
        zzs zzsVar;
        int i2;
        Bundle bundleA04;
        int i3;
        ArrayList arrayListA0t;
        C48736NPk c48736NPk = this.A00;
        MOG mog = this.A02;
        InterfaceC50433OSm interfaceC50433OSm = this.A01;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        String str = ((C46782MPo) C18N.A0p(mog.A00)).A01;
        MD9 md9 = mog.A00;
        int size = md9.size();
        int i4 = 0;
        loop0: while (true) {
            if (i4 >= size) {
                strA07 = "";
                iA02 = 0;
                break;
            }
            int i5 = i4 + 20;
            int i6 = i5;
            if (i6 > size) {
                i6 = size;
            }
            ArrayList arrayListA0v = AnonymousClass001.A0v(md9.subList(i4, i6));
            ArrayList<String> arrayListA0t3 = AnonymousClass001.A0t();
            int size2 = arrayListA0v.size();
            for (int i7 = 0; i7 < size2; i7++) {
                arrayListA0t3.add(((C46782MPo) arrayListA0v.get(i7)).A00);
            }
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putStringArrayList("ITEM_ID_LIST", arrayListA0t3);
            String str2 = c48736NPk.A05;
            bundleA0G.putString("playBillingLibraryVersion", str2);
            try {
                zzsVar = c48736NPk.A0M;
                i2 = true != c48736NPk.A0H ? 17 : 20;
                C48736NPk.A03(c48736NPk);
                if (TextUtils.isEmpty(null)) {
                    C48736NPk.A03(c48736NPk);
                }
                if (TextUtils.isEmpty(null)) {
                    C48736NPk.A03(c48736NPk);
                }
                if (TextUtils.isEmpty(null)) {
                    C48736NPk.A03(c48736NPk);
                }
                bundleA04 = ECH.A04("playBillingLibraryVersion", str2);
                bundleA04.putBoolean("enablePendingPurchases", true);
                bundleA04.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
                ArrayList<String> arrayListA0t4 = AnonymousClass001.A0t();
                ArrayList<String> arrayListA0t5 = AnonymousClass001.A0t();
                int size3 = arrayListA0v.size();
                boolean z = false;
                for (int i8 = 0; i8 < size3; i8++) {
                    C46782MPo c46782MPo = (C46782MPo) arrayListA0v.get(i8);
                    arrayListA0t4.add(null);
                    z |= !TextUtils.isEmpty(null);
                    if (c46782MPo.A01.equals("first_party")) {
                        break loop0;
                    }
                }
                if (z) {
                    bundleA04.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayListA0t4);
                }
                if (!arrayListA0t5.isEmpty()) {
                    bundleA04.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayListA0t5);
                }
                i = 7;
            } catch (Exception e) {
                e = e;
                i = 7;
            }
            try {
                Bundle bundleDOi = zzsVar.DOi(bundleA0G, bundleA04, str, i2);
                strA07 = "Item is unavailable for purchase.";
                if (bundleDOi == null) {
                    NQ8.A0A("BillingClient", "queryProductDetailsAsync got empty product details response.");
                    i3 = 44;
                    break;
                }
                if (bundleDOi.containsKey("DETAILS_LIST")) {
                    ArrayList<String> stringArrayList = bundleDOi.getStringArrayList("DETAILS_LIST");
                    if (stringArrayList == null) {
                        NQ8.A0A("BillingClient", "queryProductDetailsAsync got null response list");
                        i3 = 46;
                        break;
                    }
                    for (int i9 = 0; i9 < stringArrayList.size(); i9++) {
                        String strA0t = AbstractC44810L6p.A0t(stringArrayList, i9);
                        try {
                            C46987MZi c46987MZi = new C46987MZi();
                            c46987MZi.A00 = strA0t;
                            JSONObject jSONObjectA18 = C18N.A18(strA0t);
                            c46987MZi.A08 = jSONObjectA18;
                            String strOptString = jSONObjectA18.optString("productId");
                            c46987MZi.A01 = strOptString;
                            String strOptString2 = jSONObjectA18.optString("type");
                            c46987MZi.A02 = strOptString2;
                            if (TextUtils.isEmpty(strOptString)) {
                                throw AnonymousClass001.A0L("Product id cannot be empty.");
                            }
                            if (TextUtils.isEmpty(strOptString2)) {
                                break loop0;
                            }
                            c46987MZi.A03 = jSONObjectA18.optString("title");
                            jSONObjectA18.optString("name");
                            jSONObjectA18.optString("description");
                            jSONObjectA18.optString("packageDisplayName");
                            jSONObjectA18.optString("iconUrl");
                            c46987MZi.A04 = jSONObjectA18.optString("skuDetailsToken");
                            c46987MZi.A05 = jSONObjectA18.optString("serializedDocid");
                            JSONArray jSONArrayOptJSONArray = jSONObjectA18.optJSONArray("subscriptionOfferDetails");
                            if (jSONArrayOptJSONArray != null) {
                                arrayListA0t = AnonymousClass001.A0t();
                                int iA09 = 0;
                                while (iA09 < jSONArrayOptJSONArray.length()) {
                                    JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(iA09);
                                    MU9 mu9 = new MU9();
                                    jSONObject.optString("basePlanId");
                                    String strOptString3 = jSONObject.optString("offerId");
                                    MOI moi = null;
                                    if (true == strOptString3.isEmpty()) {
                                        strOptString3 = null;
                                    }
                                    mu9.A02 = strOptString3;
                                    mu9.A03 = jSONObject.getString("offerIdToken");
                                    JSONArray jSONArray = jSONObject.getJSONArray("pricingPhases");
                                    MOF mof = new MOF();
                                    ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                                    if (jSONArray != null) {
                                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                                            if (jSONObjectOptJSONObject != null) {
                                                arrayListA0t6.add(new C48155Mup(jSONObjectOptJSONObject));
                                            }
                                        }
                                    }
                                    mof.A00 = arrayListA0t6;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    mu9.A00 = mof;
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("installmentPlanDetails");
                                    if (jSONObjectOptJSONObject2 != null) {
                                        jSONObjectOptJSONObject2.getInt("commitmentPaymentsCount");
                                        jSONObjectOptJSONObject2.optInt("subsequentCommitmentPaymentsCount");
                                    }
                                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("transitionPlanDetails");
                                    if (jSONObjectOptJSONObject3 != null) {
                                        moi = new MOI();
                                        jSONObjectOptJSONObject3.getString("productId");
                                        jSONObjectOptJSONObject3.optString("title");
                                        jSONObjectOptJSONObject3.optString("name");
                                        jSONObjectOptJSONObject3.optString("description");
                                        jSONObjectOptJSONObject3.optString("basePlanId");
                                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("pricingPhase");
                                        moi.A00 = jSONObjectOptJSONObject4 == null ? null : new C48155Mup(jSONObjectOptJSONObject4);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                    mu9.A01 = moi;
                                    ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("offerTags");
                                    if (jSONArrayOptJSONArray2 != null) {
                                        for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                                            AbstractC44813L6s.A1B(arrayListA0t7, jSONArrayOptJSONArray2, i11);
                                        }
                                    }
                                    mu9.A04 = arrayListA0t7;
                                    iA09 = ECK.A09(mu9, arrayListA0t, iA09);
                                }
                            } else {
                                arrayListA0t = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? AnonymousClass001.A0t() : null;
                            }
                            c46987MZi.A06 = arrayListA0t;
                            JSONObject jSONObjectOptJSONObject5 = c46987MZi.A08.optJSONObject("oneTimePurchaseOfferDetails");
                            JSONArray jSONArrayOptJSONArray3 = c46987MZi.A08.optJSONArray("oneTimePurchaseOfferDetailsList");
                            ArrayList arrayListA0t8 = AnonymousClass001.A0t();
                            if (jSONArrayOptJSONArray3 != null) {
                                for (int i12 = 0; i12 < jSONArrayOptJSONArray3.length(); i12++) {
                                    arrayListA0t8.add(new C48127MuF(jSONArrayOptJSONArray3.getJSONObject(i12)));
                                }
                            } else if (jSONObjectOptJSONObject5 != null) {
                                arrayListA0t8.add(new C48127MuF(jSONObjectOptJSONObject5));
                            } else {
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                NQ8.A09("BillingClient", "Got product details: ".concat(c46987MZi.toString()));
                                arrayListA0t2.add(c46987MZi);
                            }
                            c46987MZi.A07 = arrayListA0t8;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            NQ8.A09("BillingClient", "Got product details: ".concat(c46987MZi.toString()));
                            arrayListA0t2.add(c46987MZi);
                        } catch (JSONException e2) {
                            NQ8.A0B("BillingClient", "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e2);
                            strA07 = "Error trying to decode SkuDetails.";
                            NEj nEj = AbstractC47632Mlb.A00;
                            C48736NPk.A06(c48736NPk, NEj.A00("Error trying to decode SkuDetails.", 6), 47, 7);
                            iA02 = 6;
                            NEj nEj2 = AbstractC47632Mlb.A00;
                            interfaceC50433OSm.CMj(NEj.A00(strA07, iA02), arrayListA0t2);
                            return null;
                        }
                    }
                    i4 = i5;
                } else {
                    iA02 = NQ8.A02(bundleDOi, "BillingClient");
                    strA07 = NQ8.A07(bundleDOi, "BillingClient");
                    if (iA02 != 0) {
                        NQ8.A0A("BillingClient", AbstractC10760Rg.A0V("getSkuDetails() failed for queryProductDetailsAsync. Response code: ", iA02));
                        NEj nEj3 = AbstractC47632Mlb.A00;
                        C48736NPk.A06(c48736NPk, NEj.A00(strA07, iA02), 23, 7);
                    } else {
                        NQ8.A0A("BillingClient", "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.");
                        NEj nEj4 = AbstractC47632Mlb.A00;
                        C48736NPk.A06(c48736NPk, NEj.A00(strA07, 6), 45, 7);
                    }
                }
            } catch (Exception e3) {
                e = e3;
                NQ8.A0B("BillingClient", "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                C48736NPk.A06(c48736NPk, AbstractC47632Mlb.A0C, 43, i);
                strA07 = "An internal error occurred.";
                iA02 = 6;
                NEj nEj22 = AbstractC47632Mlb.A00;
                interfaceC50433OSm.CMj(NEj.A00(strA07, iA02), arrayListA0t2);
                return null;
            }
        }
    }
}
