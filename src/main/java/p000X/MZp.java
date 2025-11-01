package p000X;

import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.paymentmethods.model.PayPalJwtToken;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* loaded from: classes9.dex */
public final class MZp {
    public C45074LNr A00;
    public Map A01;

    public void A00(CurrencyAmount currencyAmount) {
        if (currencyAmount != null) {
            this.A00.A0E("raw_amount", currencyAmount.A01.toString());
            this.A00.A0E("currency", currencyAmount.A00);
        }
    }

    public void A01(MLA mla) {
        if (mla != null) {
            this.A00.A0E("flow_step", mla.mValue);
        }
    }

    public void A02(ML3 ml3) {
        if (ml3 != null) {
            this.A00.A0E("screen_element", ml3.mValue);
        }
    }

    public void A03(PaymentMethod paymentMethod) {
        if (paymentMethod != null) {
            if (!(paymentMethod instanceof PayPalJwtToken)) {
                this.A00.A0E("credential_id", paymentMethod.getId());
            }
            ML4 ml4BLQ = paymentMethod.BLQ();
            if (ml4BLQ != null) {
                this.A00.A0E("credential_type", ml4BLQ.mValue);
            }
        }
    }

    public void A04(ImmutableList immutableList) {
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            StringBuilder sbA0o = AnonymousClass001.A0o("[");
            while (it.hasNext()) {
                sbA0o.append(((User) it.next()).A17);
                if (it.hasNext()) {
                    sbA0o.append(',');
                    sbA0o.append(' ');
                }
            }
            this.A00.A0E("target_user_ids", C18P.A0p(sbA0o));
        }
    }

    public void A05(String str) {
        this.A00.A0E("custom_event_name", str);
    }

    public void A06(String str) {
        this.A00.A0E("memo_text", str);
    }

    public void A07(String str) {
        this.A00.A0E(AbstractC165597oP.A00(103), str);
    }

    public void A08(String str) {
        this.A00.A0E("transfer_id", str);
    }

    @Deprecated
    public void A09(String str) {
        this.A00.A0E("theme_id", str);
    }

    public void A0A(String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return;
        }
        this.A00.A0E("theme_key", str);
    }

    public void A0B(boolean z) {
        this.A00.A0G("has_payment_method", z);
    }
}
