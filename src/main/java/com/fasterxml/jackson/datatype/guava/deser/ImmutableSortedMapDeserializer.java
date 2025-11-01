package com.fasterxml.jackson.datatype.guava.deser;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSortedMap;
import com.google.common.collect.NaturalOrdering;
import p000X.AbstractC83613uS;
import p000X.AbstractC83623uT;
import p000X.C4MV;
import p000X.C82683sW;
import p000X.InterfaceC89324Ep;

/* loaded from: classes3.dex */
public class ImmutableSortedMapDeserializer extends GuavaImmutableMapDeserializer {
    public static final long serialVersionUID = 2;

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return ImmutableSortedMap.A03;
    }

    @Override // com.fasterxml.jackson.datatype.guava.deser.GuavaMapDeserializer
    public GuavaMapDeserializer A15(JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, InterfaceC89324Ep interfaceC89324Ep, AbstractC83623uT abstractC83623uT) {
        return new ImmutableSortedMapDeserializer(this._containerType, jsonDeserializer, abstractC83613uS, interfaceC89324Ep, abstractC83623uT);
    }

    @Override // com.fasterxml.jackson.datatype.guava.deser.GuavaImmutableMapDeserializer
    public ImmutableMap.Builder A16() {
        ImmutableSortedMap immutableSortedMap = ImmutableSortedMap.A03;
        return new C82683sW(NaturalOrdering.A02);
    }
}
