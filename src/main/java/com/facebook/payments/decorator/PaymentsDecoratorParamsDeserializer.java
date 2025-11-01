package com.facebook.payments.decorator;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class PaymentsDecoratorParamsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PaymentsDecoratorParamsDeserializer() {
        this.A00 = PaymentsDecoratorParams.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PaymentsDecoratorParamsDeserializer.class) {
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
                    case -1033986203:
                        if (str.equals("payments_title_bar_title_style")) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsDecoratorParams.class, "paymentsTitleBarTitleStyle");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -147913483:
                        if (str.equals("is_full_screen_modal")) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsDecoratorParams.class, "isFullScreenModal");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 641836149:
                        if (str.equals("payments_title_bar_button_text")) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsDecoratorParams.class, "paymentsTitleBarButtonText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 678249457:
                        if (str.equals("payments_pay_button_text")) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsDecoratorParams.class, "paymentsPayBarButtonText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 968017006:
                        if (str.equals("payments_decorator_animation")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0D(PaymentsDecoratorParams.class, "paymentsDecoratorAnimation");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2118900812:
                        if (str.equals("payments_title_bar_style")) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsDecoratorParams.class, "paymentsTitleBarStyle");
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
