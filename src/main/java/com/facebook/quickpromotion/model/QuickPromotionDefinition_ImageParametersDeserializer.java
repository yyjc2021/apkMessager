package com.facebook.quickpromotion.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.base.Throwables;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class QuickPromotionDefinition_ImageParametersDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public QuickPromotionDefinition_ImageParametersDeserializer() {
        this.A00 = QuickPromotionDefinition.ImageParameters.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (QuickPromotionDefinition_ImageParametersDeserializer.class) {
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
                    case -1221029593:
                        if (str.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.ImageParameters.class, Property.ICON_TEXT_FIT_HEIGHT);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 116076:
                        if (str.equals(TraceFieldType.Uri)) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.ImageParameters.class, TraceFieldType.Uri);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.ImageParameters.class, "name");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 109250890:
                        if (str.equals("scale")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.ImageParameters.class, "scale");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 113126854:
                        if (str.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.ImageParameters.class, Property.ICON_TEXT_FIT_WIDTH);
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
