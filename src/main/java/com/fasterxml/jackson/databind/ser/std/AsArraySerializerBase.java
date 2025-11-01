package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.impl.IndexedListSerializer;
import com.fasterxml.jackson.databind.ser.impl.IteratorSerializer;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC52808Ptk;
import p000X.AbstractC57752iI;
import p000X.AbstractC65042x3;
import p000X.AbstractC72713Vx;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass588;
import p000X.C38801m1;
import p000X.C4MK;
import p000X.C4UL;
import p000X.C51889PKs;
import p000X.EnumC39391nP;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;

/* loaded from: classes10.dex */
public abstract class AsArraySerializerBase extends ContainerSerializer implements InterfaceC55745Rnp {
    public AbstractC52808Ptk _dynamicSerializers;
    public final JsonSerializer _elementSerializer;
    public final AbstractC38111ku _elementType;
    public final InterfaceC56093Rvi _property;
    public final boolean _staticTyping;
    public final Boolean _unwrapSingle;
    public final AbstractC111145Jc _valueTypeSerializer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsArraySerializerBase(AbstractC38111ku abstractC38111ku, JsonSerializer jsonSerializer, AbstractC111145Jc abstractC111145Jc, Class cls, boolean z) {
        super(cls, false);
        boolean z2 = false;
        this._elementType = abstractC38111ku;
        if (z || (abstractC38111ku != null && Modifier.isFinal(abstractC38111ku._class.getModifiers()))) {
            z2 = true;
        }
        this._staticTyping = z2;
        this._valueTypeSerializer = abstractC111145Jc;
        this._property = null;
        this._elementSerializer = jsonSerializer;
        this._dynamicSerializers = C51889PKs.A00;
        this._unwrapSingle = null;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws Throwable {
        C4UL c4ulA06 = JsonSerializer.A06(c4mk, EnumC39391nP.A05, abstractC111145Jc, obj);
        c4mk.A11(obj);
        if (this instanceof IterableSerializer) {
            IterableSerializer.A00(c4mk, abstractC90784Lo, (IterableSerializer) this, (Iterable) obj);
        } else if (this instanceof EnumSetSerializer) {
            EnumSetSerializer.A00(c4mk, abstractC90784Lo, (EnumSetSerializer) this, (EnumSet) obj);
        } else if (this instanceof CollectionSerializer) {
            CollectionSerializer.A00(c4mk, abstractC90784Lo, (CollectionSerializer) this, (Collection) obj);
        } else if (this instanceof IteratorSerializer) {
            IteratorSerializer.A00(c4mk, abstractC90784Lo, (IteratorSerializer) this, (Iterator) obj);
        } else {
            IndexedListSerializer.A00(c4mk, abstractC90784Lo, (IndexedListSerializer) this, (List) obj);
        }
        abstractC111145Jc.A02(c4mk, c4ulA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    @Override // p000X.InterfaceC55745Rnp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        JsonSerializer jsonSerializerA0Q;
        AbstractC38111ku abstractC38111ku;
        Object objA0c;
        AbstractC111145Jc abstractC111145JcA04 = this._valueTypeSerializer;
        if (abstractC111145JcA04 != null) {
            abstractC111145JcA04 = abstractC111145JcA04.A04(interfaceC56093Rvi);
        }
        if (interfaceC56093Rvi != null) {
            AbstractC72713Vx abstractC72713VxA02 = abstractC90784Lo._config.A02();
            AbstractC65042x3 abstractC65042x3Ayn = interfaceC56093Rvi.Ayn();
            jsonSerializerA0Q = (abstractC65042x3Ayn == null || (objA0c = abstractC72713VxA02.A0c(abstractC65042x3Ayn)) == null) ? null : abstractC90784Lo.A0Q(abstractC65042x3Ayn, objA0c);
        }
        C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, this._handledType);
        Boolean boolA01 = c38801m1A02 != null ? c38801m1A02.A01(AnonymousClass588.A04) : null;
        if (jsonSerializerA0Q == null) {
            jsonSerializerA0Q = this._elementSerializer;
        }
        JsonSerializer jsonSerializerA0H = A0H(interfaceC56093Rvi, jsonSerializerA0Q, abstractC90784Lo);
        if (jsonSerializerA0H == null && (abstractC38111ku = this._elementType) != null && this._staticTyping && abstractC38111ku._class != Object.class) {
            jsonSerializerA0H = abstractC90784Lo.A0F(interfaceC56093Rvi, abstractC38111ku);
        }
        return (jsonSerializerA0H == this._elementSerializer && interfaceC56093Rvi == this._property && this._valueTypeSerializer == abstractC111145JcA04 && AbstractC57752iI.A00(this._unwrapSingle, boolA01)) ? this : this instanceof IterableSerializer ? new IterableSerializer(interfaceC56093Rvi, jsonSerializerA0H, abstractC111145JcA04, this, boolA01) : this instanceof EnumSetSerializer ? new EnumSetSerializer(interfaceC56093Rvi, jsonSerializerA0H, abstractC111145JcA04, this, boolA01) : this instanceof CollectionSerializer ? new CollectionSerializer(interfaceC56093Rvi, jsonSerializerA0H, abstractC111145JcA04, this, boolA01) : this instanceof IteratorSerializer ? new IteratorSerializer(interfaceC56093Rvi, jsonSerializerA0H, abstractC111145JcA04, this, boolA01) : new IndexedListSerializer(interfaceC56093Rvi, jsonSerializerA0H, abstractC111145JcA04, this, boolA01);
    }

    public AsArraySerializerBase(InterfaceC56093Rvi interfaceC56093Rvi, JsonSerializer jsonSerializer, AbstractC111145Jc abstractC111145Jc, AsArraySerializerBase asArraySerializerBase, Boolean bool) {
        super(asArraySerializerBase._handledType, false);
        this._elementType = asArraySerializerBase._elementType;
        this._staticTyping = asArraySerializerBase._staticTyping;
        this._valueTypeSerializer = abstractC111145Jc;
        this._property = interfaceC56093Rvi;
        this._elementSerializer = jsonSerializer;
        this._dynamicSerializers = C51889PKs.A00;
        this._unwrapSingle = bool;
    }
}
