package p000X;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.android.billingclient.api.ProxyBillingActivity;
import com.android.billingclient.api.SkuDetails;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LxT extends N3m implements E8V {
    public final EnumC46653MKf A00;
    public final String A01;
    public final /* synthetic */ Activity A02;
    public final /* synthetic */ MR6 A03;
    public final /* synthetic */ NGU A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LxT(Activity activity, MR6 mr6, OYR oyr, NGU ngu, E8V e8v) {
        super(oyr, ngu, e8v);
        this.A03 = mr6;
        this.A04 = ngu;
        this.A02 = activity;
        this.A00 = EnumC46653MKf.LAUNCH_BILLING_FLOW;
        this.A01 = mr6.A01.BEN();
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f4  */
    @Override // p000X.N3m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A04(Object obj) {
        NEj nEjA00;
        String strOptString;
        String strOptString2;
        int i;
        PN9 pn9A00;
        long j;
        Future futureA01;
        int i2;
        ArrayList<String> arrayListA0u;
        ArrayList<String> arrayListA0u2;
        boolean z;
        String strOptString3;
        Intent intent;
        int i3;
        E8V e8v = (E8V) obj;
        C24750yX.A0G(e8v, 0);
        C48736NPk c48736NPk = this.A04.A01;
        Activity activity = this.A02;
        C48154Muo c48154Muo = this.A03.A00;
        if (c48736NPk.A0L == null || c48736NPk.A0L.A01 == null) {
            nEjA00 = AbstractC47632Mlb.A02;
            C48736NPk.A06(c48736NPk, nEjA00, 12, 2);
        } else {
            if (c48736NPk.A08()) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.addAll(c48154Muo.A04);
                MD9 md9 = c48154Muo.A01;
                Iterator it = arrayListA0t.iterator();
                SkuDetails skuDetails = (SkuDetails) (it.hasNext() ? it.next() : null);
                Iterator<E> it2 = md9.iterator();
                C46781MPn c46781MPn = (C46781MPn) (it2.hasNext() ? it2.next() : null);
                if (skuDetails != null) {
                    strOptString = skuDetails.A01.optString("productId");
                    strOptString2 = skuDetails.A01.optString("type");
                } else {
                    C46987MZi c46987MZi = c46781MPn.A00;
                    strOptString = c46987MZi.A01;
                    strOptString2 = c46987MZi.A02;
                }
                if (strOptString2.equals("subs") && !c48736NPk.A07) {
                    NQ8.A0A("BillingClient", "Current client doesn't support subscriptions.");
                    nEjA00 = AbstractC47632Mlb.A0G;
                    C48736NPk.A06(c48736NPk, nEjA00, 9, 2);
                    C48736NPk.A04(c48736NPk, nEjA00);
                } else if (c48154Muo.A02 == null && c48154Muo.A03 == null) {
                    C27206Cqb c27206Cqb = c48154Muo.A00;
                    if (c27206Cqb.A02 != null || c27206Cqb.A00 != 0 || c48154Muo.A05) {
                    }
                } else {
                    if (c48736NPk.A08) {
                        if (arrayListA0t.size() > 1 && !c48736NPk.A0D) {
                            NQ8.A0A("BillingClient", "Current client doesn't support multi-item purchases.");
                            i = 19;
                            nEjA00 = AbstractC47632Mlb.A0I;
                        } else if (md9.isEmpty() || c48736NPk.A0E) {
                            if (c48736NPk.A08) {
                                boolean z2 = c48736NPk.A09;
                                boolean z3 = c48736NPk.A03.A00;
                                String str = c48736NPk.A05;
                                Bundle bundleA0G = C18N.A0G();
                                bundleA0G.putString("playBillingLibraryVersion", str);
                                int i4 = c48154Muo.A00.A00;
                                if (i4 != 0) {
                                    bundleA0G.putInt("prorationMode", i4);
                                }
                                if (!TextUtils.isEmpty(c48154Muo.A02)) {
                                    bundleA0G.putString("accountId", c48154Muo.A02);
                                }
                                if (!TextUtils.isEmpty(c48154Muo.A03)) {
                                    bundleA0G.putString("obfuscatedProfileId", c48154Muo.A03);
                                }
                                if (!TextUtils.isEmpty(null)) {
                                    bundleA0G.putStringArrayList("skusToReplace", AnonymousClass001.A0v(AbstractC93744aC.A0y(null)));
                                }
                                if (!TextUtils.isEmpty(c48154Muo.A00.A01)) {
                                    bundleA0G.putString("oldSkuPurchaseToken", c48154Muo.A00.A01);
                                }
                                if (!TextUtils.isEmpty(null)) {
                                    bundleA0G.putString("oldSkuPurchaseId", null);
                                }
                                if (!TextUtils.isEmpty(c48154Muo.A00.A02)) {
                                    bundleA0G.putString("originalExternalTransactionId", c48154Muo.A00.A02);
                                }
                                if (!TextUtils.isEmpty(null)) {
                                    bundleA0G.putString("paymentsPurchaseParams", null);
                                }
                                if (z2 && z3) {
                                    bundleA0G.putBoolean("enablePendingPurchases", true);
                                }
                                if (arrayListA0t.isEmpty()) {
                                    arrayListA0u = AnonymousClass001.A0u(AnonymousClass001.A05(md9));
                                    arrayListA0u2 = AnonymousClass001.A0u(AnonymousClass001.A05(md9));
                                    ArrayList<String> arrayListA0t2 = AnonymousClass001.A0t();
                                    ArrayList<String> arrayListA0t3 = AnonymousClass001.A0t();
                                    ArrayList<String> arrayListA0t4 = AnonymousClass001.A0t();
                                    for (int i5 = 0; i5 < md9.size(); i5++) {
                                        C46781MPn c46781MPn2 = (C46781MPn) md9.get(i5);
                                        C46987MZi c46987MZi2 = c46781MPn2.A00;
                                        if (!c46987MZi2.A04.isEmpty()) {
                                            arrayListA0t2.add(c46987MZi2.A04);
                                        }
                                        arrayListA0t3.add(c46781MPn2.A01);
                                        if (!TextUtils.isEmpty(c46987MZi2.A05)) {
                                            arrayListA0t4.add(c46987MZi2.A05);
                                        }
                                        if (i5 > 0) {
                                            arrayListA0u.add(((C46781MPn) md9.get(i5)).A00.A01);
                                            arrayListA0u2.add(((C46781MPn) md9.get(i5)).A00.A02);
                                        }
                                    }
                                    bundleA0G.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayListA0t3);
                                    if (!arrayListA0t2.isEmpty()) {
                                        bundleA0G.putStringArrayList("skuDetailsTokens", arrayListA0t2);
                                    }
                                    if (!arrayListA0t4.isEmpty()) {
                                        bundleA0G.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayListA0t4);
                                    }
                                    if (!arrayListA0u.isEmpty()) {
                                        bundleA0G.putStringArrayList("additionalSkus", arrayListA0u);
                                        bundleA0G.putStringArrayList("additionalSkuTypes", arrayListA0u2);
                                    }
                                    if (bundleA0G.containsKey("SKU_OFFER_ID_TOKEN_LIST")) {
                                    }
                                    if (skuDetails != null) {
                                        if (c46781MPn != null) {
                                        }
                                        z = false;
                                        if (!TextUtils.isEmpty(null)) {
                                        }
                                        intent = activity.getIntent();
                                        if (intent == null) {
                                        }
                                        if (c48736NPk.A0E) {
                                        }
                                    }
                                } else {
                                    ArrayList<String> arrayListA0t5 = AnonymousClass001.A0t();
                                    ArrayList<String> arrayListA0t6 = AnonymousClass001.A0t();
                                    ArrayList<String> arrayListA0t7 = AnonymousClass001.A0t();
                                    ArrayList<Integer> arrayListA0t8 = AnonymousClass001.A0t();
                                    ArrayList<String> arrayListA0t9 = AnonymousClass001.A0t();
                                    Iterator it3 = arrayListA0t.iterator();
                                    boolean z4 = false;
                                    boolean z5 = false;
                                    boolean zA1N = false;
                                    boolean z6 = false;
                                    while (it3.hasNext()) {
                                        SkuDetails skuDetails2 = (SkuDetails) it3.next();
                                        if (!skuDetails2.A01.optString("skuDetailsToken").isEmpty()) {
                                            arrayListA0t5.add(skuDetails2.A01.optString("skuDetailsToken"));
                                        }
                                        JSONObject jSONObject = skuDetails2.A01;
                                        String strOptString4 = jSONObject.optString("offerIdToken");
                                        if (strOptString4.isEmpty()) {
                                            strOptString4 = jSONObject.optString("offer_id_token");
                                        }
                                        String strOptString5 = skuDetails2.A01.optString("offer_id");
                                        int iOptInt = skuDetails2.A01.optInt("offer_type");
                                        String strOptString6 = skuDetails2.A01.optString("serializedDocid");
                                        arrayListA0t6.add(strOptString4);
                                        z4 |= !TextUtils.isEmpty(strOptString4);
                                        arrayListA0t7.add(strOptString5);
                                        z5 |= !TextUtils.isEmpty(strOptString5);
                                        AnonymousClass001.A1J(arrayListA0t8, iOptInt);
                                        zA1N |= AnonymousClass001.A1N(iOptInt);
                                        z6 |= !TextUtils.isEmpty(strOptString6);
                                        arrayListA0t9.add(strOptString6);
                                    }
                                    if (!arrayListA0t5.isEmpty()) {
                                        bundleA0G.putStringArrayList("skuDetailsTokens", arrayListA0t5);
                                    }
                                    if (z4) {
                                        bundleA0G.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayListA0t6);
                                    }
                                    if (z5) {
                                        bundleA0G.putStringArrayList("SKU_OFFER_ID_LIST", arrayListA0t7);
                                    }
                                    if (zA1N) {
                                        bundleA0G.putIntegerArrayList("SKU_OFFER_TYPE_LIST", arrayListA0t8);
                                    }
                                    if (z6) {
                                        bundleA0G.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayListA0t9);
                                    }
                                    if (arrayListA0t.size() > 1) {
                                        arrayListA0u = AnonymousClass001.A0u(ECF.A06(arrayListA0t));
                                        arrayListA0u2 = AnonymousClass001.A0u(ECF.A06(arrayListA0t));
                                        for (int i6 = 1; i6 < arrayListA0t.size(); i6++) {
                                            arrayListA0u.add(((SkuDetails) arrayListA0t.get(i6)).A01.optString("productId"));
                                            arrayListA0u2.add(((SkuDetails) arrayListA0t.get(i6)).A01.optString("type"));
                                        }
                                        bundleA0G.putStringArrayList("additionalSkus", arrayListA0u);
                                        bundleA0G.putStringArrayList("additionalSkuTypes", arrayListA0u2);
                                    }
                                    if (bundleA0G.containsKey("SKU_OFFER_ID_TOKEN_LIST") || c48736NPk.A0B) {
                                        if (skuDetails != null || TextUtils.isEmpty(skuDetails.A01.optString("packageName"))) {
                                            if (c46781MPn != null) {
                                                C46987MZi c46987MZi3 = c46781MPn.A00;
                                                if (!TextUtils.isEmpty(c46987MZi3.A08.optString("packageName"))) {
                                                    strOptString3 = c46987MZi3.A08.optString("packageName");
                                                }
                                            }
                                            z = false;
                                            if (!TextUtils.isEmpty(null)) {
                                                bundleA0G.putString("accountName", null);
                                            }
                                            intent = activity.getIntent();
                                            if (intent == null) {
                                                NQ8.A0A("BillingClient", "Activity's intent is null.");
                                            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                                                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                                                bundleA0G.putString("proxyPackage", stringExtra);
                                                try {
                                                    bundleA0G.putString("proxyPackageVersion", c48736NPk.A01.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                                                } catch (PackageManager.NameNotFoundException unused) {
                                                    bundleA0G.putString("proxyPackageVersion", "package not found");
                                                }
                                            }
                                            if (c48736NPk.A0E && !md9.isEmpty()) {
                                                i3 = 17;
                                            } else if (c48736NPk.A0C || !z) {
                                                i3 = 6;
                                                if (c48736NPk.A09) {
                                                    i3 = 9;
                                                }
                                            } else {
                                                i3 = 15;
                                            }
                                            OH0 oh0 = new OH0();
                                            oh0.A02 = c48736NPk;
                                            oh0.A00 = i3;
                                            oh0.A04 = strOptString;
                                            oh0.A05 = strOptString2;
                                            oh0.A03 = c48154Muo;
                                            oh0.A01 = bundleA0G;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            Handler handler = c48736NPk.A02;
                                            j = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                                            futureA01 = C48736NPk.A01(handler, c48736NPk, null, oh0, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                                            i2 = 78;
                                        } else {
                                            strOptString3 = skuDetails.A01.optString("packageName");
                                        }
                                        bundleA0G.putString("skuPackageName", strOptString3);
                                        z = true;
                                        if (!TextUtils.isEmpty(null)) {
                                        }
                                        intent = activity.getIntent();
                                        if (intent == null) {
                                        }
                                        if (c48736NPk.A0E) {
                                            if (c48736NPk.A0C) {
                                                i3 = 6;
                                                if (c48736NPk.A09) {
                                                }
                                                OH0 oh02 = new OH0();
                                                oh02.A02 = c48736NPk;
                                                oh02.A00 = i3;
                                                oh02.A04 = strOptString;
                                                oh02.A05 = strOptString2;
                                                oh02.A03 = c48154Muo;
                                                oh02.A01 = bundleA0G;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                Handler handler2 = c48736NPk.A02;
                                                j = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                                                futureA01 = C48736NPk.A01(handler2, c48736NPk, null, oh02, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                                                i2 = 78;
                                            }
                                        }
                                    } else {
                                        i = 21;
                                        nEjA00 = AbstractC47632Mlb.A0J;
                                    }
                                }
                            } else {
                                OGw oGw = new OGw();
                                oGw.A00 = c48736NPk;
                                oGw.A01 = strOptString;
                                oGw.A02 = strOptString2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                Handler handler3 = c48736NPk.A02;
                                j = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                                futureA01 = C48736NPk.A01(handler3, c48736NPk, null, oGw, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                                i2 = 80;
                            }
                            try {
                                if (futureA01 == null) {
                                    nEjA00 = AbstractC47632Mlb.A0E;
                                    C48736NPk.A06(c48736NPk, nEjA00, 25, 2);
                                } else {
                                    Bundle bundle = (Bundle) futureA01.get(j, TimeUnit.MILLISECONDS);
                                    int iA02 = NQ8.A02(bundle, "BillingClient");
                                    String strA07 = NQ8.A07(bundle, "BillingClient");
                                    if (iA02 != 0) {
                                        NQ8.A0A("BillingClient", AbstractC10760Rg.A0V("Unable to buy item, Error response code: ", iA02));
                                        NEj nEj = AbstractC47632Mlb.A00;
                                        nEjA00 = NEj.A00(strA07, iA02);
                                        if (bundle != null) {
                                            i2 = 23;
                                        }
                                        C48736NPk.A06(c48736NPk, nEjA00, i2, 2);
                                    } else {
                                        Intent intentA0E = C18N.A0E(activity, ProxyBillingActivity.class);
                                        intentA0E.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
                                        activity.startActivity(intentA0E);
                                        nEjA00 = AbstractC47632Mlb.A0D;
                                    }
                                }
                                C48736NPk.A04(c48736NPk, nEjA00);
                            } catch (CancellationException | TimeoutException e) {
                                NQ8.A0B("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                i = 4;
                                nEjA00 = AbstractC47632Mlb.A0F;
                            } catch (Exception e2) {
                                NQ8.A0B("BillingClient", "Exception while launching billing flow. Try to reconnect", e2);
                                nEjA00 = AbstractC47632Mlb.A0E;
                                C48736NPk.A06(c48736NPk, nEjA00, 5, 2);
                                C48736NPk.A04(c48736NPk, nEjA00);
                            }
                        } else {
                            NQ8.A0A("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                            i = 20;
                            nEjA00 = AbstractC47632Mlb.A0K;
                        }
                    } else {
                        NQ8.A0A("BillingClient", "Current client doesn't support extra params for buy intent.");
                        i = 18;
                        nEjA00 = AbstractC47632Mlb.A0A;
                    }
                    pn9A00 = NH8.A00(nEjA00, i, 2);
                }
            } else {
                nEjA00 = AbstractC47632Mlb.A0E;
                pn9A00 = NH8.A00(nEjA00, 2, 2);
            }
            c48736NPk.A04.DNo(pn9A00, c48736NPk.A00);
            C48736NPk.A04(c48736NPk, nEjA00);
        }
        C24750yX.A0C(nEjA00);
        MGn mGnA01 = N6B.A01(nEjA00.A00);
        C24750yX.A0G(mGnA01, 0);
        int iA00 = N6B.A00(mGnA01);
        Integer numValueOf = Integer.valueOf(iA00);
        String str2 = nEjA00.A01;
        C24750yX.A0C(str2);
        e8v.CBS(new Nv2(NEj.A00(str2, numValueOf != null ? iA00 : 0)));
    }

    @Override // p000X.E8V
    public void CBS(InterfaceC50513OWf interfaceC50513OWf) {
        C24750yX.A0G(interfaceC50513OWf, 0);
        A03(interfaceC50513OWf, new C29977E3s(interfaceC50513OWf, 19));
    }
}
