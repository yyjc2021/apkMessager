package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.util.AbstractMap;
import java.util.Map;
import p000X.AbstractC38111ku;
import p000X.AbstractC78133k5;
import p000X.AbstractC83613uS;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C4F1;
import p000X.C4HE;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes3.dex */
public class MapEntryDeserializer extends ContainerDeserializerBase implements InterfaceC882849j {
    public static final long serialVersionUID = 1;
    public AbstractC83613uS _keyDeserializer;
    public JsonDeserializer _valueDeserializer;
    public AbstractC83623uT _valueTypeDeserializer;

    public MapEntryDeserializer(AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, AbstractC83623uT abstractC83623uT) {
        super(abstractC38111ku, (InterfaceC89324Ep) null, (Boolean) null);
        if (((C4F1) abstractC38111ku)._bindings._types.length != 2) {
            throw AnonymousClass002.A05(abstractC38111ku, "Missing generic type information for ", AnonymousClass001.A0k());
        }
        this._keyDeserializer = abstractC83613uS;
        this._valueDeserializer = jsonDeserializer;
        this._valueTypeDeserializer = abstractC83623uT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Map.Entry A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Throwable {
        String strA0Z;
        Object[] objArr;
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        if (enumC39391nPA2C != EnumC39391nP.A06) {
            if (enumC39391nPA2C != EnumC39391nP.A03 && enumC39391nPA2C != EnumC39391nP.A02) {
                if (enumC39391nPA2C == EnumC39391nP.A05) {
                    return (Map.Entry) A0s(abstractC78133k5, c4mv);
                }
                C4HE.A01(abstractC78133k5, c4mv, this);
            }
            throw C0RU.createAndThrow();
        }
        enumC39391nPA2C = abstractC78133k5.A22();
        EnumC39391nP enumC39391nP = EnumC39391nP.A03;
        if (enumC39391nPA2C == enumC39391nP) {
            AbstractC83613uS abstractC83613uS = this._keyDeserializer;
            JsonDeserializer jsonDeserializer = this._valueDeserializer;
            AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
            String strA1p = abstractC78133k5.A1p();
            Object objA00 = abstractC83613uS.A00(c4mv, strA1p);
            try {
                Object objB2d = abstractC78133k5.A22() == EnumC39391nP.A09 ? jsonDeserializer.B2d(c4mv) : abstractC83623uT == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
                EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                if (enumC39391nPA22 == EnumC39391nP.A02) {
                    return new AbstractMap.SimpleEntry(objA00, objB2d);
                }
                if (enumC39391nPA22 == enumC39391nP) {
                    objArr = new Object[]{abstractC78133k5.A1p()};
                    strA0Z = "Problem binding JSON into Map.Entry: more than one entry in JSON (second field: '%s')";
                    c4mv.A0e(this, strA0Z, objArr);
                    throw C0RU.createAndThrow();
                }
                strA0Z = AnonymousClass001.A0Z(enumC39391nPA22, "Problem binding JSON into Map.Entry: unexpected content after JSON Object entry: ", AnonymousClass001.A0k());
            } catch (Exception e) {
                ContainerDeserializerBase.A06(c4mv, Map.Entry.class, strA1p, e);
                throw C0RU.createAndThrow();
            }
        } else {
            if (enumC39391nPA2C != EnumC39391nP.A02) {
                c4mv.A0Y(abstractC78133k5, A0Y());
                throw C0RU.createAndThrow();
            }
            strA0Z = "Cannot deserialize a Map.Entry out of empty JSON Object";
        }
        objArr = new Object[0];
        c4mv.A0e(this, strA0Z, objArr);
        throw C0RU.createAndThrow();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        return abstractC83623uT.A07(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        throw AnonymousClass001.A0P("Cannot update Map.Entry values");
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Map;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        AbstractC83613uS abstractC83613uSA0L = this._keyDeserializer;
        if (abstractC83613uSA0L == null) {
            abstractC83613uSA0L = c4mv.A0L(this._containerType.A0G(0));
        }
        JsonDeserializer jsonDeserializerA09 = StdDeserializer.A09(interfaceC56093Rvi, c4mv, this._valueDeserializer);
        AbstractC38111ku abstractC38111kuA0G = this._containerType.A0G(1);
        JsonDeserializer jsonDeserializerA0F = jsonDeserializerA09 == null ? c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA0G) : c4mv.A0H(interfaceC56093Rvi, abstractC38111kuA0G, jsonDeserializerA09);
        AbstractC83623uT abstractC83623uTA04 = this._valueTypeDeserializer;
        if (abstractC83623uTA04 != null) {
            abstractC83623uTA04 = abstractC83623uTA04.A04(interfaceC56093Rvi);
        }
        if (this._keyDeserializer == abstractC83613uSA0L && this._valueDeserializer == jsonDeserializerA0F && abstractC83623uTA04 == abstractC83623uTA04) {
            return this;
        }
        MapEntryDeserializer mapEntryDeserializer = new MapEntryDeserializer(this._nullProvider, this, this._unwrapSingle);
        mapEntryDeserializer._keyDeserializer = abstractC83613uSA0L;
        mapEntryDeserializer._valueDeserializer = jsonDeserializerA0F;
        mapEntryDeserializer._valueTypeDeserializer = abstractC83623uTA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mapEntryDeserializer;
    }
}
