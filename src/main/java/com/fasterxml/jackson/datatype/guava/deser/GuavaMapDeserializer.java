package com.fasterxml.jackson.datatype.guava.deser;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC38111ku;
import p000X.AbstractC78133k5;
import p000X.AbstractC83613uS;
import p000X.AbstractC83623uT;
import p000X.C0RU;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;

/* loaded from: classes10.dex */
public abstract class GuavaMapDeserializer extends ContainerDeserializerBase implements InterfaceC882849j {
    public static final long serialVersionUID = 2;
    public AbstractC83613uS _keyDeserializer;
    public JsonDeserializer _valueDeserializer;
    public AbstractC83623uT _valueTypeDeserializer;

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Throwable {
        Object objB2d;
        EnumC39391nP enumC39391nPA19 = abstractC78133k5.A19();
        if (enumC39391nPA19 == EnumC39391nP.A06) {
            enumC39391nPA19 = abstractC78133k5.A22();
        }
        EnumC39391nP enumC39391nP = EnumC39391nP.A03;
        if (enumC39391nPA19 != enumC39391nP && enumC39391nPA19 != EnumC39391nP.A02) {
            c4mv.A0Y(abstractC78133k5, this._containerType._class);
            throw C0RU.createAndThrow();
        }
        GuavaImmutableMapDeserializer guavaImmutableMapDeserializer = (GuavaImmutableMapDeserializer) this;
        AbstractC83613uS abstractC83613uS = guavaImmutableMapDeserializer._keyDeserializer;
        JsonDeserializer jsonDeserializer = guavaImmutableMapDeserializer._valueDeserializer;
        AbstractC83623uT abstractC83623uT = guavaImmutableMapDeserializer._valueTypeDeserializer;
        ImmutableMap.Builder builderA16 = guavaImmutableMapDeserializer.A16();
        while (abstractC78133k5.A19() == enumC39391nP) {
            String strA1p = abstractC78133k5.A1p();
            Object objA00 = strA1p;
            if (abstractC83613uS != null) {
                objA00 = abstractC83613uS.A00(c4mv, strA1p);
            }
            if (abstractC78133k5.A22() != EnumC39391nP.A09) {
                builderA16.put(objA00, abstractC83623uT == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT));
            } else if (!guavaImmutableMapDeserializer._skipNullValues && (objB2d = guavaImmutableMapDeserializer._nullProvider.B2d(c4mv)) != null) {
                builderA16.put(objA00, objB2d);
            }
            abstractC78133k5.A22();
        }
        return builderA16.build();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        return abstractC83623uT.A07(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Map;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    public JsonDeserializer A14() {
        return this._valueDeserializer;
    }

    public GuavaMapDeserializer A15(JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, InterfaceC89324Ep interfaceC89324Ep, AbstractC83623uT abstractC83623uT) {
        boolean z = this instanceof ImmutableMapDeserializer;
        AbstractC38111ku abstractC38111ku = this._containerType;
        return z ? new ImmutableMapDeserializer(abstractC38111ku, jsonDeserializer, abstractC83613uS, interfaceC89324Ep, abstractC83623uT) : new ImmutableBiMapDeserializer(abstractC38111ku, jsonDeserializer, abstractC83613uS, interfaceC89324Ep, abstractC83623uT);
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        AbstractC83613uS abstractC83613uSA0L = this._keyDeserializer;
        JsonDeserializer jsonDeserializerA09 = StdDeserializer.A09(interfaceC56093Rvi, c4mv, this._valueDeserializer);
        AbstractC83623uT abstractC83623uTA04 = this._valueTypeDeserializer;
        if (abstractC83613uSA0L == null) {
            abstractC83613uSA0L = c4mv.A0L(this._containerType.A0C());
        }
        AbstractC38111ku abstractC38111kuA0B = this._containerType.A0B();
        JsonDeserializer jsonDeserializerA0F = jsonDeserializerA09 == null ? c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA0B) : c4mv.A0H(interfaceC56093Rvi, abstractC38111kuA0B, jsonDeserializerA09);
        if (abstractC83623uTA04 != null) {
            abstractC83623uTA04 = abstractC83623uTA04.A04(interfaceC56093Rvi);
        }
        InterfaceC89324Ep interfaceC89324EpA0k = A0k(interfaceC56093Rvi, c4mv, jsonDeserializerA0F);
        return (this._keyDeserializer == abstractC83613uSA0L && this._valueDeserializer == jsonDeserializerA0F && this._valueTypeDeserializer == abstractC83623uTA04 && this._nullProvider == interfaceC89324EpA0k) ? this : A15(jsonDeserializerA0F, abstractC83613uSA0L, interfaceC89324EpA0k, abstractC83623uTA04);
    }
}
