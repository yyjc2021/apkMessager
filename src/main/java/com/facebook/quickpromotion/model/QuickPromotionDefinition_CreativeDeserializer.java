package com.facebook.quickpromotion.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class QuickPromotionDefinition_CreativeDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public QuickPromotionDefinition_CreativeDeserializer() {
        this.A00 = QuickPromotionDefinition.Creative.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (QuickPromotionDefinition_CreativeDeserializer.class) {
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
                    case -1862727917:
                        if (str.equals("primary_action")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Creative.class, "primaryAction");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1421463617:
                        if (str.equals("animated_image")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Creative.class, "animatedImageParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1406027381:
                        if (str.equals("dismiss_action")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Creative.class, "dismissAction");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1355819589:
                        if (str.equals("bullet_list")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(QuickPromotionDefinition.Creative.class.getDeclaredField("bulletList"), QuickPromotionDefinition.BulletListItem.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1321546630:
                        if (str.equals("template")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0D(QuickPromotionDefinition.Creative.class, "template");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1268861541:
                        if (str.equals("footer")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Creative.class, "footer");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1121150257:
                        if (str.equals("template_parameters")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Creative.class, "templateParameters");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -823445795:
                        if (str.equals("social_context")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Creative.class, "socialContext");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -5095583:
                        if (str.equals("secondary_action")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Creative.class, "secondaryAction");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 100313435:
                        if (str.equals("image")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Creative.class, "imageParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 110371416:
                        if (str.equals("title")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Creative.class, "title");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 951530617:
                        if (str.equals("content")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Creative.class, "content");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1645244183:
                        if (str.equals("branding_image")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Creative.class, "brandingImageParams");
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
