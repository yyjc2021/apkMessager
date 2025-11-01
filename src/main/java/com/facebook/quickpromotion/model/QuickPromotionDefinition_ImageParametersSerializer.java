package com.facebook.quickpromotion.model;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class QuickPromotionDefinition_ImageParametersSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new QuickPromotionDefinition_ImageParametersSerializer(), QuickPromotionDefinition.ImageParameters.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        QuickPromotionDefinition.ImageParameters imageParameters = (QuickPromotionDefinition.ImageParameters) obj;
        if (imageParameters == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, imageParameters.uri);
        int i = imageParameters.width;
        c4mk.A16(Property.ICON_TEXT_FIT_WIDTH);
        c4mk.A0q(i);
        int i2 = imageParameters.height;
        c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
        c4mk.A0q(i2);
        float f = imageParameters.scale;
        c4mk.A16("scale");
        c4mk.A0p(f);
        AbstractC39481nm.A0E(c4mk, "name", imageParameters.name);
        c4mk.A0j();
    }
}
