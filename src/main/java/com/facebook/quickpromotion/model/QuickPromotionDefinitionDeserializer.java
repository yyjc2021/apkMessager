package com.facebook.quickpromotion.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.base.Throwables;
import java.util.List;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AbstractC64452vz;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class QuickPromotionDefinitionDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public QuickPromotionDefinitionDeserializer() {
        this.A00 = QuickPromotionDefinition.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (QuickPromotionDefinitionDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -2128825123:
                        if (str.equals("viewer_impressions")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "viewerImpressions");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2023995028:
                        if (str.equals("is_exposure_holdout")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "isExposureHoldout");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1955699443:
                        if (str.equals("contextual_filters")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(QuickPromotionDefinition.class.getDeclaredField("filters"), QuickPromotionDefinition.ContextualFilter.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1862727917:
                        if (str.equals("primary_action")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "primaryAction");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1686912076:
                        if (str.equals("custom_renderer_params")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "customRenderParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1573145462:
                        if (str.equals(TraceFieldType.StartTime)) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "startTime");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1421463617:
                        if (str.equals("animated_image")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "animatedImageParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1406027381:
                        if (str.equals("dismiss_action")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "dismissAction");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1355819589:
                        if (str.equals("bullet_list")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(QuickPromotionDefinition.class.getDeclaredField("bulletList"), QuickPromotionDefinition.BulletListItem.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1321546630:
                        if (str.equals("template")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0D(QuickPromotionDefinition.class, "template");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1268861541:
                        if (str.equals("footer")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "footer");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1210777416:
                        if (str.equals("client_ttl_seconds")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "clientTtlSeconds");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1165461084:
                        if (str.equals("priority")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "priority");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1121150257:
                        if (str.equals("template_parameters")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "templateParameters");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -823445795:
                        if (str.equals("social_context")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "socialContext");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -809327579:
                        if (str.equals("log_eligibility_waterfall")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "logEligibilityWaterfall");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -650943441:
                        if (str.equals("instance_log_data")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "instanceLogData");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -5095583:
                        if (str.equals("secondary_action")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "secondaryAction");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 100313435:
                        if (str.equals("image")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "imageParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 110371416:
                        if (str.equals("title")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "title");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 314070383:
                        if (str.equals("animations")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(QuickPromotionDefinition.class.getDeclaredField("animations"), QuickPromotionDefinition.Animation.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 405645655:
                        if (str.equals("attributes")) {
                            fbJsonFieldA0B = FbJsonField.jsonField(QuickPromotionDefinition.class.getDeclaredMethod("readAttributes", List.class), QuickPromotionDefinition.Attribute.class, (AbstractC64452vz) null);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 598509220:
                        if (str.equals("creatives")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(QuickPromotionDefinition.class.getDeclaredField("testCreatives"), QuickPromotionDefinition.Creative.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 951530617:
                        if (str.equals("content")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "content");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1148364722:
                        if (str.equals("boolean_filter_root")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "booleanFilter");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1503093179:
                        if (str.equals("triggers")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(QuickPromotionDefinition.class.getDeclaredField("triggers"), InterstitialTrigger.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1567100136:
                        if (str.equals("custom_renderer_type")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0D(QuickPromotionDefinition.class, "customRenderType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1588509999:
                        if (str.equals(AbstractC93724aA.A00(166))) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "maxImpressions");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1645244183:
                        if (str.equals("branding_image")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "brandingImageParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1725551537:
                        if (str.equals("end_time")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "endTime");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1949701891:
                        if (str.equals("client_side_dry_run")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "clientSideDryRun");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1962741303:
                        if (str.equals("promotion_id")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.class, "_promotionId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
