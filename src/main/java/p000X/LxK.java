package p000X;

import com.android.billingclient.api.SkuDetails;
import java.util.List;

/* loaded from: classes9.dex */
public final class LxK extends Nv3 {
    public SkuDetails A00;
    public BTO A01;

    @Override // p000X.OYk
    public String B3d() {
        String str;
        BTO bto = this.A01;
        if (bto != null && (str = bto.A01) != null) {
            return str;
        }
        String strOptString = this.A00.A01.optString("productId");
        C24750yX.A0C(strOptString);
        return strOptString;
    }

    @Override // p000X.OYk
    public String B7H() {
        String strOptString = this.A00.A01.optString("price");
        C24750yX.A0C(strOptString);
        return strOptString;
    }

    @Override // p000X.OYk
    public long B7I() {
        return this.A00.A01.optLong("price_amount_micros");
    }

    @Override // p000X.OYk
    public String B7J() {
        String strOptString = this.A00.A01.optString("price_currency_code");
        C24750yX.A0C(strOptString);
        return strOptString;
    }

    @Override // p000X.OYk
    public C23941BRs B8B() {
        return new C23941BRs((int) (B7I() / 10000), B7J(), 4);
    }

    @Override // p000X.OYk
    public String BEN() {
        String strOptString = this.A00.A01.optString("productId");
        C24750yX.A0C(strOptString);
        return strOptString;
    }

    @Override // p000X.OYk
    public List BGh() {
        return null;
    }
}
