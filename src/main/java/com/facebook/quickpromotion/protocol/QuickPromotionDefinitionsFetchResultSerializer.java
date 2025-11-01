package com.facebook.quickpromotion.protocol;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes2.dex */
public class QuickPromotionDefinitionsFetchResultSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new QuickPromotionDefinitionsFetchResultSerializer(), QuickPromotionDefinitionsFetchResult.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        QuickPromotionDefinitionsFetchResult quickPromotionDefinitionsFetchResult = (QuickPromotionDefinitionsFetchResult) obj;
        if (quickPromotionDefinitionsFetchResult == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "promotions", quickPromotionDefinitionsFetchResult.quickPromotionDefinitions);
        c4mk.A0j();
    }
}
