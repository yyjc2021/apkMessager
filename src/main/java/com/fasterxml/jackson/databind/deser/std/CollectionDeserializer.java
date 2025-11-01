package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC38111ku;
import p000X.AbstractC50874OgB;
import p000X.AbstractC52758Pst;
import p000X.AbstractC57752iI;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass588;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C38991mN;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C4RL;
import p000X.C79333mP;
import p000X.C92194Ss;
import p000X.EnumC38731lu;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;
import p000X.PDZ;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes3.dex */
public class CollectionDeserializer extends ContainerDeserializerBase implements InterfaceC882849j {
    public static final long serialVersionUID = -1;
    public final JsonDeserializer _delegateDeserializer;
    public final JsonDeserializer _valueDeserializer;
    public final AbstractC50874OgB _valueInstantiator;
    public final AbstractC83623uT _valueTypeDeserializer;

    public CollectionDeserializer(AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, JsonDeserializer jsonDeserializer2, InterfaceC89324Ep interfaceC89324Ep, AbstractC50874OgB abstractC50874OgB, AbstractC83623uT abstractC83623uT, Boolean bool) {
        super(abstractC38111ku, interfaceC89324Ep, bool);
        this._valueDeserializer = jsonDeserializer;
        this._valueTypeDeserializer = abstractC83623uT;
        this._valueInstantiator = abstractC50874OgB;
        this._delegateDeserializer = jsonDeserializer2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Collection A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
        EnumC38731lu enumC38731lu;
        EnumC38731lu enumC38731luA0N;
        Object objA0u;
        JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        if (jsonDeserializer == null) {
            if (abstractC78133k5.A1W()) {
                return A15(abstractC78133k5, c4mv, this instanceof ArrayBlockingQueueDeserializer ? null : (Collection) this._valueInstantiator.A0A(c4mv));
            }
            if (abstractC78133k5.A1b(EnumC39391nP.A0C)) {
                String strA24 = abstractC78133k5.A24();
                Class clsA0Y = A0Y();
                if (strA24.isEmpty()) {
                    enumC38731luA0N = c4mv.A0O(EnumC39421nW.Collection, clsA0Y, C0RG.A1O);
                    if (enumC38731luA0N != null) {
                        enumC38731lu = EnumC38731lu.Fail;
                        if (enumC38731luA0N != enumC38731lu) {
                            objA0u = A0u(c4mv, enumC38731luA0N, clsA0Y);
                        }
                    }
                } else if (StdDeserializer.A0J(strA24)) {
                    EnumC39421nW enumC39421nW = EnumC39421nW.Collection;
                    enumC38731lu = EnumC38731lu.Fail;
                    enumC38731luA0N = c4mv.A0N(enumC38731lu, enumC39421nW, clsA0Y);
                    if (enumC38731luA0N != enumC38731lu) {
                    }
                }
            }
            Collection collection = this instanceof ArrayBlockingQueueDeserializer ? null : (Collection) this._valueInstantiator.A0A(c4mv);
            A02(abstractC78133k5, c4mv, collection);
            return collection;
        }
        objA0u = this._valueInstantiator.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
        return (Collection) objA0u;
    }

    private void A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Collection collection) throws C4R4 {
        if (this._skipNullValues) {
            return;
        }
        try {
            collection.add(null);
        } catch (NullPointerException unused) {
            c4mv.A0V(abstractC78133k5, EnumC39391nP.A09, this._valueType, "`java.util.Collection` of type %s does not accept `null` values", C38991mN.A04(A0f(c4mv)));
            throw C0RU.createAndThrow();
        }
    }

    private final void A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Collection collection) throws C79333mP {
        Object objA0P;
        Boolean bool = this._unwrapSingle;
        if (bool != Boolean.TRUE && (bool != null || !c4mv.A0r(EnumC38931mE.A04))) {
            c4mv.A0W(abstractC78133k5, this._containerType);
            throw C0RU.createAndThrow();
        }
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
        try {
            if (!abstractC78133k5.A1b(EnumC39391nP.A09)) {
                objA0P = abstractC83623uT == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
            } else if (this._skipNullValues) {
                return;
            } else {
                objA0P = this._nullProvider.B2d(c4mv);
            }
            if (objA0P == null) {
                A01(abstractC78133k5, c4mv, collection);
            } else {
                collection.add(objA0P);
            }
        } catch (Exception e) {
            if (!c4mv.A0r(EnumC38931mE.A0R)) {
                C38991mN.A0H(e);
            }
            throw C79333mP.A03(Object.class, e, collection.size());
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        return abstractC83623uT.A06(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws C79333mP {
        Collection collection = (Collection) obj;
        if (abstractC78133k5.A1W()) {
            return A15(abstractC78133k5, c4mv, collection);
        }
        A02(abstractC78133k5, c4mv, collection);
        return collection;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Collection;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return this._valueDeserializer == null && this._valueTypeDeserializer == null && this._delegateDeserializer == null;
    }

    public Collection A15(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Collection collection) {
        Object objA0P;
        Object objA0P2;
        abstractC78133k5.A1O(collection);
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        try {
            if (jsonDeserializer.A0O() == null) {
                AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
                while (true) {
                    EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                    if (enumC39391nPA22 == EnumC39391nP.A01) {
                        break;
                    }
                    if (enumC39391nPA22 != EnumC39391nP.A09) {
                        objA0P = abstractC83623uT == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
                    } else if (!this._skipNullValues) {
                        objA0P = this._nullProvider.B2d(c4mv);
                    }
                    if (objA0P == null) {
                        A01(abstractC78133k5, c4mv, collection);
                    } else {
                        collection.add(objA0P);
                    }
                }
            } else if (abstractC78133k5.A1W()) {
                abstractC78133k5.A1O(collection);
                AbstractC83623uT abstractC83623uT2 = this._valueTypeDeserializer;
                Class cls = this._containerType.A0B()._class;
                C92194Ss c92194Ss = new C92194Ss();
                c92194Ss.A02 = AnonymousClass001.A0t();
                c92194Ss.A00 = cls;
                c92194Ss.A01 = collection;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                while (true) {
                    EnumC39391nP enumC39391nPA222 = abstractC78133k5.A22();
                    if (enumC39391nPA222 == EnumC39391nP.A01) {
                        break;
                    }
                    try {
                    } catch (PDZ e) {
                        Class cls2 = c92194Ss.A00;
                        C4RL c4rl = new C4RL();
                        ((AbstractC52758Pst) c4rl).A00 = e;
                        ((AbstractC52758Pst) c4rl).A01 = cls2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c4rl.A01 = AnonymousClass001.A0t();
                        c4rl.A00 = c92194Ss;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c92194Ss.A02.add(c4rl);
                        e._roid.A00(c4rl);
                    }
                    if (enumC39391nPA222 != EnumC39391nP.A09) {
                        objA0P2 = abstractC83623uT2 == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT2);
                    } else if (!this._skipNullValues) {
                        objA0P2 = this._nullProvider.B2d(c4mv);
                    }
                    if (objA0P2 != null || !this._skipNullValues) {
                        List list = c92194Ss.A02;
                        if (list.isEmpty()) {
                            c92194Ss.A01.add(objA0P2);
                        } else {
                            ((C4RL) list.get(list.size() - 1)).A01.add(objA0P2);
                        }
                    }
                }
            } else {
                A02(abstractC78133k5, c4mv, collection);
            }
            return collection;
        } catch (Exception e2) {
            if (c4mv != null && !c4mv.A0r(EnumC38931mE.A0R)) {
                C38991mN.A0H(e2);
            }
            throw C79333mP.A03(collection, e2, collection.size());
        }
    }

    @Override // p000X.InterfaceC882849j
    public /* bridge */ /* synthetic */ JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        JsonDeserializer jsonDeserializerA0F;
        AbstractC38111ku abstractC38111kuA04;
        AbstractC38111ku abstractC38111ku;
        Object[] objArr;
        String str;
        AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
        if (abstractC50874OgB == null) {
            jsonDeserializerA0F = null;
        } else if (abstractC50874OgB.A0W()) {
            abstractC38111kuA04 = abstractC50874OgB.A05();
            if (abstractC38111kuA04 == null) {
                abstractC38111ku = this._containerType;
                objArr = new Object[]{abstractC38111ku, AnonymousClass001.A0Y(abstractC50874OgB)};
                str = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'";
                c4mv.A0C(abstractC38111ku, String.format(str, objArr));
                throw C0RU.createAndThrow();
            }
            jsonDeserializerA0F = c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA04);
        } else {
            if (abstractC50874OgB.A0U()) {
                abstractC38111kuA04 = abstractC50874OgB.A04();
                if (abstractC38111kuA04 == null) {
                    abstractC38111ku = this._containerType;
                    objArr = new Object[]{abstractC38111ku, AnonymousClass001.A0Y(abstractC50874OgB)};
                    str = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'";
                    c4mv.A0C(abstractC38111ku, String.format(str, objArr));
                    throw C0RU.createAndThrow();
                }
                jsonDeserializerA0F = c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA04);
            }
            jsonDeserializerA0F = null;
        }
        Boolean boolA0m = A0m(AnonymousClass588.A01, interfaceC56093Rvi, c4mv, Collection.class);
        JsonDeserializer jsonDeserializerA09 = StdDeserializer.A09(interfaceC56093Rvi, c4mv, this._valueDeserializer);
        AbstractC38111ku abstractC38111kuA0B = this._containerType.A0B();
        JsonDeserializer jsonDeserializerA0F2 = jsonDeserializerA09 == null ? c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA0B) : c4mv.A0H(interfaceC56093Rvi, abstractC38111kuA0B, jsonDeserializerA09);
        AbstractC83623uT abstractC83623uTA04 = this._valueTypeDeserializer;
        if (abstractC83623uTA04 != null) {
            abstractC83623uTA04 = abstractC83623uTA04.A04(interfaceC56093Rvi);
        }
        InterfaceC89324Ep interfaceC89324EpA0k = A0k(interfaceC56093Rvi, c4mv, jsonDeserializerA0F2);
        if (AbstractC57752iI.A00(boolA0m, this._unwrapSingle) && interfaceC89324EpA0k == this._nullProvider && jsonDeserializerA0F == this._delegateDeserializer && jsonDeserializerA0F2 == this._valueDeserializer && abstractC83623uTA04 == this._valueTypeDeserializer) {
            return this;
        }
        boolean z = this instanceof ArrayBlockingQueueDeserializer;
        AbstractC38111ku abstractC38111ku2 = this._containerType;
        AbstractC50874OgB abstractC50874OgB2 = this._valueInstantiator;
        return z ? new ArrayBlockingQueueDeserializer(abstractC38111ku2, jsonDeserializerA0F2, jsonDeserializerA0F, interfaceC89324EpA0k, abstractC50874OgB2, abstractC83623uTA04, boolA0m) : new CollectionDeserializer(abstractC38111ku2, jsonDeserializerA0F2, jsonDeserializerA0F, interfaceC89324EpA0k, abstractC50874OgB2, abstractC83623uTA04, boolA0m);
    }
}
