package com.facebook.quickpromotion.model;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class QuickPromotionDefinition_ContextualFilterSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new QuickPromotionDefinition_ContextualFilterSerializer(), QuickPromotionDefinition.ContextualFilter.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        QuickPromotionDefinition.ContextualFilter contextualFilter = (QuickPromotionDefinition.ContextualFilter) obj;
        if (contextualFilter == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, contextualFilter.type, "type");
        boolean z = contextualFilter._passIfNotSupported;
        c4mk.A16("passes_if_not_client_supported");
        c4mk.A1D(z);
        AbstractC39481nm.A0E(c4mk, "value", contextualFilter._value);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, contextualFilter.extraData, "extra_data");
        c4mk.A0j();
    }
}
