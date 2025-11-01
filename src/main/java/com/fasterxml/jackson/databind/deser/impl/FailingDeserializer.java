package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import p000X.AbstractC78133k5;
import p000X.C0RU;
import p000X.C18N;
import p000X.C4MV;
import p000X.C4R4;

/* loaded from: classes4.dex */
public class FailingDeserializer extends StdDeserializer {
    public static final long serialVersionUID = 1;
    public final String _message;

    public FailingDeserializer() {
        super(Object.class);
        this._message = "No _valueDeserializer assigned";
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        c4mv.A0e(this, this._message, C18N.A1Z());
        throw C0RU.createAndThrow();
    }
}
