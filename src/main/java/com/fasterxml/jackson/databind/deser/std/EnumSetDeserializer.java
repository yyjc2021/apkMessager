package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.util.EnumSet;
import p000X.AbstractC38111ku;
import p000X.AbstractC57752iI;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass588;
import p000X.C0RU;
import p000X.C18O;
import p000X.C38921mD;
import p000X.C4MV;
import p000X.C79333mP;
import p000X.C83723uf;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public class EnumSetDeserializer extends StdDeserializer implements InterfaceC882849j {
    public static final long serialVersionUID = 2;
    public JsonDeserializer _enumDeserializer;
    public AbstractC38111ku _enumType;
    public InterfaceC89324Ep _nullProvider;
    public boolean _skipNullValues;
    public Boolean _unwrapSingle;
    public AbstractC83623uT _valueTypeDeserializer;

    public EnumSetDeserializer(AbstractC38111ku abstractC38111ku, AbstractC83623uT abstractC83623uT) {
        super(EnumSet.class);
        this._enumType = abstractC38111ku;
        if (!abstractC38111ku.A0a()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Type ");
            sbA0k.append(abstractC38111ku);
            throw AnonymousClass001.A0M(" not Java Enum type", sbA0k);
        }
        this._enumDeserializer = null;
        this._valueTypeDeserializer = abstractC83623uT;
        this._unwrapSingle = null;
        this._nullProvider = null;
        this._skipNullValues = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public EnumSet A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
        EnumSet enumSetNoneOf = EnumSet.noneOf(this._enumType._class);
        if (abstractC78133k5.A1W()) {
            A02(abstractC78133k5, c4mv, enumSetNoneOf);
            return enumSetNoneOf;
        }
        A01(abstractC78133k5, c4mv, enumSetNoneOf);
        return enumSetNoneOf;
    }

    private void A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv, EnumSet enumSet) throws C79333mP {
        Boolean bool = this._unwrapSingle;
        if (bool != Boolean.TRUE && (bool != null || !c4mv.A0r(EnumC38931mE.A04))) {
            c4mv.A0Y(abstractC78133k5, EnumSet.class);
        } else {
            if (!abstractC78133k5.A1b(EnumC39391nP.A09)) {
                try {
                    Enum r0 = (Enum) this._enumDeserializer.A0P(abstractC78133k5, c4mv);
                    if (r0 != null) {
                        enumSet.add(r0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    throw C79333mP.A03(enumSet, e, enumSet.size());
                }
            }
            c4mv.A0W(abstractC78133k5, this._enumType);
        }
        throw C0RU.createAndThrow();
    }

    private final void A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv, EnumSet enumSet) throws C79333mP {
        Enum r0;
        AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
        while (true) {
            try {
                EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                if (enumC39391nPA22 == EnumC39391nP.A01) {
                    return;
                }
                if (enumC39391nPA22 != EnumC39391nP.A09) {
                    r0 = abstractC83623uT == null ? (Enum) this._enumDeserializer.A0P(abstractC78133k5, c4mv) : (Enum) this._enumDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
                } else if (!this._skipNullValues) {
                    r0 = (Enum) this._nullProvider.B2d(c4mv);
                }
                if (r0 != null) {
                    enumSet.add(r0);
                }
            } catch (Exception e) {
                throw C79333mP.A03(enumSet, e, enumSet.size());
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        return abstractC83623uT.A06(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws C79333mP {
        EnumSet enumSet = (EnumSet) obj;
        if (abstractC78133k5.A1W()) {
            A02(abstractC78133k5, c4mv, enumSet);
            return enumSet;
        }
        A01(abstractC78133k5, c4mv, enumSet);
        return enumSet;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return EnumSet.noneOf(this._enumType._class);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Collection;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        return Boolean.TRUE;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return this._enumType._valueHandler == null && this._valueTypeDeserializer == null;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        Boolean boolA0m = A0m(AnonymousClass588.A01, interfaceC56093Rvi, c4mv, EnumSet.class);
        JsonDeserializer jsonDeserializer = this._enumDeserializer;
        AbstractC38111ku abstractC38111ku = this._enumType;
        JsonDeserializer jsonDeserializerA0F = jsonDeserializer == null ? c4mv.A0F(interfaceC56093Rvi, abstractC38111ku) : c4mv.A0H(interfaceC56093Rvi, abstractC38111ku, jsonDeserializer);
        AbstractC83623uT abstractC83623uTA04 = this._valueTypeDeserializer;
        if (abstractC83623uTA04 != null) {
            abstractC83623uTA04 = abstractC83623uTA04.A04(interfaceC56093Rvi);
        }
        InterfaceC89324Ep interfaceC89324EpA0k = A0k(interfaceC56093Rvi, c4mv, jsonDeserializerA0F);
        if (AbstractC57752iI.A00(this._unwrapSingle, boolA0m) && this._enumDeserializer == jsonDeserializerA0F && this._valueTypeDeserializer == abstractC83623uTA04 && this._nullProvider == jsonDeserializerA0F) {
            return this;
        }
        EnumSetDeserializer enumSetDeserializer = new EnumSetDeserializer(this);
        enumSetDeserializer._enumType = this._enumType;
        enumSetDeserializer._enumDeserializer = jsonDeserializerA0F;
        enumSetDeserializer._valueTypeDeserializer = this._valueTypeDeserializer;
        enumSetDeserializer._nullProvider = interfaceC89324EpA0k;
        enumSetDeserializer._skipNullValues = C18O.A1W(interfaceC89324EpA0k, C83723uf.A01);
        enumSetDeserializer._unwrapSingle = boolA0m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return enumSetDeserializer;
    }
}
