package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.impl.IndexedListSerializer;
import com.fasterxml.jackson.databind.ser.impl.IteratorSerializer;
import com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer;
import com.fasterxml.jackson.databind.ser.impl.StringArraySerializer;
import com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase;
import com.fasterxml.jackson.databind.ser.std.CollectionSerializer;
import com.fasterxml.jackson.databind.ser.std.EnumSetSerializer;
import com.fasterxml.jackson.databind.ser.std.IterableSerializer;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer;
import com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer;
import com.fasterxml.jackson.databind.ser.std.StdArraySerializers$DoubleArraySerializer;
import com.fasterxml.jackson.databind.ser.std.StdArraySerializers$IntArraySerializer;
import com.fasterxml.jackson.databind.ser.std.StdArraySerializers$TypedPrimitiveArraySerializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.fasterxml.jackson.datatype.guava.ser.CacheSerializer;
import com.fasterxml.jackson.datatype.guava.ser.MultimapSerializer;
import java.util.Set;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.C38991mN;
import p000X.C51889PKs;
import p000X.InterfaceC56093Rvi;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class ContainerSerializer extends StdSerializer {
    public ContainerSerializer A0J(AbstractC111145Jc abstractC111145Jc) {
        if (this instanceof MultimapSerializer) {
            MultimapSerializer multimapSerializer = (MultimapSerializer) this;
            InterfaceC56093Rvi interfaceC56093Rvi = multimapSerializer._property;
            JsonSerializer jsonSerializer = multimapSerializer._keySerializer;
            JsonSerializer jsonSerializer2 = multimapSerializer._valueSerializer;
            Set set = multimapSerializer._ignoredEntries;
            Object obj = multimapSerializer._filterId;
            boolean z = multimapSerializer._sortKeys;
            MultimapSerializer multimapSerializer2 = new MultimapSerializer(multimapSerializer._handledType, false);
            multimapSerializer2._type = multimapSerializer._type;
            multimapSerializer2._property = interfaceC56093Rvi;
            multimapSerializer2._keySerializer = jsonSerializer;
            multimapSerializer2._valueTypeSerializer = abstractC111145Jc;
            multimapSerializer2._valueSerializer = jsonSerializer2;
            multimapSerializer2._dynamicValueSerializers = multimapSerializer._dynamicValueSerializers;
            multimapSerializer2._ignoredEntries = set;
            multimapSerializer2._filterId = obj;
            multimapSerializer2._sortKeys = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return multimapSerializer2;
        }
        if (this instanceof CacheSerializer) {
            CacheSerializer cacheSerializer = (CacheSerializer) this;
            InterfaceC56093Rvi interfaceC56093Rvi2 = cacheSerializer._property;
            JsonSerializer jsonSerializer3 = cacheSerializer._keySerializer;
            JsonSerializer jsonSerializer4 = cacheSerializer._valueSerializer;
            Set set2 = cacheSerializer._ignoredEntries;
            Object obj2 = cacheSerializer._filterId;
            boolean z2 = cacheSerializer._sortKeys;
            CacheSerializer cacheSerializer2 = new CacheSerializer(cacheSerializer._handledType, false);
            cacheSerializer2._type = cacheSerializer._type;
            cacheSerializer2._property = interfaceC56093Rvi2;
            cacheSerializer2._keySerializer = jsonSerializer3;
            cacheSerializer2._valueTypeSerializer = abstractC111145Jc;
            cacheSerializer2._valueSerializer = jsonSerializer4;
            cacheSerializer2._dynamicValueSerializers = cacheSerializer._dynamicValueSerializers;
            cacheSerializer2._ignoredEntries = set2;
            cacheSerializer2._filterId = obj2;
            cacheSerializer2._sortKeys = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return cacheSerializer2;
        }
        if (this instanceof MapSerializer) {
            MapSerializer mapSerializer = (MapSerializer) this;
            if (mapSerializer._valueTypeSerializer == abstractC111145Jc) {
                return mapSerializer;
            }
            C38991mN.A0G(MapSerializer.class, mapSerializer, "_withValueTypeSerializer");
            return new MapSerializer(abstractC111145Jc, mapSerializer, mapSerializer._suppressableValue, mapSerializer._suppressNulls);
        }
        if (!(this instanceof StdArraySerializers$TypedPrimitiveArraySerializer) && !(this instanceof StdArraySerializers$IntArraySerializer) && !(this instanceof StdArraySerializers$DoubleArraySerializer) && !(this instanceof StdArraySerializers$BooleanArraySerializer)) {
            if (this instanceof ObjectArraySerializer) {
                ObjectArraySerializer objectArraySerializer = (ObjectArraySerializer) this;
                AbstractC38111ku abstractC38111ku = objectArraySerializer._elementType;
                boolean z3 = objectArraySerializer._staticTyping;
                JsonSerializer jsonSerializer5 = objectArraySerializer._elementSerializer;
                ObjectArraySerializer objectArraySerializer2 = new ObjectArraySerializer(Object[].class);
                objectArraySerializer2._elementType = abstractC38111ku;
                objectArraySerializer2._staticTyping = z3;
                objectArraySerializer2._valueTypeSerializer = abstractC111145Jc;
                objectArraySerializer2._dynamicSerializers = C51889PKs.A00;
                objectArraySerializer2._elementSerializer = jsonSerializer5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return objectArraySerializer2;
            }
            if (!(this instanceof StringArraySerializer)) {
                if (this instanceof MapEntrySerializer) {
                    MapEntrySerializer mapEntrySerializer = (MapEntrySerializer) this;
                    return new MapEntrySerializer(mapEntrySerializer._keySerializer, mapEntrySerializer._valueSerializer, mapEntrySerializer, mapEntrySerializer._suppressableValue, mapEntrySerializer._suppressNulls);
                }
                if (this instanceof IterableSerializer) {
                    AsArraySerializerBase asArraySerializerBase = (AsArraySerializerBase) this;
                    return new IterableSerializer(asArraySerializerBase._property, asArraySerializerBase._elementSerializer, abstractC111145Jc, asArraySerializerBase, asArraySerializerBase._unwrapSingle);
                }
                if (!(this instanceof EnumSetSerializer)) {
                    if (this instanceof CollectionSerializer) {
                        AsArraySerializerBase asArraySerializerBase2 = (AsArraySerializerBase) this;
                        return new CollectionSerializer(asArraySerializerBase2._property, asArraySerializerBase2._elementSerializer, abstractC111145Jc, asArraySerializerBase2, asArraySerializerBase2._unwrapSingle);
                    }
                    boolean z4 = this instanceof IteratorSerializer;
                    AsArraySerializerBase asArraySerializerBase3 = (AsArraySerializerBase) this;
                    InterfaceC56093Rvi interfaceC56093Rvi3 = asArraySerializerBase3._property;
                    JsonSerializer jsonSerializer6 = asArraySerializerBase3._elementSerializer;
                    Boolean bool = asArraySerializerBase3._unwrapSingle;
                    return z4 ? new IteratorSerializer(interfaceC56093Rvi3, jsonSerializer6, abstractC111145Jc, asArraySerializerBase3, bool) : new IndexedListSerializer(interfaceC56093Rvi3, jsonSerializer6, abstractC111145Jc, asArraySerializerBase3, bool);
                }
            }
        }
        return this;
    }
}
