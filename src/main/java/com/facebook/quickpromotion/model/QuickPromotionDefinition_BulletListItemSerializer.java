package com.facebook.quickpromotion.model;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class QuickPromotionDefinition_BulletListItemSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new QuickPromotionDefinition_BulletListItemSerializer(), QuickPromotionDefinition.BulletListItem.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        QuickPromotionDefinition.BulletListItem bulletListItem = (QuickPromotionDefinition.BulletListItem) obj;
        if (bulletListItem == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "title", bulletListItem.title);
        AbstractC39481nm.A0E(c4mk, "subtitle", bulletListItem.subtitle);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, bulletListItem.icon, "icon");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, bulletListItem.dark_icon, "dark_icon");
        c4mk.A0j();
    }
}
