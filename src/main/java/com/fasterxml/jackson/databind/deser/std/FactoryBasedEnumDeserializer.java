package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.IOException;
import p000X.AbstractC38111ku;
import p000X.AbstractC50874OgB;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass581;
import p000X.C0RU;
import p000X.C1084557k;
import p000X.C38921mD;
import p000X.C38991mN;
import p000X.C39001mO;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C53772Qal;
import p000X.C79333mP;
import p000X.EnumC38841m5;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.QZZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public class FactoryBasedEnumDeserializer extends StdDeserializer implements InterfaceC882849j {
    public static final long serialVersionUID = 1;
    public volatile transient QZZ A00;
    public AnonymousClass581[] _creatorProps;
    public JsonDeserializer _deser;
    public C1084557k _factory;
    public boolean _hasArgs;
    public AbstractC38111ku _inputType;
    public AbstractC50874OgB _valueInstantiator;

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0096, code lost:
    
        if ((r4 instanceof p000X.C4S8) != false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Throwable {
        AbstractC38111ku abstractC38111kuA0f;
        Object[] objArr;
        String str;
        Object objA25;
        JsonDeserializer jsonDeserializer = this._deser;
        if (jsonDeserializer != null) {
            objA25 = jsonDeserializer.A0P(abstractC78133k5, c4mv);
        } else {
            if (this._hasArgs) {
                if (this._creatorProps != null) {
                    if (!abstractC78133k5.A1X()) {
                        if (!this._valueInstantiator.A0T()) {
                            abstractC38111kuA0f = A0f(c4mv);
                            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
                            objArr = new Object[]{C38991mN.A04(abstractC38111kuA0f), this._factory, EnumC39391nP.A00(enumC39391nPA2C), enumC39391nPA2C.name()};
                            str = "Input mismatch reading Enum %s: properties-based `@JsonCreator` (%s) expects Object Value, got %s (`JsonToken.%s`)";
                        }
                        throw C4R4.A00(c4mv.A00, abstractC38111kuA0f, String.format(str, objArr));
                    }
                    QZZ qzzA00 = this.A00;
                    if (qzzA00 == null) {
                        qzzA00 = QZZ.A00(c4mv, this._valueInstantiator, this._creatorProps, c4mv._config.A09(EnumC38841m5.A02));
                        this.A00 = qzzA00;
                    }
                    abstractC78133k5.A22();
                    C53772Qal c53772QalA01 = qzzA00.A01(abstractC78133k5, c4mv, null);
                    EnumC39391nP enumC39391nPA2C2 = abstractC78133k5.A2C();
                    while (enumC39391nPA2C2 == EnumC39391nP.A03) {
                        String strA1p = abstractC78133k5.A1p();
                        abstractC78133k5.A22();
                        AnonymousClass581 anonymousClass581 = (AnonymousClass581) qzzA00.A01.get(strA1p);
                        if (c53772QalA01.A04(strA1p)) {
                            if (anonymousClass581 == null) {
                                continue;
                            } else {
                                try {
                                    c53772QalA01.A03(anonymousClass581, anonymousClass581.A0F(abstractC78133k5, c4mv));
                                } catch (Exception e) {
                                    e = e;
                                    Class clsA0Y = A0Y();
                                    String str2 = anonymousClass581._propName._simpleName;
                                    C39001mO[] c39001mOArr = C38991mN.A01;
                                    while (e.getCause() != null) {
                                        e = e.getCause();
                                    }
                                    if (!(e instanceof Error)) {
                                        if (c4mv != null) {
                                            boolean z = c4mv.A0r(EnumC38931mE.A0R);
                                            if (e instanceof IOException) {
                                                if (z) {
                                                }
                                            } else if (!z) {
                                                C38991mN.A0H(e);
                                            }
                                            throw C79333mP.A02(clsA0Y, str2, e);
                                        }
                                    }
                                    throw e;
                                }
                            }
                        } else if (anonymousClass581 == null) {
                            abstractC78133k5.A2B();
                        }
                        enumC39391nPA2C2 = abstractC78133k5.A22();
                    }
                    return qzzA00.A02(c4mv, c53772QalA01);
                }
                EnumC39391nP enumC39391nPA2C3 = abstractC78133k5.A2C();
                if (enumC39391nPA2C3 == EnumC39391nP.A05) {
                    boolean z2 = c4mv.A0r(EnumC38931mE.A0M);
                    if (z2) {
                        enumC39391nPA2C3 = abstractC78133k5.A22();
                    }
                    if (enumC39391nPA2C3 == null || !enumC39391nPA2C3._isScalar) {
                        abstractC38111kuA0f = A0f(c4mv);
                        objArr = new Object[]{C38991mN.A04(abstractC38111kuA0f), this._factory, EnumC39391nP.A00(enumC39391nPA2C3), enumC39391nPA2C3.name()};
                        str = "Input mismatch reading Enum %s: properties-based `@JsonCreator` (%s) expects String Value, got %s (`JsonToken.%s`)";
                        throw C4R4.A00(c4mv.A00, abstractC38111kuA0f, String.format(str, objArr));
                    }
                    objA25 = abstractC78133k5.A25();
                    if (z2 && abstractC78133k5.A22() != EnumC39391nP.A01) {
                        A0z(c4mv);
                        throw C0RU.createAndThrow();
                    }
                }
                c4mv.A0o(this._valueClass, e);
                throw C0RU.createAndThrow();
            }
            abstractC78133k5.A2B();
            try {
                return this._factory.A0J();
            } catch (Exception e2) {
                e = e2;
                C39001mO[] c39001mOArr2 = C38991mN.A01;
                while (e.getCause() != null) {
                    e = e.getCause();
                }
                if (e instanceof IOException) {
                    throw e;
                }
            }
        }
        try {
            return this._factory.A00.invoke(this._valueClass, objA25);
        } catch (Exception e3) {
            e = e3;
            C39001mO[] c39001mOArr3 = C38991mN.A01;
            while (e.getCause() != null) {
                e = e.getCause();
            }
            if (e instanceof IOException) {
                throw e;
            }
            if ((e instanceof IllegalArgumentException) && c4mv.A0r(EnumC38931mE.A0J)) {
                return null;
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Enum;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        return Boolean.FALSE;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return true;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        AbstractC38111ku abstractC38111ku;
        if (this._deser != null || (abstractC38111ku = this._inputType) == null || this._creatorProps != null) {
            return this;
        }
        JsonDeserializer jsonDeserializerA0F = c4mv.A0F(interfaceC56093Rvi, abstractC38111ku);
        FactoryBasedEnumDeserializer factoryBasedEnumDeserializer = new FactoryBasedEnumDeserializer(this._valueClass);
        factoryBasedEnumDeserializer._inputType = this._inputType;
        factoryBasedEnumDeserializer._factory = this._factory;
        factoryBasedEnumDeserializer._hasArgs = this._hasArgs;
        factoryBasedEnumDeserializer._valueInstantiator = this._valueInstantiator;
        factoryBasedEnumDeserializer._creatorProps = this._creatorProps;
        factoryBasedEnumDeserializer._deser = jsonDeserializerA0F;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return factoryBasedEnumDeserializer;
    }
}
