package com.facebook.browser.lite.extensions.commercecheckout.models;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class ShopsLiteLineItemSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new ShopsLiteLineItemSerializer(), ShopsLiteLineItem.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        ShopsLiteLineItem shopsLiteLineItem = (ShopsLiteLineItem) obj;
        if (shopsLiteLineItem == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "variantId", shopsLiteLineItem.variantId);
        int i = shopsLiteLineItem.quantity;
        c4mk.A16("quantity");
        c4mk.A0q(i);
        boolean z = shopsLiteLineItem.requiresShipping;
        c4mk.A16("requiresShipping");
        c4mk.A1D(z);
        c4mk.A0j();
    }
}
