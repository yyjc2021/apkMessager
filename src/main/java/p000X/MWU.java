package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* loaded from: classes9.dex */
public final class MWU {
    public FbUserSession A00;

    public void A00(Context context, String str, String str2) {
        String strA01 = AbstractC104534v3.A01();
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("logging_id", strA01);
        mapA0w.put("upl_session_id", strA01);
        mapA0w.put("order_id", str);
        String strA00 = C18M.A00(1242);
        mapA0w.put(strA00, str2);
        mapA0w.put("payment_product_id", "1219923672082963");
        String strA002 = C18M.A00(1241);
        mapA0w.put(strA002, "PAGES_COMMERCE");
        Map mapSingletonMap = Collections.singletonMap("checkout_setup_data", C18N.A10());
        C24750yX.A0C(mapSingletonMap);
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapA0w);
        linkedHashMap.putAll(mapSingletonMap);
        LinkedHashMap linkedHashMapA05 = C05A.A05(linkedHashMap, AbstractC165637oT.A0z("currency_code", "USD", C18N.A17("line_items", C17700kr.A00), C18N.A17("total_amount", ConstantsKt.CAMERA_ID_FRONT)));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA05);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (AbstractC16250gj.A1H("logging_id", strA00, strA002).contains(entryA13.getKey())) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        AbstractC22359AkK.A0m().markerStart(223882692);
        HashMap mapA01 = C3K5.A01(linkedHashMapA05);
        C95914eP c95914ePA0C = C95914eP.A0C();
        C95914eP.A0F(c95914ePA0C);
        C06D.A03(c95914ePA0C.A00.A04, "BloksScreenConfigHelper Factory is not provided!");
        c95914ePA0C.A00.A04.get();
        MJA mja = LG4.A0Y;
        MJ6 mj6 = LG4.A0a;
        Integer num = C0RG.A0C;
        EnumEntries enumEntries = LFq.A01;
        C49946O5f c49946O5fA0a = AbstractC36438HSt.A0a(L7U.A02(mja, mj6, EnumC44982LFw.A08, null, num));
        HXU.A00(context);
        Map mapEmptyMap = Collections.emptyMap();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        mapA0w2.putAll(linkedHashMapA10);
        L7Y.A00(context, c49946O5fA0a, null, null, null, "com.bloks.www.payment.bloks.commerce.checkout.cds.entrypoint", null, arrayListA0t, mapA0w2, mapEmptyMap, mapA01, 223884840, 32, false);
    }
}
