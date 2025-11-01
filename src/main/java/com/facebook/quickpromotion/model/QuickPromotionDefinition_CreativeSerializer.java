package com.facebook.quickpromotion.model;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class QuickPromotionDefinition_CreativeSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new QuickPromotionDefinition_CreativeSerializer(), QuickPromotionDefinition.Creative.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        QuickPromotionDefinition.Creative creative = (QuickPromotionDefinition.Creative) obj;
        if (creative == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "title", creative.title);
        AbstractC39481nm.A0E(c4mk, "content", creative.content);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, creative.imageParams, "image");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, creative.animatedImageParams, "animated_image");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, creative.primaryAction, "primary_action");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, creative.secondaryAction, "secondary_action");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, creative.dismissAction, "dismiss_action");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, creative.socialContext, "social_context");
        AbstractC39481nm.A0E(c4mk, "footer", creative.footer);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, creative.template, "template");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, creative.templateParameters, "template_parameters");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, creative.brandingImageParams, "branding_image");
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "bullet_list", creative.bulletList);
        c4mk.A0j();
    }
}
