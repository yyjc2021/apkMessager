package p000X;

import com.google.common.collect.ImmutableMap;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class N6A {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final double A00(String str, double d) throws NumberFormatException {
        int i;
        C24750yX.A0G(str, 0);
        ImmutableMap immutableMap = (ImmutableMap) TKS.A00.get(AbstractC93754aD.A0t(str));
        if (immutableMap == null) {
            i = 2;
        } else {
            if (!immutableMap.containsKey("offset")) {
                throw C18N.A0k();
            }
            String strA1A = AbstractC165607oQ.A1A(immutableMap, "offset");
            if (strA1A == null) {
                throw AnonymousClass001.A0O();
            }
            int i2 = Integer.parseInt(strA1A);
            if (i2 == 1) {
                i = 0;
            } else if (i2 != 100) {
                if (i2 == 1000) {
                    i = 3;
                } else {
                    if (i2 != 10000) {
                        throw AbstractC10760Rg.A05("Invalid offset value: ", ". Supported are [1,100,1000,10000]", i2);
                    }
                    i = 4;
                }
            }
        }
        return new BigDecimal(d).setScale(i, RoundingMode.HALF_UP).doubleValue();
    }

    public static final JSONObject A01(C0NH c0nh, C45658Lhs c45658Lhs) {
        C24750yX.A0I(c45658Lhs, c0nh);
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("isConsumed", c45658Lhs.getBooleanValue(-1302800547));
            String strA0t = c45658Lhs.A0t(1612888564);
            if (strA0t == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            jSONObjectA15.put("paymentID", strA0t);
            if (((C45656Lhq) c45658Lhs.A0L(-309474065, C45656Lhq.class, -854356140)) != null) {
                C45656Lhq c45656Lhq = (C45656Lhq) c45658Lhs.A0L(-309474065, C45656Lhq.class, -854356140);
                C24750yX.A0F(c45656Lhq);
                String strA0t2 = c45656Lhq.A0t(1753008747);
                if (strA0t2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                jSONObjectA15.put("productID", strA0t2);
            }
            jSONObjectA15.put("purchaseTime", c45658Lhs.getIntValue(-1323827381));
            String strA0t3 = c45658Lhs.A0t(110541305);
            if (strA0t3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            jSONObjectA15.put("purchaseToken", strA0t3);
            String strA0t4 = c45658Lhs.A0t(1991322732);
            if (strA0t4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            jSONObjectA15.put("signedRequest", strA0t4);
            if (c45658Lhs.A0t(-419101159) != null) {
                jSONObjectA15.put("developerPayload", c45658Lhs.A0t(-419101159));
            }
            C45657Lhr c45657Lhr = (C45657Lhr) c45658Lhs.A0L(-577859320, C45657Lhr.class, 784456673);
            if (c45657Lhr == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String strA0l = AbstractC44810L6p.A0l(c45657Lhr);
            if (strA0l == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            String strA0t5 = c45657Lhr.A0t(-565489467);
            if (strA0t5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            jSONObjectA152.put("amount", String.valueOf(A00(strA0l, Double.parseDouble(strA0t5) / 100.0d)));
            jSONObjectA152.put("currency", strA0l);
            jSONObjectA15.put("purchasePrice", jSONObjectA152);
            jSONObjectA15.put("paymentActionType", c45658Lhs.A0t(1858466538));
            jSONObjectA15.put("purchasePlatform", (SVG) c45658Lhs.A0h(SVG.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1188603377));
            return jSONObjectA15;
        } catch (Exception e) {
            c0nh.softReport("DCP", "Exception while serializing purchase model", e);
            return null;
        }
    }
}
