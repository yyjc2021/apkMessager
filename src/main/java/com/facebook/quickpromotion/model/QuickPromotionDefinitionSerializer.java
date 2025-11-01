package com.facebook.quickpromotion.model;

import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class QuickPromotionDefinitionSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new QuickPromotionDefinitionSerializer(), QuickPromotionDefinition.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        QuickPromotionDefinition quickPromotionDefinition = (QuickPromotionDefinition) obj;
        if (quickPromotionDefinition == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "promotion_id", quickPromotionDefinition._promotionId);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "triggers", quickPromotionDefinition.triggers);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "animations", quickPromotionDefinition.animations);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "creatives", quickPromotionDefinition.testCreatives);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "contextual_filters", quickPromotionDefinition.filters);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.booleanFilter, "boolean_filter_root");
        AbstractC39481nm.A0E(c4mk, "title", quickPromotionDefinition.title);
        AbstractC39481nm.A0E(c4mk, "content", quickPromotionDefinition.content);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.imageParams, "image");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.animatedImageParams, "animated_image");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.primaryAction, "primary_action");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.secondaryAction, "secondary_action");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.dismissAction, "dismiss_action");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.socialContext, "social_context");
        AbstractC39481nm.A0E(c4mk, "footer", quickPromotionDefinition.footer);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.template, "template");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.templateParameters, "template_parameters");
        long j = quickPromotionDefinition.priority;
        c4mk.A16("priority");
        c4mk.A0u(j);
        String strA00 = AbstractC93724aA.A00(166);
        int i = quickPromotionDefinition.maxImpressions;
        c4mk.A16(strA00);
        c4mk.A0q(i);
        int i2 = quickPromotionDefinition.viewerImpressions;
        c4mk.A16("viewer_impressions");
        c4mk.A0q(i2);
        long j2 = quickPromotionDefinition.startTime;
        c4mk.A16(TraceFieldType.StartTime);
        c4mk.A0u(j2);
        long j3 = quickPromotionDefinition.endTime;
        c4mk.A16("end_time");
        c4mk.A0u(j3);
        long j4 = quickPromotionDefinition.clientTtlSeconds;
        c4mk.A16("client_ttl_seconds");
        c4mk.A0u(j4);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.instanceLogData, "instance_log_data");
        boolean z = quickPromotionDefinition.isExposureHoldout;
        c4mk.A16("is_exposure_holdout");
        c4mk.A1D(z);
        boolean z2 = quickPromotionDefinition.clientSideDryRun;
        c4mk.A16("client_side_dry_run");
        c4mk.A1D(z2);
        boolean z3 = quickPromotionDefinition.logEligibilityWaterfall;
        c4mk.A16("log_eligibility_waterfall");
        c4mk.A1D(z3);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.brandingImageParams, "branding_image");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.customRenderType, "custom_renderer_type");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickPromotionDefinition.customRenderParams, "custom_renderer_params");
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "bullet_list", quickPromotionDefinition.bulletList);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "attributes", quickPromotionDefinition.getAttributesList());
        c4mk.A0j();
    }
}
