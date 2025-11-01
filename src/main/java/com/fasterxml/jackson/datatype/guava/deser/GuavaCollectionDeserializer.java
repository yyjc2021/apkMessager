package com.fasterxml.jackson.datatype.guava.deser;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.NaturalOrdering;
import com.google.common.collect.RegularImmutableMultiset;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.RegularImmutableSortedMultiset;
import com.google.common.collect.RegularImmutableSortedSet;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Collection;
import p000X.AbstractC38111ku;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass588;
import p000X.C0RU;
import p000X.C1284663h;
import p000X.C1C4;
import p000X.C1F6;
import p000X.C38991mN;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C63j;
import p000X.C678337e;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC83833ut;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class GuavaCollectionDeserializer extends ContainerDeserializerBase implements InterfaceC882849j {
    public static final long serialVersionUID = 1;
    public JsonDeserializer _valueDeserializer;
    public AbstractC83623uT _valueTypeDeserializer;

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00b7: INVOKE (r6v0 ?? I:X.4MV), (r7v0 ?? I:X.3k5), (r8 I:X.1nP), (r9 I:X.1ku), (r10 I:java.lang.String), (r11 I:java.lang.Object[]) VIRTUAL call: X.4MV.A0V(X.3k5, X.1nP, X.1ku, java.lang.String, java.lang.Object[]):void A[MD:(X.3k5, X.1nP, X.1ku, java.lang.String, java.lang.Object[]):void VARARG throws X.4R4 (m)], block:B:157:0x00a7 */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        Object objA0P;
        C1C4 c63j;
        EnumC39391nP enumC39391nPA0V;
        Object objA0P2;
        Object objA0P3;
        if (!abstractC78133k5.A1W()) {
            if (!c4mv.A0r(EnumC38931mE.A04)) {
                c4mv.A0Y(abstractC78133k5, this._valueClass);
                throw C0RU.createAndThrow();
            }
            JsonDeserializer jsonDeserializer = this._valueDeserializer;
            AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
            if (abstractC78133k5.A19() != EnumC39391nP.A09) {
                objA0P = abstractC83623uT == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
            } else {
                if (this._skipNullValues) {
                    return A15();
                }
                objA0P = this._nullProvider.B2d(c4mv);
            }
            if (this instanceof ImmutableSortedSetDeserializer) {
                c63j = new C678337e(NaturalOrdering.A02);
            } else {
                if (!(this instanceof ImmutableSortedMultisetDeserializer)) {
                    if (this instanceof ImmutableSetDeserializer) {
                        return new SingletonImmutableSet(objA0P);
                    }
                    if (this instanceof ImmutableMultisetDeserializer) {
                        C1284663h c1284663h = new C1284663h(4);
                        c1284663h.A02(objA0P);
                        return c1284663h.build();
                    }
                    if (this instanceof ImmutableListDeserializer) {
                        return ImmutableList.m411of(objA0P);
                    }
                    InterfaceC83833ut interfaceC83833utA16 = ((GuavaMultisetDeserializer) this).A16();
                    interfaceC83833utA16.add(objA0P);
                    return interfaceC83833utA16;
                }
                c63j = new C63j(NaturalOrdering.A02);
            }
            c63j.add(objA0P);
            return c63j.build();
        }
        try {
            if (this instanceof GuavaMultisetDeserializer) {
                GuavaMultisetDeserializer guavaMultisetDeserializer = (GuavaMultisetDeserializer) this;
                JsonDeserializer jsonDeserializer2 = guavaMultisetDeserializer._valueDeserializer;
                AbstractC83623uT abstractC83623uT2 = guavaMultisetDeserializer._valueTypeDeserializer;
                InterfaceC83833ut interfaceC83833utA162 = guavaMultisetDeserializer.A16();
                while (true) {
                    EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                    if (enumC39391nPA22 == EnumC39391nP.A01) {
                        return interfaceC83833utA162;
                    }
                    if (enumC39391nPA22 != EnumC39391nP.A09) {
                        objA0P3 = abstractC83623uT2 == null ? jsonDeserializer2.A0P(abstractC78133k5, c4mv) : jsonDeserializer2.A0Q(abstractC78133k5, c4mv, abstractC83623uT2);
                    } else if (!guavaMultisetDeserializer._skipNullValues) {
                        objA0P3 = guavaMultisetDeserializer._nullProvider.B2d(c4mv);
                        if (objA0P3 == null) {
                            interfaceC83833utA162.add(null);
                        }
                    }
                    interfaceC83833utA162.add(objA0P3);
                }
            } else {
                GuavaImmutableCollectionDeserializer guavaImmutableCollectionDeserializer = (GuavaImmutableCollectionDeserializer) this;
                JsonDeserializer jsonDeserializer3 = guavaImmutableCollectionDeserializer._valueDeserializer;
                AbstractC83623uT abstractC83623uT3 = guavaImmutableCollectionDeserializer._valueTypeDeserializer;
                C1C4 c678337e = guavaImmutableCollectionDeserializer instanceof ImmutableSortedSetDeserializer ? new C678337e(NaturalOrdering.A02) : guavaImmutableCollectionDeserializer instanceof ImmutableSortedMultisetDeserializer ? new C63j(NaturalOrdering.A02) : guavaImmutableCollectionDeserializer instanceof ImmutableSetDeserializer ? new C1F6() : guavaImmutableCollectionDeserializer instanceof ImmutableMultisetDeserializer ? new C1284663h(4) : ImmutableList.builder();
                while (true) {
                    EnumC39391nP enumC39391nPA222 = abstractC78133k5.A22();
                    if (enumC39391nPA222 == EnumC39391nP.A01) {
                        return c678337e.build();
                    }
                    if (enumC39391nPA222 != EnumC39391nP.A09) {
                        objA0P2 = abstractC83623uT3 == null ? jsonDeserializer3.A0P(abstractC78133k5, c4mv) : jsonDeserializer3.A0Q(abstractC78133k5, c4mv, abstractC83623uT3);
                    } else if (!guavaImmutableCollectionDeserializer._skipNullValues) {
                        objA0P2 = guavaImmutableCollectionDeserializer._nullProvider.B2d(c4mv);
                    }
                    if (objA0P2 == null) {
                        c678337e.add((Object) null);
                    } else {
                        c678337e.add(objA0P2);
                    }
                }
            }
        } catch (NullPointerException unused) {
            c4mv.A0V(abstractC78133k5, enumC39391nPA0V, this._valueType, "Guava `Collection` of type %s does not accept `null` values", C38991mN.A04(A0f(c4mv)));
            throw C0RU.createAndThrow();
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

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    public JsonDeserializer A14() {
        return this._valueDeserializer;
    }

    public Object A15() {
        return this instanceof ImmutableSortedSetDeserializer ? RegularImmutableSortedSet.A01 : this instanceof ImmutableSortedMultisetDeserializer ? RegularImmutableSortedMultiset.A04 : this instanceof ImmutableSetDeserializer ? RegularImmutableSet.A05 : this instanceof ImmutableMultisetDeserializer ? RegularImmutableMultiset.A03 : this instanceof ImmutableListDeserializer ? ImmutableList.m410of() : ((GuavaMultisetDeserializer) this).A16();
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        Boolean boolA0m = A0m(AnonymousClass588.A01, interfaceC56093Rvi, c4mv, Collection.class);
        JsonDeserializer jsonDeserializerA09 = StdDeserializer.A09(interfaceC56093Rvi, c4mv, this._valueDeserializer);
        AbstractC83623uT abstractC83623uTA04 = this._valueTypeDeserializer;
        if (jsonDeserializerA09 == null) {
            jsonDeserializerA09 = c4mv.A0F(interfaceC56093Rvi, this._containerType.A0B());
        }
        if (abstractC83623uTA04 != null) {
            abstractC83623uTA04 = abstractC83623uTA04.A04(interfaceC56093Rvi);
        }
        InterfaceC89324Ep interfaceC89324EpA0k = A0k(interfaceC56093Rvi, c4mv, jsonDeserializerA09);
        if (boolA0m == this._unwrapSingle && interfaceC89324EpA0k == this._nullProvider && jsonDeserializerA09 == this._valueDeserializer && abstractC83623uTA04 == this._valueTypeDeserializer) {
            return this;
        }
        if (this instanceof ImmutableSortedSetDeserializer) {
            return new ImmutableSortedSetDeserializer(this._containerType, jsonDeserializerA09, interfaceC89324EpA0k, abstractC83623uTA04, boolA0m);
        }
        if (this instanceof ImmutableSortedMultisetDeserializer) {
            return new ImmutableSortedMultisetDeserializer(this._containerType, jsonDeserializerA09, interfaceC89324EpA0k, abstractC83623uTA04, boolA0m);
        }
        if (this instanceof ImmutableSetDeserializer) {
            return new ImmutableSetDeserializer(this._containerType, jsonDeserializerA09, interfaceC89324EpA0k, abstractC83623uTA04, boolA0m);
        }
        if (this instanceof ImmutableMultisetDeserializer) {
            return new ImmutableMultisetDeserializer(this._containerType, jsonDeserializerA09, interfaceC89324EpA0k, abstractC83623uTA04, boolA0m);
        }
        if (this instanceof ImmutableListDeserializer) {
            return new ImmutableListDeserializer(this._containerType, jsonDeserializerA09, interfaceC89324EpA0k, abstractC83623uTA04, boolA0m);
        }
        if (this instanceof TreeMultisetDeserializer) {
            TreeMultisetDeserializer treeMultisetDeserializer = new TreeMultisetDeserializer(this._containerType, interfaceC89324EpA0k, boolA0m);
            treeMultisetDeserializer._valueTypeDeserializer = abstractC83623uTA04;
            treeMultisetDeserializer._valueDeserializer = jsonDeserializerA09;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return treeMultisetDeserializer;
        }
        boolean z = this instanceof LinkedHashMultisetDeserializer;
        AbstractC38111ku abstractC38111ku = this._containerType;
        if (z) {
            LinkedHashMultisetDeserializer linkedHashMultisetDeserializer = new LinkedHashMultisetDeserializer(abstractC38111ku, interfaceC89324EpA0k, boolA0m);
            linkedHashMultisetDeserializer._valueTypeDeserializer = abstractC83623uTA04;
            linkedHashMultisetDeserializer._valueDeserializer = jsonDeserializerA09;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return linkedHashMultisetDeserializer;
        }
        HashMultisetDeserializer hashMultisetDeserializer = new HashMultisetDeserializer(abstractC38111ku, interfaceC89324EpA0k, boolA0m);
        hashMultisetDeserializer._valueTypeDeserializer = abstractC83623uTA04;
        hashMultisetDeserializer._valueDeserializer = jsonDeserializerA09;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return hashMultisetDeserializer;
    }
}
