package com.facebook.payments.paymentmethods.cardform;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;
import p000X.ECK;

/* loaded from: classes9.dex */
public class CardFormCommonParamsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public CardFormCommonParamsDeserializer() {
        this.A00 = CardFormCommonParams.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (CardFormCommonParamsDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -2100900547:
                        if (str.equals("new_credit_card_option")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormCommonParams.class, "newCreditCardOption");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1803846005:
                        if (str.equals("card_form_analytics_params")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormCommonParams.class, "cardFormAnalyticsParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1454619572:
                        if (str.equals("fb_payment_card")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormCommonParams.class, "fbPaymentCard");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -580699387:
                        if (str.equals("card_form_style")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0D(CardFormCommonParams.class, "cardFormStyle");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 307792959:
                        if (str.equals("should_not_submit_form_on_done_click")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormCommonParams.class, "shouldNotSubmitFormOnDoneClick");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 806697984:
                        if (str.equals("card_form_style_params")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormCommonParams.class, "cardFormStyleParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1589278162:
                        if (str.equals("billing_country")) {
                            fbJsonFieldA0B = ECK.A0K(CardFormCommonParams.class, "setBillingCountry", new Class[]{String.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1750624197:
                        if (str.equals("hide_country_selector")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormCommonParams.class, "hideCountrySelector");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1845730797:
                        if (str.equals("payment_item_type")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormCommonParams.class, "paymentItemType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2067673356:
                        if (str.equals("show_only_errored_field_in_edit_mode")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormCommonParams.class, "showOnlyErroredFields");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
