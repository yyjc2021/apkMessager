package com.facebook.quickpromotion.model;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class QuickPromotionDefinition_FilterClauseSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new QuickPromotionDefinition_FilterClauseSerializer(), QuickPromotionDefinition.FilterClause.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        QuickPromotionDefinition.FilterClause filterClause = (QuickPromotionDefinition.FilterClause) obj;
        if (filterClause == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, filterClause.type, "type");
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "filters", filterClause.filters);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "clauses", filterClause.clauses);
        c4mk.A0j();
    }
}
