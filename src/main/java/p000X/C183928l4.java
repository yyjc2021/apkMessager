package p000X;

import com.facebook.payments.currency.CurrencyAmount;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8l4 */
/* loaded from: classes5.dex */
public final class C183928l4 {
    public final C1D3 A00 = (C1D3) C272118f.A01(16469);

    public String A00(CurrencyAmount currencyAmount) {
        return currencyAmount.A03(C0RG.A00, this.A00.A04());
    }

    @NeverInline
    public String A01(CurrencyAmount currencyAmount, Integer num) {
        return currencyAmount.A03(num, this.A00.A04());
    }
}
