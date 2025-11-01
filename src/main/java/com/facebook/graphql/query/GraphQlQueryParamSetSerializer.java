package com.facebook.graphql.query;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.io.IOException;
import p000X.AbstractC90784Lo;
import p000X.C4MK;

/* loaded from: classes9.dex */
public class GraphQlQueryParamSetSerializer extends JsonSerializer {
    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
        GraphQlQueryParamSet graphQlQueryParamSet = (GraphQlQueryParamSet) obj;
        if (graphQlQueryParamSet == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        c4mk.A16("params");
        c4mk.A0X(graphQlQueryParamSet.A00.A04());
        c4mk.A16("input_name");
        c4mk.A1A(null);
        c4mk.A0j();
    }
}
