package com.fasterxml.jackson.datatype.guava.deser;

import com.google.common.collect.RegularImmutableMap;
import p000X.C4MV;

/* loaded from: classes10.dex */
public class ImmutableMapDeserializer extends GuavaImmutableMapDeserializer {
    public static final long serialVersionUID = 2;

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return RegularImmutableMap.A03;
    }
}
