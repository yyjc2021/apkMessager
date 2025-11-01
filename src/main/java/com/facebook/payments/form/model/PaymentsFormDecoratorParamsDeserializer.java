package com.facebook.payments.form.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class PaymentsFormDecoratorParamsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PaymentsFormDecoratorParamsDeserializer() {
        this.A00 = PaymentsFormDecoratorParams.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PaymentsFormDecoratorParamsDeserializer.class) {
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
                    case -1065194757:
                        if (str.equals("should_hide_title_bar")) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsFormDecoratorParams.class, "shouldHideTitleBar");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 168218072:
                        if (str.equals("should_hide_progress_spinner")) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsFormDecoratorParams.class, "shouldHideProgressSpinner");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 605929566:
                        if (str.equals("should_strip_padding")) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsFormDecoratorParams.class, "shouldStripPadding");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 757483180:
                        if (str.equals("should_hide_footer")) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsFormDecoratorParams.class, "shouldHideFooter");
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
