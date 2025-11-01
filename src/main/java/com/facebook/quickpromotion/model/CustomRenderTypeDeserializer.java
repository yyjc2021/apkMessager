package com.facebook.quickpromotion.model;

import com.facebook.common.json.FbJsonDeserializer;
import p000X.AbstractC78133k5;
import p000X.C4MV;

/* loaded from: classes4.dex */
public class CustomRenderTypeDeserializer extends FbJsonDeserializer {
    @Override // com.facebook.common.json.FbJsonDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return CustomRenderType.fromString(abstractC78133k5.A24());
    }
}
