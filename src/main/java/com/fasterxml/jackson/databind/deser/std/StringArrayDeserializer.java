package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC38111ku;
import p000X.AbstractC57752iI;
import p000X.AbstractC76803hP;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass588;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18O;
import p000X.C38921mD;
import p000X.C38991mN;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C53933QjD;
import p000X.C79333mP;
import p000X.C83723uf;
import p000X.EnumC38731lu;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.EnumC83733ug;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes10.dex */
public final class StringArrayDeserializer extends StdDeserializer implements InterfaceC882849j {
    public static final long serialVersionUID = 2;
    public JsonDeserializer _elementDeserializer;
    public InterfaceC89324Ep _nullProvider;
    public boolean _skipNullValues;
    public Boolean _unwrapSingle;
    public static final String[] A01 = new String[0];
    public static final StringArrayDeserializer A00 = new StringArrayDeserializer();

    public StringArrayDeserializer() {
        super(String[].class);
        this._elementDeserializer = null;
        this._nullProvider = null;
        this._unwrapSingle = null;
        this._skipNullValues = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public String[] A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
        int i;
        if (!abstractC78133k5.A1W()) {
            return A01(abstractC78133k5, c4mv);
        }
        if (this._elementDeserializer != null) {
            return A02(abstractC78133k5, c4mv, null);
        }
        C53933QjD c53933QjDA0T = c4mv.A0T();
        Object[] objArrA03 = c53933QjDA0T.A03();
        int i2 = 0;
        while (true) {
            try {
                String strA27 = abstractC78133k5.A27();
                try {
                    if (strA27 == null) {
                        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
                        if (enumC39391nPA2C == EnumC39391nP.A01) {
                            String[] strArr = (String[]) c53933QjDA0T.A06(objArrA03, i2, String.class);
                            c4mv.A0j(c53933QjDA0T);
                            return strArr;
                        }
                        if (enumC39391nPA2C != EnumC39391nP.A09) {
                            strA27 = A0w(abstractC78133k5, c4mv, this._nullProvider);
                        } else if (this._skipNullValues) {
                            continue;
                        } else {
                            strA27 = (String) this._nullProvider.B2d(c4mv);
                        }
                    }
                    objArrA03[i2] = strA27;
                    i2 = i;
                } catch (Exception e) {
                    e = e;
                    i2 = i;
                    throw C79333mP.A03(objArrA03, e, c53933QjDA0T.A00 + i2);
                }
                if (i2 >= objArrA03.length) {
                    objArrA03 = c53933QjDA0T.A04(objArrA03);
                    i2 = 0;
                }
                i = i2 + 1;
            } catch (Exception e2) {
                e = e2;
            }
        }
    }

    private final String[] A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        Object objA0w;
        EnumC38731lu enumC38731lu;
        EnumC38731lu enumC38731luA0N;
        Object objA0t;
        Boolean bool = this._unwrapSingle;
        if (bool == Boolean.TRUE || (bool == null && c4mv.A0r(EnumC38931mE.A04))) {
            if (abstractC78133k5.A1b(EnumC39391nP.A09)) {
                objA0w = this._nullProvider.B2d(c4mv);
            } else {
                if (abstractC78133k5.A1b(EnumC39391nP.A0C)) {
                    String strA24 = abstractC78133k5.A24();
                    if (strA24.isEmpty()) {
                        enumC38731luA0N = c4mv.A0O(EnumC39421nW.Array, A0Y(), C0RG.A1O);
                        enumC38731lu = EnumC38731lu.Fail;
                    } else if (StdDeserializer.A0J(strA24)) {
                        EnumC39421nW enumC39421nW = EnumC39421nW.Array;
                        Class clsA0Y = A0Y();
                        enumC38731lu = EnumC38731lu.Fail;
                        enumC38731luA0N = c4mv.A0N(enumC38731lu, enumC39421nW, clsA0Y);
                    }
                    if (enumC38731luA0N != enumC38731lu) {
                        objA0t = (String[]) A0u(c4mv, enumC38731luA0N, A0Y());
                    }
                }
                objA0w = A0w(abstractC78133k5, c4mv, this._nullProvider);
            }
            return new String[]{(String) objA0w};
        }
        if (!abstractC78133k5.A1b(EnumC39391nP.A0C)) {
            c4mv.A0Y(abstractC78133k5, this._valueClass);
            throw C0RU.createAndThrow();
        }
        objA0t = A0t(abstractC78133k5, c4mv);
        return (String[]) objA0t;
    }

    private final String[] A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv, String[] strArr) throws C79333mP {
        int length;
        Object[] objArrA05;
        String str;
        int i;
        C53933QjD c53933QjDA0T = c4mv.A0T();
        if (strArr == null) {
            objArrA05 = c53933QjDA0T.A03();
            length = 0;
        } else {
            length = strArr.length;
            objArrA05 = c53933QjDA0T.A05(strArr, length);
        }
        JsonDeserializer jsonDeserializer = this._elementDeserializer;
        while (true) {
            try {
                try {
                    if (abstractC78133k5.A27() == null) {
                        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
                        if (enumC39391nPA2C == EnumC39391nP.A01) {
                            String[] strArr2 = (String[]) c53933QjDA0T.A06(objArrA05, length, String.class);
                            c4mv.A0j(c53933QjDA0T);
                            return strArr2;
                        }
                        if (enumC39391nPA2C != EnumC39391nP.A09) {
                            str = (String) jsonDeserializer.A0P(abstractC78133k5, c4mv);
                        } else if (this._skipNullValues) {
                            continue;
                        } else {
                            str = (String) this._nullProvider.B2d(c4mv);
                        }
                    } else {
                        str = (String) jsonDeserializer.A0P(abstractC78133k5, c4mv);
                    }
                    objArrA05[length] = str;
                    length = i;
                } catch (Exception e) {
                    e = e;
                    length = i;
                    throw C79333mP.A03(String.class, e, length);
                }
                if (length >= objArrA05.length) {
                    objArrA05 = c53933QjDA0T.A04(objArrA05);
                    length = 0;
                }
                i = length + 1;
            } catch (Exception e2) {
                e = e2;
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC83733ug A0M() {
        return EnumC83733ug.CONSTANT;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        return abstractC83623uT.A06(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws C79333mP {
        String strA27;
        int i;
        String[] strArr = (String[]) obj;
        if (!abstractC78133k5.A1W()) {
            String[] strArrA01 = A01(abstractC78133k5, c4mv);
            if (strArrA01 == null) {
                return strArr;
            }
            int length = strArr.length;
            int length2 = strArrA01.length;
            String[] strArr2 = new String[length2 + length];
            System.arraycopy(strArr, 0, strArr2, 0, length);
            System.arraycopy(strArrA01, 0, strArr2, length, length2);
            return strArr2;
        }
        if (this._elementDeserializer != null) {
            return A02(abstractC78133k5, c4mv, strArr);
        }
        C53933QjD c53933QjDA0T = c4mv.A0T();
        int length3 = strArr.length;
        Object[] objArrA05 = c53933QjDA0T.A05(strArr, length3);
        while (true) {
            try {
                strA27 = abstractC78133k5.A27();
                if (strA27 == null) {
                    EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
                    if (enumC39391nPA2C == EnumC39391nP.A01) {
                        Object[] objArrA06 = c53933QjDA0T.A06(objArrA05, length3, String.class);
                        c4mv.A0j(c53933QjDA0T);
                        return objArrA06;
                    }
                    if (enumC39391nPA2C != EnumC39391nP.A09) {
                        strA27 = A0w(abstractC78133k5, c4mv, this._nullProvider);
                    } else {
                        if (this._skipNullValues) {
                            return A01;
                        }
                        strA27 = (String) this._nullProvider.B2d(c4mv);
                    }
                }
                if (length3 >= objArrA05.length) {
                    objArrA05 = c53933QjDA0T.A04(objArrA05);
                    length3 = 0;
                }
                i = length3 + 1;
            } catch (Exception e) {
                e = e;
            }
            try {
                objArrA05[length3] = strA27;
                length3 = i;
            } catch (Exception e2) {
                e = e2;
                length3 = i;
                throw C79333mP.A03(objArrA05, e, c53933QjDA0T.A00 + length3);
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return A01;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Array;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        return Boolean.TRUE;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        JsonDeserializer jsonDeserializerA09 = StdDeserializer.A09(interfaceC56093Rvi, c4mv, this._elementDeserializer);
        AbstractC38111ku abstractC38111kuA0D = AbstractC76803hP.A0D(c4mv._config, String.class);
        JsonDeserializer jsonDeserializerA0F = jsonDeserializerA09 == null ? c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA0D) : c4mv.A0H(interfaceC56093Rvi, abstractC38111kuA0D, jsonDeserializerA09);
        Boolean boolA0m = A0m(AnonymousClass588.A01, interfaceC56093Rvi, c4mv, String[].class);
        InterfaceC89324Ep interfaceC89324EpA0k = A0k(interfaceC56093Rvi, c4mv, jsonDeserializerA0F);
        if (jsonDeserializerA0F != null && C38991mN.A0N(jsonDeserializerA0F)) {
            jsonDeserializerA0F = null;
        }
        if (this._elementDeserializer == jsonDeserializerA0F && AbstractC57752iI.A00(this._unwrapSingle, boolA0m) && this._nullProvider == interfaceC89324EpA0k) {
            return this;
        }
        StringArrayDeserializer stringArrayDeserializer = new StringArrayDeserializer(String[].class);
        stringArrayDeserializer._elementDeserializer = jsonDeserializerA0F;
        stringArrayDeserializer._nullProvider = interfaceC89324EpA0k;
        stringArrayDeserializer._unwrapSingle = boolA0m;
        stringArrayDeserializer._skipNullValues = C18O.A1W(interfaceC89324EpA0k, C83723uf.A01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return stringArrayDeserializer;
    }
}
