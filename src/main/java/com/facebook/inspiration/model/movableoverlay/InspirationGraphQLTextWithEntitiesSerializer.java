package com.facebook.inspiration.model.movableoverlay;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes10.dex */
public class InspirationGraphQLTextWithEntitiesSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new InspirationGraphQLTextWithEntitiesSerializer(), InspirationGraphQLTextWithEntities.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        InspirationGraphQLTextWithEntities inspirationGraphQLTextWithEntities = (InspirationGraphQLTextWithEntities) obj;
        if (inspirationGraphQLTextWithEntities == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationGraphQLTextWithEntities.textWithEntities, "text_with_entities");
        c4mk.A0j();
    }
}
