package p000X;

import com.facebook.iorg.common.upsell.model.ZeroPromoParams;
import com.facebook.iorg.common.upsell.server.UpsellDialogScreenContent;
import com.facebook.iorg.common.upsell.server.UpsellPromo;
import com.facebook.iorg.common.upsell.server.ZeroPromoResult;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.R4c, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54401R4c implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "ZeroBuyPromoMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ZeroPromoParams zeroPromoParams = (ZeroPromoParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("enc_phone", zeroPromoParams.A01);
        mapA0w.put("promo_id", zeroPromoParams.A02);
        mapA0w.put("location", AbstractC57475So8.A00(zeroPromoParams.A00));
        mapA0w.put("format", "json");
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            arrayListA0t.add(new BasicNameValuePair(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13)));
        }
        return new C864740u(C0RG.A01, "zeroBuyPromo", "GET", "method/mobile.zeroBuyPromo", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        ZeroPromoResult.Page page;
        UpsellPromo upsellPromo;
        ImmutableList immutableListBuild;
        UpsellDialogScreenContent upsellDialogScreenContent;
        c867842a.A03();
        JSONObject jSONObjectA18 = C18N.A18(c867842a.A01().toString());
        String strOptString = jSONObjectA18.optString("status");
        String strOptString2 = jSONObjectA18.optString("description");
        JSONObject jSONObjectOptJSONObject = jSONObjectA18.optJSONObject("page");
        if (jSONObjectOptJSONObject == null) {
            page = new ZeroPromoResult.Page();
        } else {
            String strOptString3 = jSONObjectOptJSONObject.optString("title");
            String strOptString4 = jSONObjectOptJSONObject.optString("content");
            String strOptString5 = jSONObjectOptJSONObject.optString("top_message");
            String strOptString6 = jSONObjectOptJSONObject.optString("message");
            String strOptString7 = jSONObjectOptJSONObject.optString("button_text");
            page = new ZeroPromoResult.Page();
            page.A03 = strOptString3;
            page.A01 = strOptString4;
            page.A04 = strOptString5;
            page.A02 = strOptString6;
            page.A00 = strOptString7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectA18.optJSONObject("loan");
        if (jSONObjectOptJSONObject2 == null) {
            upsellPromo = null;
        } else {
            String strOptString8 = jSONObjectOptJSONObject2.optString("name");
            String strOptString9 = jSONObjectOptJSONObject2.optString("short_name");
            String strOptString10 = jSONObjectOptJSONObject2.optString("desc");
            String strOptString11 = jSONObjectOptJSONObject2.optString("code");
            String strOptString12 = jSONObjectOptJSONObject2.optString("price");
            boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("is_loan");
            boolean zOptBoolean2 = jSONObjectOptJSONObject2.optBoolean("current_promo");
            String strOptString13 = jSONObjectOptJSONObject2.optString("buy_url");
            String strOptString14 = jSONObjectOptJSONObject2.optString("purchase_button_text");
            String strOptString15 = jSONObjectOptJSONObject2.optString("extra_confirm_text");
            String strOptString16 = jSONObjectOptJSONObject2.optString("conf_detail");
            upsellPromo = new UpsellPromo();
            upsellPromo.A05 = strOptString8;
            upsellPromo.A08 = strOptString9;
            upsellPromo.A03 = strOptString10;
            upsellPromo.A01 = strOptString11;
            upsellPromo.A06 = strOptString12;
            upsellPromo.A0A = zOptBoolean;
            upsellPromo.A09 = zOptBoolean2;
            upsellPromo.A00 = strOptString13;
            upsellPromo.A07 = strOptString14;
            upsellPromo.A04 = strOptString15;
            upsellPromo.A02 = strOptString16;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectA18.optJSONArray("pages");
        if (jSONArrayOptJSONArray == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject3 == null) {
                    upsellDialogScreenContent = new UpsellDialogScreenContent();
                } else {
                    String strOptString17 = jSONObjectOptJSONObject3.optString("title");
                    String strOptString18 = jSONObjectOptJSONObject3.optString("content");
                    String strOptString19 = jSONObjectOptJSONObject3.optString("primary_button");
                    String strOptString20 = jSONObjectOptJSONObject3.optString("secondary_button");
                    String strOptString21 = jSONObjectOptJSONObject3.optString("third_button");
                    upsellDialogScreenContent = new UpsellDialogScreenContent();
                    upsellDialogScreenContent.A04 = strOptString17;
                    upsellDialogScreenContent.A00 = strOptString18;
                    upsellDialogScreenContent.A01 = strOptString19;
                    upsellDialogScreenContent.A02 = strOptString20;
                    upsellDialogScreenContent.A03 = strOptString21;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                builder.add((Object) upsellDialogScreenContent);
            }
            immutableListBuild = builder.build();
        }
        ZeroPromoResult zeroPromoResult = new ZeroPromoResult();
        zeroPromoResult.A04 = strOptString;
        zeroPromoResult.A03 = strOptString2;
        zeroPromoResult.A01 = page;
        zeroPromoResult.A00 = upsellPromo;
        zeroPromoResult.A02 = immutableListBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return zeroPromoResult;
    }
}
