package com.facebook.cameracore.ardelivery.xplat.async;

import p000X.AbstractC22363AkO;
import p000X.MH7;

/* loaded from: classes9.dex */
public final class XplatAsyncMetadataResponse {
    public final String cacheKey;
    public final String graphQLID;
    public final MH7 jCompressionType;
    public final String uri;

    public XplatAsyncMetadataResponse(String str, String str2, String str3, MH7 mh7) {
        AbstractC22363AkO.A1U(str, str2, str3, mh7);
        this.graphQLID = str;
        this.cacheKey = str2;
        this.uri = str3;
        this.jCompressionType = mh7;
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final int getCompressionType() {
        return this.jCompressionType.mCppValue;
    }

    public final String getGraphQLID() {
        return this.graphQLID;
    }

    public final String getUri() {
        return this.uri;
    }
}
