package p000X;

import android.os.Parcelable;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.paypal.PaypalFundingOptionData;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nvj */
/* loaded from: classes9.dex */
public final class C49725Nvj implements OUJ {
    public final /* synthetic */ C45147LTb A00;

    public C49725Nvj(C45147LTb c45147LTb) {
        this.A00 = c45147LTb;
    }

    @Override // p000X.OUJ
    public void Bug(C58462jc c58462jc) {
        CurrencyAmount currencyAmountA0j;
        CurrencyAmount currencyAmountA0j2;
        OWj oWj = this.A00.A04;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String strA0t = c58462jc.A0t(1845434661);
        C2N6.A07(strA0t, "id");
        String strA0l = c58462jc.A0l();
        C2N6.A07(strA0l, "name");
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, -1422887516, 103802029);
        if (ht4A0J == null) {
            currencyAmountA0j = null;
        } else {
            Parcelable.Creator creator = CurrencyAmount.CREATOR;
            currencyAmountA0j = AbstractC44812L6r.A0j(ht4A0J.A0t(-1413853096), AbstractC44810L6p.A0l(ht4A0J));
        }
        HashSet hashSetA0e = AbstractC93764aE.A0e("totalAmount", hashSetA0x, hashSetA0x);
        HT4 ht4A0J2 = C18N.A0J(c58462jc, C58462jc.class, -576957429, 103802029);
        if (ht4A0J2 == null) {
            currencyAmountA0j2 = null;
        } else {
            Parcelable.Creator creator2 = CurrencyAmount.CREATOR;
            currencyAmountA0j2 = AbstractC44812L6r.A0j(ht4A0J2.A0t(-1413853096), AbstractC44810L6p.A0l(ht4A0J2));
        }
        HashSet hashSetA13 = AbstractC22362AkN.A13("feeAmount", hashSetA0e);
        PaypalFundingOptionData paypalFundingOptionData = new PaypalFundingOptionData();
        paypalFundingOptionData.A00 = currencyAmountA0j2;
        C2N6.A07(strA0t, "id");
        paypalFundingOptionData.A02 = strA0t;
        C2N6.A07(strA0l, "name");
        paypalFundingOptionData.A03 = strA0l;
        paypalFundingOptionData.A01 = currencyAmountA0j;
        paypalFundingOptionData.A04 = Collections.unmodifiableSet(hashSetA13);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        oWj.CXv(paypalFundingOptionData);
    }
}
