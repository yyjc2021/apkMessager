package p000X;

import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class Nv7 implements OUE {
    public final /* synthetic */ MSg A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ Map A02;
    public final /* synthetic */ InterfaceC89104Dm A03;

    public Nv7(MSg mSg, List list, Map map, InterfaceC89104Dm interfaceC89104Dm) {
        this.A02 = map;
        this.A01 = list;
        this.A00 = mSg;
        this.A03 = interfaceC89104Dm;
    }

    @Override // p000X.OUE
    public final void CQ2(InterfaceC50513OWf interfaceC50513OWf, MI9 mi9, Map map) {
        InterfaceC89104Dm interfaceC89104Dm;
        ArrayList arrayListA1R;
        boolean z = false;
        MGn mGnBAn = interfaceC50513OWf.BAn();
        if (mGnBAn == MGn.A0A) {
            Map map2 = this.A02;
            map2.put("product_status", MessageAvailabilityResponseId$Companion.AVAILABLE);
            Object obj = map2.get("product_price");
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
            Map mapA02 = C07260Aa.A02(obj);
            Object obj2 = map2.get("price_info");
            C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>>");
            Map mapA022 = C07260Aa.A02(obj2);
            for (Object obj3 : this.A01) {
                if (map.containsKey(obj3)) {
                    OYk oYk = (OYk) map.get(obj3);
                    if (oYk == null) {
                        throw AnonymousClass001.A0O();
                    }
                    mapA02.put(obj3, oYk.B7H());
                    List<C46088Lpp> listBGh = oYk.BGh();
                    if (listBGh != null) {
                        arrayListA1R = AnonymousClass177.A1R(listBGh);
                        for (C46088Lpp c46088Lpp : listBGh) {
                            C03R c03rA17 = C18N.A17("formattedPrice", c46088Lpp.A03);
                            C03R c03rA172 = C18N.A17("periodCount", Integer.valueOf(c46088Lpp.A00));
                            C03R c03rA173 = C18N.A17("billingPeriod", c46088Lpp.A06);
                            C03R c03rA174 = C18N.A17("billingPeriodValue", Integer.valueOf(c46088Lpp.A01));
                            String plainString = new BigDecimal(String.valueOf(c46088Lpp.A02 / 1000000.0d)).toPlainString();
                            C24750yX.A0C(plainString);
                            arrayListA1R.add(C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, C18N.A17("price", plainString), C18N.A17("offerID", c46088Lpp.A04)));
                        }
                    } else {
                        arrayListA1R = null;
                    }
                    C03R c03rA175 = C18N.A17("productID", obj3);
                    C03R c03rA176 = C18N.A17("externalProductID", oYk.BEN());
                    C03R c03rA177 = C18N.A17("formattedPrice", oYk.B7H());
                    String plainString2 = new BigDecimal(String.valueOf(oYk.B7I() / 1000000.0d)).toPlainString();
                    C24750yX.A0C(plainString2);
                    mapA022.put(obj3, C05A.A07(c03rA175, c03rA176, c03rA177, C18N.A17("amount", plainString2), C18N.A17("currencyCode", oYk.B7J()), C18N.A17("offers", arrayListA1R)));
                }
            }
            map2.put("status", "FETCHED");
            interfaceC89104Dm = this.A03;
            if (!interfaceC89104Dm.BV1()) {
                return;
            } else {
                z = true;
            }
        } else {
            C47943Mqu c47943Mqu = (C47943Mqu) AbstractC48592NBi.A00.get(mGnBAn);
            Map map3 = this.A02;
            map3.put("fetch_status_error_code", c47943Mqu != null ? c47943Mqu.A00 : "");
            map3.put("fetch_status_error_description", c47943Mqu != null ? c47943Mqu.A01 : "");
            map3.put("product_status", "UNAVAILABLE");
            map3.put("status", "ERROR_IN_FETCH");
            interfaceC89104Dm = this.A03;
            if (!interfaceC89104Dm.BV1()) {
                return;
            }
        }
        interfaceC89104Dm.resumeWith(Boolean.valueOf(z));
    }
}
