package com.fasterxml.jackson.databind.deser.std;

import p000X.AbstractC50863Ofy;
import p000X.C4MV;

/* loaded from: classes10.dex */
public class AtomicReferenceDeserializer extends ReferenceTypeDeserializer {
    public static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return AbstractC50863Ofy.A19(this._valueDeserializer.B2d(c4mv));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer, p000X.InterfaceC89324Ep
    public Object AWl(C4MV c4mv) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer, p000X.InterfaceC89324Ep
    public /* bridge */ /* synthetic */ Object B2d(C4MV c4mv) {
        return AbstractC50863Ofy.A19(this._valueDeserializer.B2d(c4mv));
    }
}
