package com.facebook.common.json;

import com.google.common.base.Throwables;
import java.io.IOException;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C4MV;

/* loaded from: classes2.dex */
public class FBJsonSelfDeserializer extends FbJsonDeserializer {
    @Override // com.facebook.common.json.FbJsonDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        try {
            A0a();
            throw AnonymousClass001.A0R("deserialize");
        } catch (Exception e) {
            Throwables.propagateIfPossible(e, IOException.class);
            AbstractC53796QbS.A01(abstractC78133k5, this.A00, e);
            throw C0RU.createAndThrow();
        }
    }
}
