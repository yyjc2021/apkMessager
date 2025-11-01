package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class Nv9 implements OUE {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C45894Lly A02;
    public final /* synthetic */ C48407N3n A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public Nv9(Activity activity, FbUserSession fbUserSession, C45894Lly c45894Lly, C48407N3n c48407N3n, String str, String str2, String str3) {
        this.A03 = c48407N3n;
        this.A05 = str;
        this.A04 = str2;
        this.A02 = c45894Lly;
        this.A01 = fbUserSession;
        this.A06 = str3;
        this.A00 = activity;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 7:
                return "DEVELOPER_PAYLOAD";
            case 8:
                return "ENCODED_ASSETS";
            case 9:
                return "ENCODED_RECEIVERS_IDS";
            case 10:
                return "EXTRA_PAYLOAD";
            case 11:
                return "FUNDING_SUBTYPE";
            case 12:
                return "FUNDING_TYPE";
            case 13:
                return "GIFT_ID";
            case 14:
                return "HORIZON_RETRY";
            case 15:
                return "JSON_PAYLOAD";
            case 16:
                return "OFFER_ID";
            case 17:
                return "OFFER_IDS";
            case 18:
                return "ORIGINAL_TRANSACTION_ID";
            case 19:
                return "PAGE_ID";
            case 20:
                return "PAYEE_ID";
            case 21:
                return "PAYER_ID";
            case 22:
                return "PRE_TRANSFER_PURCHASE_QUOTE_ID";
            case 23:
                return "PRICE_ID";
            case 24:
                return "PRIORITY_SKU";
            default:
                return "PRODUCT_ID";
        }
    }

    @Override // p000X.OUE
    public void CQ2(InterfaceC50513OWf interfaceC50513OWf, MI9 mi9, Map map) {
        HashMap mapA0w = AnonymousClass001.A0w();
        if (interfaceC50513OWf.BAn() == MGn.A0A) {
            String str = this.A05;
            if (map.containsKey(str)) {
                OYk oYk = (OYk) map.get(str);
                mapA0w.put(MJX.A0P.value, oYk.B7H());
                mapA0w.put(MJX.A0Q.value, oYk.B7J());
            }
        }
        C48407N3n c48407N3n = this.A03;
        C48215Mw4 c48215Mw4 = c48407N3n.A06.A09;
        String str2 = c48215Mw4 == null ? "" : c48215Mw4.A0f;
        String str3 = this.A04;
        C45894Lly c45894Lly = this.A02;
        String strA0t = c45894Lly.A0t(1753008747);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        if (str3 != null) {
            builderA0O.put(C24750yX.A04(A00(C0RG.A15)), str3);
        }
        if (strA0t != null) {
            builderA0O.put(C24750yX.A04(A00(C0RG.A0I)), strA0t);
        }
        if (str2 != null) {
            builderA0O.put(C24750yX.A04(A00(C0RG.A0D)), str2);
        }
        String strA0j = AbstractC44811L6q.A0j(builderA0O.build());
        String str4 = this.A05;
        FbUserSession fbUserSession = this.A01;
        BRR brr = new BRR(new C23962BSz(str2, 8), null, EnumC46557MFk.A02, str4, strA0j, str4.startsWith(C18N.A0v(C1CO.A08(), 36883379549963713L)) ? c45894Lly.A0t(-1240813267) : null, new C52792Wy(mapA0w), c45894Lly.getBooleanValue(727842896));
        String str5 = this.A06;
        Activity activity = this.A00;
        HashMap mapA0w2 = AnonymousClass001.A0w();
        AbstractC93744aC.A1M(brr, "purchase_input", mapA0w2);
        AbstractC93744aC.A1M(c45894Lly, "product", mapA0w2);
        ((C104794vW) c48407N3n.A05.get()).BdP(activity, brr, new NvI(fbUserSession, brr, c48407N3n, c45894Lly.A0t(1753008747) != null ? c45894Lly.A0t(1753008747) : "", str5, mapA0w2));
    }
}
