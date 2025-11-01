package com.facebook.graphql.enums;

import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C18O;

/* loaded from: classes11.dex */
public class GraphQLNmorPaymentProviderEnumSet {
    public static Set A00;

    static {
        String[] strArr = new String[38];
        System.arraycopy(new String[]{"PAGSEGURO", "PAYMAYA", "PAYPAL", "PAYPRO", "REDE", "SBI", "STONE", "STRIPE", "TOKEN_BRAINTREE", "TOKEN_DISCOVER", "TWO_C_TWO_P"}, C18O.A1X(new String[]{"AXIS", "BDO", "BIM", "BNPL_KLARNA_VIRTUAL_CARD", "BYOG_CIELO", "BYOG_PAYPAL", "BYOG_PAYPAL_MARKETPLACE", "BYOG_PAYPAL_TOKEN", "BYOG_STRIPE", "BYOG_STRIPE_LITE", "FACEBOOK", "FB_SPEC_MOCK", "FISERV", "GCASH", "GETNET", "HDFC", "ICICI", "JIO", "MANAGED_MERCHANT", "MANAGED_STRIPE", "MERCADO_PAGO", "META_HPP_MOCK", "MIDTRANS", "MOCK", "NONE", "NON_NATIVE", "O3P_STRIPE_P4P"}, strArr) ? 1 : 0, strArr, 27, 11);
        A00 = AnonymousClass001.A0y(strArr);
    }

    public static Set getSet() {
        return A00;
    }
}
