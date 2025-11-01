package p000X;

import com.facebook.payments.cart.model.SimpleCartItem;
import com.facebook.payments.currency.CurrencyAmount;
import java.util.ArrayList;

/* renamed from: X.MyQ */
/* loaded from: classes9.dex */
public final class C48273MyQ {
    public final ArrayList A00 = AnonymousClass001.A0t();

    public void A00(SimpleCartItem simpleCartItem) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A00;
            if (i >= arrayList.size()) {
                arrayList.add(simpleCartItem);
                return;
            }
            SimpleCartItem simpleCartItem2 = (SimpleCartItem) arrayList.get(i);
            String str = simpleCartItem2.A04;
            if (str.equals(simpleCartItem.A04)) {
                MHQ mhq = simpleCartItem2.A02;
                String str2 = simpleCartItem2.A08;
                CurrencyAmount currencyAmount = simpleCartItem2.A03;
                String str3 = simpleCartItem2.A07;
                String str4 = simpleCartItem2.A06;
                int i2 = simpleCartItem2.A00;
                arrayList.set(i, new SimpleCartItem(mhq, currencyAmount, str, simpleCartItem2.A05, str4, str3, str2, i2 + simpleCartItem.A00, simpleCartItem2.A01));
                return;
            }
            i++;
        }
    }
}
