package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import p000X.AbstractC38111ku;
import p000X.AbstractC50874OgB;
import p000X.AbstractC57752iI;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass588;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C38991mN;
import p000X.C4MV;
import p000X.C79333mP;
import p000X.EnumC38731lu;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes10.dex */
public final class StringCollectionDeserializer extends ContainerDeserializerBase implements InterfaceC882849j {
    public static final long serialVersionUID = 1;
    public JsonDeserializer _delegateDeserializer;
    public JsonDeserializer _valueDeserializer;
    public AbstractC50874OgB _valueInstantiator;

    @NeverInline
    public StringCollectionDeserializer(AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, AbstractC50874OgB abstractC50874OgB) {
        super(abstractC38111ku, jsonDeserializer, (Boolean) null);
        this._valueDeserializer = jsonDeserializer;
        this._valueInstantiator = abstractC50874OgB;
        this._delegateDeserializer = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Collection A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        return jsonDeserializer != null ? (Collection) this._valueInstantiator.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv)) : A0R(abstractC78133k5, c4mv, (Collection) this._valueInstantiator.A0A(c4mv));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public Collection A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Collection collection) throws C79333mP {
        String str;
        Object objA0w;
        EnumC38731lu enumC38731lu;
        EnumC38731lu enumC38731luA0N;
        Object objA0u;
        try {
            if (!abstractC78133k5.A1W()) {
                Boolean bool = this._unwrapSingle;
                if (bool == Boolean.TRUE || (bool == null && c4mv.A0r(EnumC38931mE.A04))) {
                    JsonDeserializer jsonDeserializer = this._valueDeserializer;
                    if (abstractC78133k5.A2C() != EnumC39391nP.A09) {
                        if (abstractC78133k5.A1b(EnumC39391nP.A0C)) {
                            String strA24 = abstractC78133k5.A24();
                            if (strA24.isEmpty()) {
                                enumC38731luA0N = c4mv.A0O(EnumC39421nW.Collection, A0Y(), C0RG.A1O);
                                enumC38731lu = EnumC38731lu.Fail;
                            } else if (StdDeserializer.A0J(strA24)) {
                                EnumC39421nW enumC39421nW = EnumC39421nW.Collection;
                                Class clsA0Y = A0Y();
                                enumC38731lu = EnumC38731lu.Fail;
                                enumC38731luA0N = c4mv.A0N(enumC38731lu, enumC39421nW, clsA0Y);
                            }
                            if (enumC38731luA0N != enumC38731lu) {
                                objA0u = A0u(c4mv, enumC38731luA0N, A0Y());
                            }
                        }
                        objA0w = jsonDeserializer == null ? A0w(abstractC78133k5, c4mv, this._nullProvider) : (String) jsonDeserializer.A0P(abstractC78133k5, c4mv);
                    } else if (!this._skipNullValues) {
                        objA0w = this._nullProvider.B2d(c4mv);
                    }
                    collection.add(objA0w);
                } else {
                    if (!abstractC78133k5.A1b(EnumC39391nP.A0C)) {
                        c4mv.A0W(abstractC78133k5, this._containerType);
                        throw C0RU.createAndThrow();
                    }
                    objA0u = A0t(abstractC78133k5, c4mv);
                }
                return (Collection) objA0u;
            }
            JsonDeserializer jsonDeserializer2 = this._valueDeserializer;
            if (jsonDeserializer2 != null) {
                while (true) {
                    if (abstractC78133k5.A27() == null) {
                        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
                        if (enumC39391nPA2C == EnumC39391nP.A01) {
                            break;
                        }
                        if (enumC39391nPA2C != EnumC39391nP.A09) {
                            str = (String) jsonDeserializer2.A0P(abstractC78133k5, c4mv);
                        } else if (!this._skipNullValues) {
                            str = (String) this._nullProvider.B2d(c4mv);
                        }
                    } else {
                        str = (String) jsonDeserializer2.A0P(abstractC78133k5, c4mv);
                    }
                    collection.add(str);
                }
            } else {
                while (true) {
                    String strA27 = abstractC78133k5.A27();
                    if (strA27 == null) {
                        EnumC39391nP enumC39391nPA2C2 = abstractC78133k5.A2C();
                        if (enumC39391nPA2C2 == EnumC39391nP.A01) {
                            break;
                        }
                        if (enumC39391nPA2C2 != EnumC39391nP.A09) {
                            strA27 = A0w(abstractC78133k5, c4mv, this._nullProvider);
                        } else if (!this._skipNullValues) {
                            strA27 = (String) this._nullProvider.B2d(c4mv);
                        }
                    }
                    collection.add(strA27);
                }
            }
            return collection;
        } catch (Exception e) {
            throw C79333mP.A03(collection, e, collection.size());
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        return abstractC83623uT.A06(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Collection;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return this._valueDeserializer == null && this._delegateDeserializer == null;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    public AbstractC50874OgB A0l() {
        return this._valueInstantiator;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    public JsonDeserializer A14() {
        return this._valueDeserializer;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        JsonDeserializer jsonDeserializerA0F;
        JsonDeserializer jsonDeserializerA0H;
        AbstractC38111ku abstractC38111kuA05;
        AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
        if (abstractC50874OgB == null) {
            jsonDeserializerA0F = null;
        } else {
            if (abstractC50874OgB.A06() != null) {
                abstractC38111kuA05 = abstractC50874OgB.A04();
            } else {
                if (abstractC50874OgB.A08() != null) {
                    abstractC38111kuA05 = abstractC50874OgB.A05();
                }
                jsonDeserializerA0F = null;
            }
            jsonDeserializerA0F = c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA05);
        }
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        AbstractC38111ku abstractC38111kuA0B = this._containerType.A0B();
        if (jsonDeserializer == null) {
            jsonDeserializerA0H = StdDeserializer.A09(interfaceC56093Rvi, c4mv, jsonDeserializer);
            if (jsonDeserializerA0H == null) {
                jsonDeserializerA0H = c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA0B);
            }
        } else {
            jsonDeserializerA0H = c4mv.A0H(interfaceC56093Rvi, abstractC38111kuA0B, jsonDeserializer);
        }
        Boolean boolA0m = A0m(AnonymousClass588.A01, interfaceC56093Rvi, c4mv, Collection.class);
        InterfaceC89324Ep interfaceC89324EpA0k = A0k(interfaceC56093Rvi, c4mv, jsonDeserializerA0H);
        JsonDeserializer jsonDeserializer2 = C38991mN.A0N(jsonDeserializerA0H) ? null : jsonDeserializerA0H;
        if (AbstractC57752iI.A00(this._unwrapSingle, boolA0m) && this._nullProvider == interfaceC89324EpA0k && this._valueDeserializer == jsonDeserializer2 && this._delegateDeserializer == jsonDeserializerA0F) {
            return this;
        }
        AbstractC38111ku abstractC38111ku = this._containerType;
        AbstractC50874OgB abstractC50874OgB2 = this._valueInstantiator;
        StringCollectionDeserializer stringCollectionDeserializer = new StringCollectionDeserializer(abstractC38111ku, interfaceC89324EpA0k, boolA0m);
        stringCollectionDeserializer._valueDeserializer = jsonDeserializer2;
        stringCollectionDeserializer._valueInstantiator = abstractC50874OgB2;
        stringCollectionDeserializer._delegateDeserializer = jsonDeserializerA0F;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return stringCollectionDeserializer;
    }
}
