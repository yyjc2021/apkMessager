package com.facebook.interstitial.api;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class GraphQLInterstitialsResultSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new GraphQLInterstitialsResultSerializer(), GraphQLInterstitialsResult.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        GraphQLInterstitialsResult graphQLInterstitialsResult = (GraphQLInterstitialsResult) obj;
        if (graphQLInterstitialsResult == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        long j = graphQLInterstitialsResult.clientTimeMs;
        c4mk.A16("fetchTimeMs");
        c4mk.A0u(j);
        boolean z = graphQLInterstitialsResult.isValid;
        c4mk.A16("valid");
        c4mk.A1D(z);
        AbstractC39481nm.A0E(c4mk, "nuxId", graphQLInterstitialsResult.nuxID);
        int i = graphQLInterstitialsResult.rank;
        c4mk.A16("rank");
        c4mk.A0q(i);
        int i2 = graphQLInterstitialsResult.maxViews;
        c4mk.A16("maxViews");
        c4mk.A0q(i2);
        AbstractC39481nm.A0E(c4mk, "tree_model", graphQLInterstitialsResult.getModelString());
        c4mk.A0j();
    }
}
