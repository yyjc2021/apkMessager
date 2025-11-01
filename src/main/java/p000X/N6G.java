package p000X;

import android.os.Bundle;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;

/* loaded from: classes9.dex */
public final class N6G {
    public static LTH A00(CardFormParams cardFormParams) {
        if (PaymentItemType.A0J == cardFormParams.AeC().paymentItemType) {
            Ly5 ly5 = new Ly5();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("card_form_params", cardFormParams);
            ly5.setArguments(bundleA0G);
            return ly5;
        }
        LTH lth = new LTH();
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G2.putParcelable("card_form_params", cardFormParams);
        lth.setArguments(bundleA0G2);
        return lth;
    }
}
