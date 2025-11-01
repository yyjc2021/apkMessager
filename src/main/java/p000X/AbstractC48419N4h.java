package p000X;

import com.fbpay.w3c.CardDetails;
import java.util.List;
import java.util.Map;

/* renamed from: X.N4h */
/* loaded from: classes9.dex */
public abstract class AbstractC48419N4h {
    public static List A00(CardDetails cardDetails) {
        C24750yX.A0G(cardDetails, 0);
        return AbstractC12100Xa.A0m(A01(new BSQ(cardDetails.A0A, cardDetails.A0C, String.valueOf(cardDetails.A04), String.valueOf(cardDetails.A05), null, 0)).keySet());
    }

    public static final Map A01(BSQ bsq) {
        return C05A.A0D(C18N.A17("cc-number", bsq.A00), C18N.A17("cc-csc", bsq.A01), C18N.A17("cc-exp-month", bsq.A03), C18N.A17("cc-exp-year", bsq.A04), C18N.A17("cc-exp", bsq.A02));
    }
}
