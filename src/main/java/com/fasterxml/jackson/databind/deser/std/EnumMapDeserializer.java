package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.EnumMap;
import p000X.AbstractC38111ku;
import p000X.AbstractC50874OgB;
import p000X.AbstractC78133k5;
import p000X.AbstractC83613uS;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass581;
import p000X.C0RU;
import p000X.C18N;
import p000X.C38991mN;
import p000X.C45M;
import p000X.C4HE;
import p000X.C4MV;
import p000X.C4RK;
import p000X.C53772Qal;
import p000X.EnumC38841m5;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;
import p000X.QZZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public class EnumMapDeserializer extends ContainerDeserializerBase implements C45M, InterfaceC882849j {
    public static final long serialVersionUID = 1;
    public JsonDeserializer _delegateDeserializer;
    public Class _enumClass;
    public AbstractC83613uS _keyDeserializer;
    public QZZ _propertyBasedCreator;
    public JsonDeserializer _valueDeserializer;
    public AbstractC50874OgB _valueInstantiator;
    public AbstractC83623uT _valueTypeDeserializer;

    @NeverInline
    public EnumMapDeserializer(AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, AbstractC50874OgB abstractC50874OgB, AbstractC83623uT abstractC83623uT) {
        super(abstractC38111ku, (InterfaceC89324Ep) null, (Boolean) null);
        this._enumClass = abstractC38111ku.A0C()._class;
        this._keyDeserializer = null;
        this._valueDeserializer = jsonDeserializer;
        this._valueTypeDeserializer = abstractC83623uT;
        this._valueInstantiator = abstractC50874OgB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:32:0x0095, B:20:0x005b, B:22:0x005f, B:24:0x0063, B:25:0x006a, B:27:0x006e, B:28:0x0075, B:33:0x009c), top: B:61:0x005b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0090 -> B:9:0x001b). Please report as a decompilation issue!!! */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumMap A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Throwable {
        EnumMap enumMapA01;
        Object objA0s;
        Object objA0P;
        QZZ qzz = this._propertyBasedCreator;
        if (qzz == null) {
            JsonDeserializer jsonDeserializer = this._delegateDeserializer;
            if (jsonDeserializer == null) {
                int iA14 = abstractC78133k5.A14();
                if (iA14 != 1 && iA14 != 2) {
                    if (iA14 == 3) {
                        objA0s = A0s(abstractC78133k5, c4mv);
                    } else if (iA14 != 5) {
                        if (iA14 != 6) {
                            C4HE.A01(abstractC78133k5, c4mv, this);
                            throw C0RU.createAndThrow();
                        }
                        objA0s = A0t(abstractC78133k5, c4mv);
                    }
                }
                enumMapA01 = A01(c4mv, this);
                A02(abstractC78133k5, c4mv, enumMapA01);
                return enumMapA01;
            }
            objA0s = this._valueInstantiator.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
            return (EnumMap) objA0s;
        }
        String strA26 = null;
        C53772Qal c53772QalA01 = qzz.A01(abstractC78133k5, c4mv, null);
        if (abstractC78133k5.A1X()) {
            strA26 = abstractC78133k5.A26();
        } else if (abstractC78133k5.A1b(EnumC39391nP.A03)) {
            strA26 = abstractC78133k5.A1p();
        }
        if (strA26 == null) {
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            AnonymousClass581 anonymousClass581 = (AnonymousClass581) qzz.A01.get(strA26);
            if (anonymousClass581 == null) {
                Object objA00 = this._keyDeserializer.A00(c4mv, strA26);
                if (objA00 != null) {
                    try {
                        if (enumC39391nPA22 != EnumC39391nP.A09) {
                            AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
                            objA0P = abstractC83623uT == null ? this._valueDeserializer.A0P(abstractC78133k5, c4mv) : this._valueDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
                        } else if (!this._skipNullValues) {
                            objA0P = this._nullProvider.B2d(c4mv);
                        }
                        C4RK c4rk = new C4RK(c53772QalA01.A03, objA0P);
                        c4rk.A00 = objA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c53772QalA01.A03 = c4rk;
                    } catch (Exception e) {
                        ContainerDeserializerBase.A06(c4mv, this._containerType._class, strA26, e);
                        throw C0RU.createAndThrow();
                    }
                } else {
                    if (!c4mv.A0r(EnumC38931mE.A0J)) {
                        c4mv.A0m(this._enumClass, strA26, "value not one of declared Enum instance names for %s", this._containerType.A0C());
                        throw C0RU.createAndThrow();
                    }
                    abstractC78133k5.A22();
                    abstractC78133k5.A2B();
                }
            } else if (c53772QalA01.A03(anonymousClass581, anonymousClass581.A0F(abstractC78133k5, c4mv))) {
                abstractC78133k5.A22();
                enumMapA01 = (EnumMap) qzz.A02(c4mv, c53772QalA01);
                A02(abstractC78133k5, c4mv, enumMapA01);
                return enumMapA01;
            }
            strA26 = abstractC78133k5.A26();
            if (strA26 == null) {
                return (EnumMap) qzz.A02(c4mv, c53772QalA01);
            }
        }
    }

    public static EnumMap A01(C4MV c4mv, EnumMapDeserializer enumMapDeserializer) throws IOException {
        AbstractC50874OgB abstractC50874OgB = enumMapDeserializer._valueInstantiator;
        if (abstractC50874OgB == null) {
            return new EnumMap(enumMapDeserializer._enumClass);
        }
        try {
            if (abstractC50874OgB.A0V()) {
                return (EnumMap) abstractC50874OgB.A0A(c4mv);
            }
            c4mv.A0f(abstractC50874OgB, enumMapDeserializer.A0Y(), "no default constructor found", C18N.A1Z());
            throw C0RU.createAndThrow();
        } catch (IOException e) {
            C38991mN.A0E(c4mv, e);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0025 -> B:13:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv, EnumMap enumMap) throws Throwable {
        String strA26;
        Object objA0P;
        abstractC78133k5.A1O(enumMap);
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
        if (abstractC78133k5.A1X()) {
            strA26 = abstractC78133k5.A26();
        } else {
            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
            EnumC39391nP enumC39391nP = EnumC39391nP.A03;
            if (enumC39391nPA2C != enumC39391nP) {
                if (enumC39391nPA2C != EnumC39391nP.A02) {
                    c4mv.A0a(enumC39391nP, this, null, new Object[0]);
                    throw C0RU.createAndThrow();
                }
                return;
            }
            strA26 = abstractC78133k5.A1p();
        }
        if (strA26 == null) {
            Enum r2 = (Enum) this._keyDeserializer.A00(c4mv, strA26);
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            if (r2 != null) {
                try {
                    if (enumC39391nPA22 != EnumC39391nP.A09) {
                        objA0P = abstractC83623uT == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
                    } else if (!this._skipNullValues) {
                        objA0P = this._nullProvider.B2d(c4mv);
                    }
                    enumMap.put((EnumMap) r2, (Enum) objA0P);
                } catch (Exception e) {
                    ContainerDeserializerBase.A06(c4mv, enumMap, strA26, e);
                    throw C0RU.createAndThrow();
                }
            } else {
                if (!c4mv.A0r(EnumC38931mE.A0J)) {
                    c4mv.A0m(this._enumClass, strA26, "value not one of declared Enum instance names for %s", this._containerType.A0C());
                    throw C0RU.createAndThrow();
                }
                abstractC78133k5.A2B();
            }
            strA26 = abstractC78133k5.A26();
            if (strA26 == null) {
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        return abstractC83623uT.A07(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws Throwable {
        EnumMap enumMap = (EnumMap) obj;
        A02(abstractC78133k5, c4mv, enumMap);
        return enumMap;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Map;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return this._valueDeserializer == null && this._keyDeserializer == null && this._valueTypeDeserializer == null;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        AbstractC83613uS abstractC83613uSA0L = this._keyDeserializer;
        if (abstractC83613uSA0L == null) {
            abstractC83613uSA0L = c4mv.A0L(this._containerType.A0C());
        }
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        AbstractC38111ku abstractC38111kuA0B = this._containerType.A0B();
        JsonDeserializer jsonDeserializerA0F = jsonDeserializer == null ? c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA0B) : c4mv.A0H(interfaceC56093Rvi, abstractC38111kuA0B, jsonDeserializer);
        AbstractC83623uT abstractC83623uTA04 = this._valueTypeDeserializer;
        if (abstractC83623uTA04 != null) {
            abstractC83623uTA04 = abstractC83623uTA04.A04(interfaceC56093Rvi);
        }
        InterfaceC89324Ep interfaceC89324EpA0k = A0k(interfaceC56093Rvi, c4mv, jsonDeserializerA0F);
        if (abstractC83613uSA0L == this._keyDeserializer && interfaceC89324EpA0k == this._nullProvider && jsonDeserializerA0F == this._valueDeserializer && abstractC83623uTA04 == this._valueTypeDeserializer) {
            return this;
        }
        EnumMapDeserializer enumMapDeserializer = new EnumMapDeserializer(interfaceC89324EpA0k, this, this._unwrapSingle);
        enumMapDeserializer._enumClass = this._enumClass;
        enumMapDeserializer._keyDeserializer = abstractC83613uSA0L;
        enumMapDeserializer._valueDeserializer = jsonDeserializerA0F;
        enumMapDeserializer._valueTypeDeserializer = abstractC83623uTA04;
        enumMapDeserializer._valueInstantiator = this._valueInstantiator;
        enumMapDeserializer._delegateDeserializer = this._delegateDeserializer;
        enumMapDeserializer._propertyBasedCreator = this._propertyBasedCreator;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return enumMapDeserializer;
    }

    @Override // p000X.C45M
    public void CsC(C4MV c4mv) {
        AbstractC38111ku abstractC38111kuA04;
        AbstractC38111ku abstractC38111ku;
        Object[] objArr;
        String str;
        AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
        if (abstractC50874OgB != null) {
            if (abstractC50874OgB.A0W()) {
                abstractC38111kuA04 = abstractC50874OgB.A05();
                if (abstractC38111kuA04 == null) {
                    abstractC38111ku = this._containerType;
                    objArr = new Object[]{abstractC38111ku, AnonymousClass001.A0Y(abstractC50874OgB)};
                    str = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'";
                    c4mv.A0C(abstractC38111ku, String.format(str, objArr));
                    throw C0RU.createAndThrow();
                }
                this._delegateDeserializer = c4mv.A0F(null, abstractC38111kuA04);
            }
            if (!abstractC50874OgB.A0U()) {
                if (abstractC50874OgB.A0S()) {
                    AnonymousClass581[] anonymousClass581ArrA0X = abstractC50874OgB.A0X(c4mv._config);
                    this._propertyBasedCreator = QZZ.A00(c4mv, this._valueInstantiator, anonymousClass581ArrA0X, c4mv._config.A09(EnumC38841m5.A02));
                    return;
                }
                return;
            }
            abstractC38111kuA04 = abstractC50874OgB.A04();
            if (abstractC38111kuA04 == null) {
                abstractC38111ku = this._containerType;
                objArr = new Object[]{abstractC38111ku, AnonymousClass001.A0Y(abstractC50874OgB)};
                str = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'";
                c4mv.A0C(abstractC38111ku, String.format(str, objArr));
                throw C0RU.createAndThrow();
            }
            this._delegateDeserializer = c4mv.A0F(null, abstractC38111kuA04);
        }
    }
}
