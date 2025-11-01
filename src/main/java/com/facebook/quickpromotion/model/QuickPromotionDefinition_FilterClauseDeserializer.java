package com.facebook.quickpromotion.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class QuickPromotionDefinition_FilterClauseDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public QuickPromotionDefinition_FilterClauseDeserializer() {
        this.A00 = QuickPromotionDefinition.FilterClause.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (QuickPromotionDefinition_FilterClauseDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                int iHashCode = str.hashCode();
                if (iHashCode == -854547461) {
                    if (str.equals("filters")) {
                        fbJsonFieldA0B = AbstractC44814L6t.A0E(QuickPromotionDefinition.FilterClause.class.getDeclaredField("filters"), QuickPromotionDefinition.ContextualFilter.class);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 3575610) {
                    if (iHashCode == 853680356 && str.equals("clauses")) {
                        fbJsonFieldA0B = AbstractC44814L6t.A0E(QuickPromotionDefinition.FilterClause.class.getDeclaredField("clauses"), QuickPromotionDefinition.FilterClause.class);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("type")) {
                        fbJsonFieldA0B = AbstractC44814L6t.A0D(QuickPromotionDefinition.FilterClause.class, "type");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
