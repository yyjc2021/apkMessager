package com.facebook.photos.creativeediting.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class TextParamsSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new TextParamsSerializer(), TextParams.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        TextParams textParams = (TextParams) obj;
        if (textParams == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "id", textParams.f3808id);
        AbstractC39481nm.A0E(c4mk, "uniqueId", textParams.uniqueId);
        AbstractC39481nm.A0E(c4mk, "text_string", textParams.textString);
        int i = textParams.textColor;
        c4mk.A16("text_color");
        c4mk.A0q(i);
        boolean z = textParams.isSelectable;
        c4mk.A16("isSelectable");
        c4mk.A1D(z);
        boolean z2 = textParams.isFrameItem;
        c4mk.A16("isFrameItem");
        c4mk.A1D(z2);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, textParams.overlayParams, "relative_image_overlay_params");
        c4mk.A0j();
    }
}
