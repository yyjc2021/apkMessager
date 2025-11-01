package com.fasterxml.jackson.datatype.guava.deser;

import com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer;
import com.google.common.base.Optional;
import p000X.C4MV;

/* loaded from: classes10.dex */
public class GuavaOptionalDeserializer extends ReferenceTypeDeserializer {
    public static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return Optional.fromNullable(this._valueDeserializer.B2d(c4mv));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer, p000X.InterfaceC89324Ep
    public /* bridge */ /* synthetic */ Object B2d(C4MV c4mv) {
        return Optional.fromNullable(this._valueDeserializer.B2d(c4mv));
    }
}
