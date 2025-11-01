package com.facebook.quickpromotion.model;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class QuickPromotionDefinition_ActionSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new QuickPromotionDefinition_ActionSerializer(), QuickPromotionDefinition.Action.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        QuickPromotionDefinition.Action action = (QuickPromotionDefinition.Action) obj;
        if (action == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, action.style, "style");
        AbstractC39481nm.A0E(c4mk, "title", action.title);
        AbstractC39481nm.A0E(c4mk, "url", action.url);
        int i = action.limit;
        c4mk.A16("limit");
        c4mk.A0q(i);
        boolean z = action.dismissPromotion;
        c4mk.A16("dismiss_promotion");
        c4mk.A1D(z);
        c4mk.A0j();
    }
}
