package com.facebook.payments.paymentmethods.cardform;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class CardFormStyleParamsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public CardFormStyleParamsDeserializer() {
        this.A00 = CardFormStyleParams.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (CardFormStyleParamsDeserializer.class) {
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
                    case -2133663354:
                        if (str.equals("show_card_icon")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormStyleParams.class, "hideCardIcon");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2088075375:
                        if (str.equals("hide_loading_state")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormStyleParams.class, "hideLoadingState");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1057151278:
                        if (str.equals("enable_hub_title")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormStyleParams.class, "enableHubTitleBar");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -951737620:
                        if (str.equals("show_cardholder_name")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormStyleParams.class, "showCardholderNameField");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 110371416:
                        if (str.equals("title")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormStyleParams.class, "title");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 144986712:
                        if (str.equals("save_button_text")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormStyleParams.class, "saveButtonText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 605929566:
                        if (str.equals("should_strip_padding")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormStyleParams.class, "shouldStripPadding");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1127065059:
                        if (str.equals("hide_payments_form_footer_view")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormStyleParams.class, "hidePaymentsFormFooterView");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1415595895:
                        if (str.equals("show_submit_button")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormStyleParams.class, "showSubmitButton");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1459299972:
                        if (str.equals("show_delete_button")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormStyleParams.class, "showDeleteButton");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1727793372:
                        if (str.equals("payments_decorator_params")) {
                            fbJsonFieldA0B = C18Q.A0A(CardFormStyleParams.class, "paymentsDecoratorParams");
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
