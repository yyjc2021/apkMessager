package com.facebook.graphql.query;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.IOException;
import java.util.Map;
import p000X.AbstractC39461ni;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.C0RU;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.M39;
import p000X.M3A;

/* loaded from: classes9.dex */
public class GraphQlQueryParamSetDeserializer extends JsonDeserializer {
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        GraphQlQueryParamSet graphQlQueryParamSet = null;
        while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02) {
            try {
                if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                    String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                    Preconditions.checkNotNull(strA0q);
                    if (strA0q.equals("params")) {
                        graphQlQueryParamSet = new GraphQlQueryParamSet((Map) abstractC78133k5.A1F(new M39(this)));
                    } else if (strA0q.equals("input_name")) {
                        abstractC78133k5.A1F(new M3A(this));
                    }
                    abstractC78133k5.A2B();
                }
            } catch (Exception e) {
                Throwables.propagateIfPossible(e, IOException.class);
                AbstractC53796QbS.A01(abstractC78133k5, GraphQlQueryParamSet.class, e);
                throw C0RU.createAndThrow();
            }
        }
        return graphQlQueryParamSet;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return true;
    }
}
