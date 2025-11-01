package com.facebook.quickpromotion.model;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class QuickPromotionDefinition_AnimationSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new QuickPromotionDefinition_AnimationSerializer(), QuickPromotionDefinition.Animation.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        QuickPromotionDefinition.Animation animation = (QuickPromotionDefinition.Animation) obj;
        if (animation == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "set_slug", animation.setSlug);
        AbstractC39481nm.A0E(c4mk, "asset_url", animation.assetUrl);
        AbstractC39481nm.A0E(c4mk, "mode", animation.mode);
        AbstractC39481nm.A0E(c4mk, "name", animation.name);
        AbstractC39481nm.A0E(c4mk, "id", animation.f3814id);
        c4mk.A0j();
    }
}
