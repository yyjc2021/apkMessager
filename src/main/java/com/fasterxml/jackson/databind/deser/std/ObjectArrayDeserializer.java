package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.lang.reflect.Array;
import java.util.Arrays;
import p000X.AbstractC38111ku;
import p000X.AbstractC57752iI;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass588;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C53933QjD;
import p000X.C79333mP;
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
public class ObjectArrayDeserializer extends ContainerDeserializerBase implements InterfaceC882849j {
    public static final long serialVersionUID = 1;
    public Class _elementClass;
    public JsonDeserializer _elementDeserializer;
    public AbstractC83623uT _elementTypeDeserializer;
    public Object[] _emptyValue;
    public boolean _untyped;

    private Object A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        Object objA0P;
        EnumC38731lu enumC38731lu;
        EnumC38731lu enumC38731luA0N;
        Boolean bool = this._unwrapSingle;
        if (bool != Boolean.TRUE && (bool != null || !c4mv.A0r(EnumC38931mE.A04))) {
            if (!abstractC78133k5.A1b(EnumC39391nP.A0C)) {
                c4mv.A0W(abstractC78133k5, this._containerType);
                throw C0RU.createAndThrow();
            }
            if (this._elementClass != Byte.class) {
                return A0t(abstractC78133k5, c4mv);
            }
            byte[] bArrA29 = abstractC78133k5.A29(c4mv._config._base._defaultBase64);
            int length = bArrA29.length;
            Byte[] bArr = new Byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = Byte.valueOf(bArrA29[i]);
            }
            return bArr;
        }
        if (!abstractC78133k5.A1b(EnumC39391nP.A09)) {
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
                    return A0u(c4mv, enumC38731luA0N, A0Y());
                }
            }
            AbstractC83623uT abstractC83623uT = this._elementTypeDeserializer;
            JsonDeserializer jsonDeserializer = this._elementDeserializer;
            objA0P = abstractC83623uT == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
        } else {
            if (this._skipNullValues) {
                return this._emptyValue;
            }
            objA0P = this._nullProvider.B2d(c4mv);
        }
        Object[] objArr = this._untyped ? new Object[1] : (Object[]) Array.newInstance((Class<?>) this._elementClass, 1);
        objArr[0] = objA0P;
        return objArr;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC83733ug A0M() {
        return EnumC83733ug.CONSTANT;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
        Object[] objArrA06;
        Object objA0P;
        int i;
        if (!abstractC78133k5.A1W()) {
            return A00(abstractC78133k5, c4mv);
        }
        C53933QjD c53933QjDA0T = c4mv.A0T();
        Object[] objArrA03 = c53933QjDA0T.A03();
        AbstractC83623uT abstractC83623uT = this._elementTypeDeserializer;
        int i2 = 0;
        while (true) {
            try {
                EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                if (enumC39391nPA22 == EnumC39391nP.A01) {
                    break;
                }
                try {
                    if (enumC39391nPA22 != EnumC39391nP.A09) {
                        objA0P = abstractC83623uT == null ? this._elementDeserializer.A0P(abstractC78133k5, c4mv) : this._elementDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
                    } else if (this._skipNullValues) {
                        continue;
                    } else {
                        objA0P = this._nullProvider.B2d(c4mv);
                    }
                    objArrA03[i2] = objA0P;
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
        if (this._untyped) {
            int i3 = c53933QjDA0T.A00 + i2;
            objArrA06 = new Object[i3];
            C53933QjD.A01(c53933QjDA0T, objArrA06, objArrA03, i3, i2);
            C53933QjD.A00(c53933QjDA0T);
        } else {
            objArrA06 = c53933QjDA0T.A06(objArrA03, i2, this._elementClass);
        }
        c4mv.A0j(c53933QjDA0T);
        return objArrA06;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        return abstractC83623uT.A06(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws C79333mP {
        Object[] objArrA06;
        Object objA0P;
        int i;
        Object[] objArr = (Object[]) obj;
        if (!abstractC78133k5.A1W()) {
            Object[] objArr2 = (Object[]) A00(abstractC78133k5, c4mv);
            if (objArr2 == null) {
                return objArr;
            }
            int length = objArr.length;
            int length2 = objArr2.length;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length2 + length);
            System.arraycopy(objArr2, 0, objArrCopyOf, length, length2);
            return objArrCopyOf;
        }
        C53933QjD c53933QjDA0T = c4mv.A0T();
        int length3 = objArr.length;
        Object[] objArrA05 = c53933QjDA0T.A05(objArr, length3);
        AbstractC83623uT abstractC83623uT = this._elementTypeDeserializer;
        while (true) {
            try {
                EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                if (enumC39391nPA22 == EnumC39391nP.A01) {
                    break;
                }
                try {
                    if (enumC39391nPA22 != EnumC39391nP.A09) {
                        objA0P = abstractC83623uT == null ? this._elementDeserializer.A0P(abstractC78133k5, c4mv) : this._elementDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
                    } else if (this._skipNullValues) {
                        continue;
                    } else {
                        objA0P = this._nullProvider.B2d(c4mv);
                    }
                    objArrA05[length3] = objA0P;
                    length3 = i;
                } catch (Exception e) {
                    e = e;
                    length3 = i;
                    throw C79333mP.A03(objArrA05, e, c53933QjDA0T.A00 + length3);
                }
                if (length3 >= objArrA05.length) {
                    objArrA05 = c53933QjDA0T.A04(objArrA05);
                    length3 = 0;
                }
                i = length3 + 1;
            } catch (Exception e2) {
                e = e2;
            }
        }
        if (this._untyped) {
            int i2 = c53933QjDA0T.A00 + length3;
            objArrA06 = new Object[i2];
            C53933QjD.A01(c53933QjDA0T, objArrA06, objArrA05, i2, length3);
            C53933QjD.A00(c53933QjDA0T);
        } else {
            objArrA06 = c53933QjDA0T.A06(objArrA05, length3, this._elementClass);
        }
        c4mv.A0j(c53933QjDA0T);
        return objArrA06;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return this._emptyValue;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Array;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return this._elementDeserializer == null && this._elementTypeDeserializer == null;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    public JsonDeserializer A14() {
        return this._elementDeserializer;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        JsonDeserializer jsonDeserializer = this._elementDeserializer;
        Boolean boolA0m = A0m(AnonymousClass588.A01, interfaceC56093Rvi, c4mv, this._containerType._class);
        JsonDeserializer jsonDeserializerA09 = StdDeserializer.A09(interfaceC56093Rvi, c4mv, jsonDeserializer);
        AbstractC38111ku abstractC38111kuA0B = this._containerType.A0B();
        JsonDeserializer jsonDeserializerA0F = jsonDeserializerA09 == null ? c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA0B) : c4mv.A0H(interfaceC56093Rvi, abstractC38111kuA0B, jsonDeserializerA09);
        AbstractC83623uT abstractC83623uTA04 = this._elementTypeDeserializer;
        if (abstractC83623uTA04 != null) {
            abstractC83623uTA04 = abstractC83623uTA04.A04(interfaceC56093Rvi);
        }
        InterfaceC89324Ep interfaceC89324EpA0k = A0k(interfaceC56093Rvi, c4mv, jsonDeserializerA0F);
        if (AbstractC57752iI.A00(boolA0m, this._unwrapSingle) && interfaceC89324EpA0k == this._nullProvider && jsonDeserializerA0F == this._elementDeserializer && abstractC83623uTA04 == this._elementTypeDeserializer) {
            return this;
        }
        ObjectArrayDeserializer objectArrayDeserializer = new ObjectArrayDeserializer(interfaceC89324EpA0k, this, boolA0m);
        objectArrayDeserializer._elementClass = this._elementClass;
        objectArrayDeserializer._untyped = this._untyped;
        objectArrayDeserializer._emptyValue = this._emptyValue;
        objectArrayDeserializer._elementDeserializer = jsonDeserializerA0F;
        objectArrayDeserializer._elementTypeDeserializer = abstractC83623uTA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return objectArrayDeserializer;
    }
}
