package com.facebook.graphql.error;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
import p000X.C4MK;
import p000X.C90714Ld;
import p000X.ECK;

/* loaded from: classes9.dex */
public class GraphQLErrorSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new GraphQLErrorSerializer(), GraphQLError.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        GraphQLError graphQLError = (GraphQLError) obj;
        if (graphQLError == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        int i = graphQLError.code;
        c4mk.A16("code");
        c4mk.A0q(i);
        int i2 = graphQLError.apiErrorCode;
        c4mk.A16("api_error_code");
        c4mk.A0q(i2);
        AbstractC39481nm.A0E(c4mk, "summary", graphQLError.summary);
        AbstractC39481nm.A0E(c4mk, "description", graphQLError.description);
        boolean z = graphQLError.isSilent;
        c4mk.A16("is_silent");
        c4mk.A1D(z);
        boolean z2 = graphQLError.isTransient;
        c4mk.A16("is_transient");
        c4mk.A1D(z2);
        AbstractC39481nm.A0E(c4mk, "fb_request_id", graphQLError.fbRequestId);
        boolean z3 = graphQLError.requiresReauth;
        c4mk.A16("requires_reauth");
        c4mk.A1D(z3);
        AbstractC39481nm.A0E(c4mk, "debug_info", graphQLError.debugInfo);
        AbstractC39481nm.A0E(c4mk, "query_path", graphQLError.queryPath);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, graphQLError.sentryBlockUserInfo, AbstractC93724aA.A00(457));
        AbstractC39481nm.A0E(c4mk, "severity", graphQLError.severity);
        ECK.A1X(c4mk, AbstractC93724aA.A00(15), graphQLError.helpCenterId);
    }
}
