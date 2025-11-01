package p000X;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.MZi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46987MZi {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public List A06;
    public List A07;
    public JSONObject A08;

    public C48127MuF A00() {
        List list = this.A07;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (C48127MuF) C18N.A0p(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C46987MZi) {
            return TextUtils.equals(this.A00, ((C46987MZi) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        List list = this.A06;
        String string = this.A08.toString();
        String strValueOf = String.valueOf(list);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ProductDetails{jsonString='");
        sbA0k.append(this.A00);
        sbA0k.append("', parsedJson=");
        sbA0k.append(string);
        sbA0k.append(", productId='");
        sbA0k.append(this.A01);
        sbA0k.append("', productType='");
        sbA0k.append(this.A02);
        sbA0k.append("', title='");
        sbA0k.append(this.A03);
        sbA0k.append("', productDetailsToken='");
        sbA0k.append(this.A04);
        sbA0k.append("', subscriptionOfferDetails=");
        return AbstractC165647oU.A0b(strValueOf, sbA0k);
    }
}
