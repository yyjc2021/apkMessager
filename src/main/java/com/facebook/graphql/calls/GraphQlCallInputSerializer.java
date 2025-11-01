package com.facebook.graphql.calls;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.io.IOException;
import p000X.AbstractC90784Lo;
import p000X.C4MK;

/* loaded from: classes9.dex */
public class GraphQlCallInputSerializer extends JsonSerializer {
    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
        GraphQlCallInput graphQlCallInput = (GraphQlCallInput) obj;
        if (graphQlCallInput == null) {
            c4mk.A0k();
        }
        c4mk.A0X(graphQlCallInput.A04());
    }
}
