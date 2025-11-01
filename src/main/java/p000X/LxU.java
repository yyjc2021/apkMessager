package p000X;

import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class LxU extends C7TU {
    public OYk A00;
    public final long A01;
    public final Purchase A02;
    public final BT1 A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final List A0B;
    public final List A0C;
    public final boolean A0D;

    public LxU(Purchase purchase) {
        boolean z;
        C24750yX.A0G(purchase, 1);
        this.A02 = purchase;
        String strOptString = purchase.A02.optString("developerPayload");
        C24750yX.A0C(strOptString);
        this.A05 = strOptString;
        String strOptString2 = purchase.A02.optString("orderId");
        this.A06 = TextUtils.isEmpty(strOptString2) ? null : strOptString2;
        String str = purchase.A00;
        C24750yX.A0C(str);
        this.A07 = str;
        C24750yX.A0C(purchase.A02.optString("packageName"));
        this.A0B = Purchase.A00(purchase);
        this.A04 = purchase.A02.optInt("purchaseState", 1) != 4 ? C0RG.A01 : C0RG.A00;
        this.A01 = purchase.A02.optLong("purchaseTime");
        JSONObject jSONObject = purchase.A02;
        String strOptString3 = jSONObject.optString("token", jSONObject.optString("purchaseToken"));
        C24750yX.A0C(strOptString3);
        this.A08 = strOptString3;
        purchase.A02.optInt("quantity", 1);
        String str2 = purchase.A01;
        C24750yX.A0C(str2);
        this.A09 = str2;
        this.A0D = purchase.A02.optBoolean("acknowledged", true);
        purchase.A02.optBoolean("autoRenewing");
        this.A0C = Purchase.A00(purchase);
        Object obj = Purchase.A00(purchase).get(0);
        C24750yX.A0C(obj);
        this.A0A = (String) obj;
        JSONObject jSONObject2 = purchase.A02;
        String strA00 = AbstractC93724aA.A00(1454);
        String strOptString4 = jSONObject2.optString(strA00);
        String strOptString5 = jSONObject2.optString("obfuscatedProfileId");
        if (strOptString4 == null && strOptString5 == null) {
            strOptString5 = null;
            z = false;
        } else {
            z = true;
        }
        String str3 = z ? strOptString5 : null;
        String strOptString6 = jSONObject2.optString(strA00);
        this.A03 = new BT1(str3, (strOptString6 == null && jSONObject2.optString("obfuscatedProfileId") == null) ? null : strOptString6, 11);
    }

    @Override // p000X.C7TU
    public int A00() {
        return 7;
    }

    @Override // p000X.C7TU
    public long A01() {
        return this.A01;
    }

    @Override // p000X.C7TU
    public BT1 A02() {
        return this.A03;
    }

    @Override // p000X.C7TU
    public OYk A03() {
        return this.A00;
    }

    @Override // p000X.C7TU
    public Integer A04() {
        return this.A04;
    }

    @Override // p000X.C7TU
    public String A05() {
        return this.A05;
    }

    @Override // p000X.C7TU
    public String A06() {
        return this.A06;
    }

    @Override // p000X.C7TU
    public String A07() {
        return this.A07;
    }

    @Override // p000X.C7TU
    public String A08() {
        return this.A08;
    }

    @Override // p000X.C7TU
    public String A09() {
        return this.A09;
    }

    @Override // p000X.C7TU
    public String A0A() {
        return this.A0A;
    }

    @Override // p000X.C7TU
    public void A0B(OYk oYk) {
        this.A00 = oYk;
    }

    @Override // p000X.C7TU
    public boolean A0C() {
        return this.A0D;
    }
}
