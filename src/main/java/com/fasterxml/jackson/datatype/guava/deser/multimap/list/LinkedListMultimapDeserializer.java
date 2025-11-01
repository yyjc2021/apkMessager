package com.fasterxml.jackson.datatype.guava.deser.multimap.list;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.multimap.GuavaMultimapDeserializer;
import com.google.common.collect.LinkedListMultimap;
import java.lang.reflect.Method;
import p000X.AbstractC83613uS;
import p000X.AbstractC83623uT;
import p000X.C4G6;
import p000X.C63862uu;
import p000X.InterfaceC89324Ep;

/* loaded from: classes2.dex */
public class LinkedListMultimapDeserializer extends GuavaMultimapDeserializer {
    public static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.datatype.guava.deser.multimap.GuavaMultimapDeserializer
    public JsonDeserializer A14(JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, InterfaceC89324Ep interfaceC89324Ep, AbstractC83623uT abstractC83623uT, C63862uu c63862uu, Method method) {
        return new LinkedListMultimapDeserializer(jsonDeserializer, abstractC83613uS, interfaceC89324Ep, abstractC83623uT, c63862uu, method);
    }

    @Override // com.fasterxml.jackson.datatype.guava.deser.multimap.GuavaMultimapDeserializer
    public /* bridge */ /* synthetic */ C4G6 A15() {
        return new LinkedListMultimap();
    }
}
