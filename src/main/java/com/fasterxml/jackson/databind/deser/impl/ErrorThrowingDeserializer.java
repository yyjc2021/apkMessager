package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.JsonDeserializer;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC78133k5;
import p000X.C4MV;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class ErrorThrowingDeserializer extends JsonDeserializer {
    public Error A00;

    @NeverInline
    public ErrorThrowingDeserializer(NoClassDefFoundError noClassDefFoundError) {
        this.A00 = noClassDefFoundError;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        throw this.A00;
    }
}
