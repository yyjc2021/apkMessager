package com.facebook.browser.lite.extensions.commercecheckout.models;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes11.dex */
public class ShopsLiteContentModelSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new ShopsLiteContentModelSerializer(), ShopsLiteContentModel.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        ShopsLiteContentModel shopsLiteContentModel = (ShopsLiteContentModel) obj;
        if (shopsLiteContentModel == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "fallbackCheckoutUrl", shopsLiteContentModel.fallbackCheckoutUrl);
        AbstractC39481nm.A0E(c4mk, "sourceUrl", shopsLiteContentModel.sourceUrl);
        AbstractC39481nm.A0E(c4mk, "merchantDomain", shopsLiteContentModel.merchantDomain);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "lineItems", shopsLiteContentModel.lineItems);
        AbstractC39481nm.A0E(c4mk, "visitToken", shopsLiteContentModel.visitToken);
        c4mk.A0j();
    }
}
