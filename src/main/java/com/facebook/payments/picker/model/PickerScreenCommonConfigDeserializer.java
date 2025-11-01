package com.facebook.payments.picker.model;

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
public class PickerScreenCommonConfigDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PickerScreenCommonConfigDeserializer() {
        this.A00 = PickerScreenCommonConfig.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:55:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PickerScreenCommonConfigDeserializer.class) {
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
                    case -62031777:
                        if (str.equals("analytics_params")) {
                            fbJsonFieldA0B = C18Q.A0A(PickerScreenCommonConfig.class, "analyticsParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 110371416:
                        if (str.equals("title")) {
                            fbJsonFieldA0B = C18Q.A0A(PickerScreenCommonConfig.class, "title");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1028733728:
                        if (str.equals("picker_screen_fetcher_params")) {
                            fbJsonFieldA0B = C18Q.A0A(PickerScreenCommonConfig.class, "pickerScreenFetcherParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1331394607:
                        if (str.equals("picker_screen_style")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0D(PickerScreenCommonConfig.class, "pickerScreenStyle");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1375027156:
                        if (str.equals("style_params")) {
                            fbJsonFieldA0B = C18Q.A0A(PickerScreenCommonConfig.class, "styleParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1845730797:
                        if (str.equals("payment_item_type")) {
                            fbJsonFieldA0B = C18Q.A0A(PickerScreenCommonConfig.class, "paymentItemType");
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
