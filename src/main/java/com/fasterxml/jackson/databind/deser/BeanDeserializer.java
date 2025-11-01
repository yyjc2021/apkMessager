package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.impl.BeanAsArrayDeserializer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC38111ku;
import p000X.AbstractC50874OgB;
import p000X.AbstractC52758Pst;
import p000X.AbstractC54710RJq;
import p000X.AbstractC76793hO;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.AnonymousClass581;
import p000X.AnonymousClass583;
import p000X.AnonymousClass589;
import p000X.C0RU;
import p000X.C105464xI;
import p000X.C105484xK;
import p000X.C18O;
import p000X.C38551lc;
import p000X.C38991mN;
import p000X.C39001mO;
import p000X.C39121mv;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C53484QJn;
import p000X.C53772Qal;
import p000X.C53921Qiw;
import p000X.C54706RJl;
import p000X.C78113k1;
import p000X.C7MO;
import p000X.C91974Ri;
import p000X.EnumC38731lu;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.PDZ;
import p000X.PJZ;
import p000X.PJd;
import p000X.PKK;
import p000X.QY7;
import p000X.QZZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public class BeanDeserializer extends BeanDeserializerBase implements Serializable {
    public static final long serialVersionUID = 1;
    public transient Exception A00;
    public volatile transient QY7 A01;

    private final Object A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        Object objA0A = this._valueInstantiator.A0A(c4mv);
        if (abstractC78133k5.A1Z(5)) {
            abstractC78133k5.A1O(objA0A);
            String strA1p = abstractC78133k5.A1p();
            do {
                abstractC78133k5.A22();
                AnonymousClass581 anonymousClass581A02 = this._beanProperties.A02(strA1p);
                if (anonymousClass581A02 != null) {
                    try {
                        anonymousClass581A02.A0O(objA0A, abstractC78133k5, c4mv);
                    } catch (Exception e) {
                        A1N(c4mv, objA0A, strA1p, e);
                        throw C0RU.createAndThrow();
                    }
                } else {
                    A1K(abstractC78133k5, c4mv, objA0A, strA1p);
                }
                strA1p = abstractC78133k5.A26();
            } while (strA1p != null);
        }
        return objA0A;
    }

    private final Object A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AnonymousClass581 anonymousClass581) {
        try {
            return anonymousClass581.A0F(abstractC78133k5, c4mv);
        } catch (Exception e) {
            A1N(c4mv, this._beanType._class, anonymousClass581._propName._simpleName, e);
            throw C0RU.createAndThrow();
        }
    }

    private void A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv, C53921Qiw c53921Qiw, Object obj) throws Exception {
        Class cls = this._needViewProcesing ? c4mv._view : null;
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        while (enumC39391nPA2C == EnumC39391nP.A03) {
            String strA1p = abstractC78133k5.A1p();
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            AnonymousClass581 anonymousClass581A02 = this._beanProperties.A02(strA1p);
            if (anonymousClass581A02 != null) {
                if (enumC39391nPA22._isScalar) {
                    c53921Qiw.A01(abstractC78133k5, c4mv, obj, strA1p);
                }
                if (cls == null || anonymousClass581A02.A0V(cls)) {
                    try {
                        anonymousClass581A02.A0O(obj, abstractC78133k5, c4mv);
                    } catch (Exception e) {
                        A1N(c4mv, obj, strA1p, e);
                        throw C0RU.createAndThrow();
                    }
                } else {
                    abstractC78133k5.A2B();
                }
            } else if (AnonymousClass583.A01(strA1p, this._ignorableProps, this._includableProps)) {
                A1I(abstractC78133k5, c4mv, obj, strA1p);
            } else if (!c53921Qiw.A03(abstractC78133k5, c4mv, obj, strA1p)) {
                AbstractC54710RJq abstractC54710RJq = this._anySetter;
                if (abstractC54710RJq != null) {
                    abstractC54710RJq.A06(abstractC78133k5, c4mv, obj, strA1p);
                } else {
                    A1J(abstractC78133k5, c4mv, obj, strA1p);
                }
            }
            enumC39391nPA2C = abstractC78133k5.A22();
        }
        c53921Qiw.A02(obj, abstractC78133k5, c4mv);
    }

    private final void A03(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Class cls, Object obj) throws C4R4 {
        if (abstractC78133k5.A1Z(5)) {
            String strA1p = abstractC78133k5.A1p();
            do {
                abstractC78133k5.A22();
                AnonymousClass581 anonymousClass581A02 = this._beanProperties.A02(strA1p);
                if (anonymousClass581A02 == null) {
                    A1K(abstractC78133k5, c4mv, obj, strA1p);
                } else if (anonymousClass581A02.A0V(cls)) {
                    try {
                        anonymousClass581A02.A0O(obj, abstractC78133k5, c4mv);
                    } catch (Exception e) {
                        A1N(c4mv, obj, strA1p, e);
                        throw C0RU.createAndThrow();
                    }
                } else {
                    if (c4mv.A0r(EnumC38931mE.A0F)) {
                        Class cls2 = this._beanType._class;
                        c4mv.A0n(cls2, String.format("Input mismatch while deserializing %s. Property '%s' is not part of current active view '%s' (disable 'DeserializationFeature.FAIL_ON_UNEXPECTED_VIEW_PROPERTIES' to allow)", C38991mN.A06(cls2), anonymousClass581A02._propName._simpleName, cls.getName()), new Object[0]);
                        throw C0RU.createAndThrow();
                    }
                    abstractC78133k5.A2B();
                }
                strA1p = abstractC78133k5.A26();
            } while (strA1p != null);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public JsonDeserializer A0N(QY7 qy7) {
        if (getClass() != BeanDeserializer.class || this.A01 == qy7) {
            return this;
        }
        this.A01 = qy7;
        try {
            return new BeanDeserializer(this, qy7);
        } finally {
            this.A01 = null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        if (!abstractC78133k5.A1X()) {
            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
            if (enumC39391nPA2C != null) {
                switch (enumC39391nPA2C.ordinal()) {
                    case 2:
                    case 5:
                        if (this._vanillaProcessing) {
                            return A00(abstractC78133k5, c4mv);
                        }
                        break;
                    case 3:
                        return A0s(abstractC78133k5, c4mv);
                    case 6:
                        if (this._objectIdReader != null) {
                            return A1E(abstractC78133k5, c4mv);
                        }
                        JsonDeserializer jsonDeserializer = this._delegateDeserializer;
                        if (jsonDeserializer != null || (jsonDeserializer = this._arrayDelegateDeserializer) != null) {
                            AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
                            if (!abstractC50874OgB.A0T()) {
                                Object objA0G = abstractC50874OgB.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
                                if (this._injectables == null) {
                                    return objA0G;
                                }
                                A1L(c4mv);
                                return objA0G;
                            }
                        }
                        Object objA1o = abstractC78133k5.A1o();
                        if (objA1o == null) {
                            return objA1o;
                        }
                        AbstractC38111ku abstractC38111ku = this._beanType;
                        Class<?> cls = objA1o.getClass();
                        Class<?> cls2 = abstractC38111ku._class;
                        if (cls2 == cls || cls2.isAssignableFrom(cls)) {
                            return objA1o;
                        }
                        AbstractC38111ku abstractC38111ku2 = this._beanType;
                        C78113k1 c78113k1 = c4mv._config._problemHandlers;
                        Class cls3 = abstractC38111ku2._class;
                        if (c78113k1 != null) {
                            throw AnonymousClass001.A0R("handleWeirdNativeValue");
                        }
                        throw new C91974Ri(c4mv.A00, cls3, objA1o, String.format("Cannot deserialize value of type %s from native value (`JsonToken.VALUE_EMBEDDED_OBJECT`) of type %s: incompatible types", C38991mN.A06(cls3), C38991mN.A07(objA1o)));
                    case 7:
                        return A1G(abstractC78133k5, c4mv);
                    case 8:
                        return A1D(abstractC78133k5, c4mv);
                    case 9:
                        return A1C(abstractC78133k5, c4mv);
                    case 10:
                    case 11:
                        return A1B(abstractC78133k5, c4mv);
                    case 12:
                        if (abstractC78133k5.A1Y()) {
                            C39121mv c39121mv = new C39121mv(abstractC78133k5);
                            c39121mv.A0j();
                            C105484xK c105484xKA1K = c39121mv.A1K(abstractC78133k5);
                            c105484xKA1K.A22();
                            Object objA00 = this._vanillaProcessing ? A00(c105484xKA1K, c4mv) : A1P(c105484xKA1K, c4mv);
                            c105484xKA1K.close();
                            return objA00;
                        }
                        break;
                }
            }
            c4mv.A0W(abstractC78133k5, A0f(c4mv));
            throw C0RU.createAndThrow();
        }
        if (this._vanillaProcessing) {
            abstractC78133k5.A22();
            return A00(abstractC78133k5, c4mv);
        }
        abstractC78133k5.A22();
        return A1P(abstractC78133k5, c4mv);
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00d2: INVOKE 
      (r6v0 ?? I:com.fasterxml.jackson.databind.deser.BeanDeserializerBase)
      (r8v0 ?? I:X.4MV)
      (r9v0 ?? I:java.lang.Object)
      (r3 I:java.lang.String)
      (r0 I:java.lang.Throwable)
     VIRTUAL call: com.fasterxml.jackson.databind.deser.BeanDeserializerBase.A1N(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void A[MD:(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void (m)], block:B:58:0x00d2 */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws Exception {
        String strA1N;
        String strA1p;
        Class cls;
        abstractC78133k5.A1O(obj);
        if (this._injectables != null) {
            A1L(c4mv);
        }
        try {
            if (this._unwrappedPropertyHandler == null) {
                C53921Qiw c53921Qiw = this._externalTypeIdHandler;
                if (c53921Qiw != null) {
                    A02(abstractC78133k5, c4mv, new C53921Qiw(c53921Qiw), obj);
                    return obj;
                }
                if (abstractC78133k5.A1X()) {
                    strA1p = abstractC78133k5.A26();
                    if (strA1p == null) {
                        return obj;
                    }
                } else if (abstractC78133k5.A1Z(5)) {
                    strA1p = abstractC78133k5.A1p();
                }
                if (this._needViewProcesing && (cls = c4mv._view) != null) {
                    A03(abstractC78133k5, c4mv, cls, obj);
                    return obj;
                }
                do {
                    abstractC78133k5.A22();
                    AnonymousClass581 anonymousClass581A02 = this._beanProperties.A02(strA1p);
                    if (anonymousClass581A02 != null) {
                        anonymousClass581A02.A0O(obj, abstractC78133k5, c4mv);
                    } else {
                        A1K(abstractC78133k5, c4mv, obj, strA1p);
                    }
                    strA1p = abstractC78133k5.A26();
                } while (strA1p != null);
                return obj;
            }
            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
            if (enumC39391nPA2C == EnumC39391nP.A06) {
                enumC39391nPA2C = abstractC78133k5.A22();
            }
            C39121mv c39121mv = new C39121mv(abstractC78133k5);
            c39121mv.A0m();
            Class cls2 = this._needViewProcesing ? c4mv._view : null;
            while (enumC39391nPA2C == EnumC39391nP.A03) {
                String strA1p2 = abstractC78133k5.A1p();
                AnonymousClass581 anonymousClass581A022 = this._beanProperties.A02(strA1p2);
                abstractC78133k5.A22();
                if (anonymousClass581A022 != null) {
                    if (cls2 == null || anonymousClass581A022.A0V(cls2)) {
                        anonymousClass581A022.A0O(obj, abstractC78133k5, c4mv);
                    } else {
                        abstractC78133k5.A2B();
                    }
                } else if (AnonymousClass583.A01(strA1p2, this._ignorableProps, this._includableProps)) {
                    A1I(abstractC78133k5, c4mv, obj, strA1p2);
                } else if (this._anySetter == null) {
                    c39121mv.A16(strA1p2);
                    c39121mv.A1N(abstractC78133k5);
                } else {
                    C39121mv c39121mv2 = new C39121mv(abstractC78133k5);
                    c39121mv2.A1N(abstractC78133k5);
                    c39121mv.A16(strA1p2);
                    c39121mv.A1P(c39121mv2);
                    AbstractC54710RJq abstractC54710RJq = this._anySetter;
                    C105484xK c105484xKA00 = C39121mv.A00(c39121mv2.A02, c39121mv2);
                    c105484xKA00.A22();
                    abstractC54710RJq.A06(c105484xKA00, c4mv, obj, strA1p2);
                }
                enumC39391nPA2C = abstractC78133k5.A22();
            }
            c39121mv.A0j();
            this._unwrappedPropertyHandler.A00(abstractC78133k5, c4mv, c39121mv, obj);
            return obj;
        } catch (Exception e) {
            A1N(c4mv, obj, strA1N, e);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0s(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        Object objA0F;
        EnumC39391nP enumC39391nP;
        AbstractC38111ku abstractC38111kuA0f;
        Object[] objArr;
        String str;
        JsonDeserializer jsonDeserializer = this._arrayDelegateDeserializer;
        if (jsonDeserializer == null && (jsonDeserializer = this._delegateDeserializer) == null) {
            EnumC38731lu enumC38731luA0i = A0i(c4mv);
            boolean zA0r = c4mv.A0r(EnumC38931mE.A0M);
            if (zA0r || enumC38731luA0i != EnumC38731lu.Fail) {
                EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                EnumC39391nP enumC39391nP2 = EnumC39391nP.A01;
                if (enumC39391nPA22 == enumC39391nP2) {
                    int iOrdinal = enumC38731luA0i.ordinal();
                    if (iOrdinal == 3) {
                        return A0U(c4mv);
                    }
                    if (iOrdinal == 2 || iOrdinal == 1) {
                        return B2d(c4mv);
                    }
                    abstractC38111kuA0f = A0f(c4mv);
                    enumC39391nP = EnumC39391nP.A05;
                    str = null;
                    objArr = new Object[0];
                } else if (zA0r) {
                    enumC39391nP = EnumC39391nP.A05;
                    if (enumC39391nPA22 == enumC39391nP) {
                        abstractC38111kuA0f = A0f(c4mv);
                        objArr = new Object[]{C38991mN.A04(abstractC38111kuA0f), AbstractC76793hO.A00(277)};
                        str = "Cannot deserialize value of type %s from deeply-nested Array: only single wrapper allowed with `%s`";
                    } else {
                        objA0F = A0P(abstractC78133k5, c4mv);
                        if (abstractC78133k5.A22() != enumC39391nP2) {
                            A0z(c4mv);
                        }
                    }
                } else {
                    c4mv.A0W(abstractC78133k5, A0f(c4mv));
                }
                c4mv.A0V(abstractC78133k5, enumC39391nP, abstractC38111kuA0f, str, objArr);
            }
            throw C0RU.createAndThrow();
        }
        objA0F = this._valueInstantiator.A0F(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
        if (this._injectables != null) {
            A1L(c4mv);
        }
        return objA0F;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public BeanDeserializerBase A14() {
        return new BeanAsArrayDeserializer(this, this._beanProperties._propsInOrder);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public BeanDeserializerBase A15() {
        return new BeanDeserializer(this, true);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public BeanDeserializerBase A16(AnonymousClass589 anonymousClass589) {
        return new BeanDeserializer(this, anonymousClass589);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public /* bridge */ /* synthetic */ BeanDeserializerBase A17(C54706RJl c54706RJl) {
        return new BeanDeserializer(this, c54706RJl);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public /* bridge */ /* synthetic */ BeanDeserializerBase A18(Set set, Set set2) {
        return new BeanDeserializer(this, set, set2);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public Object A1A(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Throwable {
        Object objA02;
        C38551lc c38551lcA1A;
        String strA1p;
        AnonymousClass581 anonymousClass581;
        QZZ qzz = this._propertyBasedCreator;
        AbstractC54710RJq abstractC54710RJq = this._anySetter;
        C54706RJl c54706RJl = this._objectIdReader;
        C53772Qal c53772Qal = abstractC54710RJq != null ? new C53772Qal(abstractC78133k5, c4mv, abstractC54710RJq, c54706RJl, qzz.A00) : qzz.A01(abstractC78133k5, c4mv, c54706RJl);
        AbstractC78133k5 abstractC78133k52 = null;
        Class cls = this._needViewProcesing ? c4mv._view : null;
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        ArrayList arrayListA0t = null;
        C39121mv c39121mv = null;
        while (enumC39391nPA2C == EnumC39391nP.A03) {
            try {
                strA1p = abstractC78133k5.A1p();
                abstractC78133k5.A22();
                anonymousClass581 = (AnonymousClass581) qzz.A01.get(strA1p);
            } catch (Exception e) {
                A1O(c4mv, e);
            }
            if (!c53772Qal.A04(strA1p) || anonymousClass581 != null) {
                if (anonymousClass581 == null) {
                    AnonymousClass581 anonymousClass581A02 = this._beanProperties.A02(strA1p);
                    if (anonymousClass581A02 != null && (!this._beanType.A0b() || (anonymousClass581A02 instanceof PJZ))) {
                        try {
                            c53772Qal.A02(anonymousClass581A02, A01(abstractC78133k5, c4mv, anonymousClass581A02));
                        } catch (PDZ e2) {
                            AbstractC38111ku abstractC38111ku = anonymousClass581A02._type;
                            C7MO c7mo = new C7MO();
                            ((AbstractC52758Pst) c7mo).A00 = e2;
                            ((AbstractC52758Pst) c7mo).A01 = abstractC38111ku._class;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c7mo.A00 = c4mv;
                            c7mo.A01 = anonymousClass581A02;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            e2._roid.A00(c7mo);
                            if (arrayListA0t == null) {
                                arrayListA0t = AnonymousClass001.A0t();
                            }
                            arrayListA0t.add(c7mo);
                        }
                    } else if (AnonymousClass583.A01(strA1p, this._ignorableProps, this._includableProps)) {
                        A1I(abstractC78133k5, c4mv, this._beanType._class, strA1p);
                    } else {
                        AbstractC54710RJq abstractC54710RJq2 = this._anySetter;
                        if (abstractC54710RJq2 != null) {
                            try {
                                PJd pJd = new PJd(c53772Qal.A02, abstractC54710RJq2.A05(abstractC78133k5, c4mv));
                                pJd.A00 = abstractC54710RJq2;
                                pJd.A01 = strA1p;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c53772Qal.A02 = pJd;
                            } catch (Exception e3) {
                                A1N(c4mv, this._beanType._class, strA1p, e3);
                            }
                        } else if (this._ignoreAllUnknown) {
                            abstractC78133k5.A2B();
                        } else {
                            if (c39121mv == null) {
                                c39121mv = new C39121mv(abstractC78133k5);
                            }
                            c39121mv.A16(strA1p);
                            c39121mv.A1N(abstractC78133k5);
                        }
                    }
                } else if (cls != null && !anonymousClass581.A0V(cls)) {
                    abstractC78133k5.A2B();
                } else if (c53772Qal.A03(anonymousClass581, A01(abstractC78133k5, c4mv, anonymousClass581))) {
                    abstractC78133k5.A22();
                    objA02 = qzz.A02(c4mv, c53772Qal);
                    if (objA02 == null) {
                        Class cls2 = this._beanType._class;
                        Exception excA0R = this.A00;
                        if (excA0R == null) {
                            excA0R = AnonymousClass001.A0R("JSON Creator returned null");
                            this.A00 = excA0R;
                        }
                        c4mv.A0o(cls2, excA0R);
                        throw C0RU.createAndThrow();
                    }
                    abstractC78133k5.A1O(objA02);
                    if (objA02.getClass() != this._beanType._class) {
                        c38551lcA1A = abstractC78133k5.A1A();
                        abstractC78133k52 = abstractC78133k5;
                        return A19(abstractC78133k52, c38551lcA1A, c4mv, c39121mv, objA02);
                    }
                    if (c39121mv != null) {
                        A1M(c4mv, c39121mv, objA02);
                    }
                    A0R(abstractC78133k5, c4mv, objA02);
                    return objA02;
                }
            }
            enumC39391nPA2C = abstractC78133k5.A22();
        }
        objA02 = qzz.A02(c4mv, c53772Qal);
        if (this._injectables != null) {
            A1L(c4mv);
        }
        if (arrayListA0t != null) {
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                ((C7MO) it.next()).A02 = objA02;
            }
        }
        if (c39121mv != null) {
            if (objA02.getClass() != this._beanType._class) {
                c38551lcA1A = abstractC78133k5.A1A();
                return A19(abstractC78133k52, c38551lcA1A, c4mv, c39121mv, objA02);
            }
            A1M(c4mv, c39121mv, objA02);
            return objA02;
        }
        return objA02;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0245: INVOKE 
      (r13v0 ?? I:com.fasterxml.jackson.databind.deser.BeanDeserializerBase)
      (r12v0 ?? I:X.4MV)
      (r0v19 ?? I:java.lang.Object)
      (r2 I:java.lang.String)
      (r1 I:java.lang.Throwable)
     VIRTUAL call: com.fasterxml.jackson.databind.deser.BeanDeserializerBase.A1N(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void A[MD:(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void (m)], block:B:119:0x0241 */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02fa A[Catch: Exception -> 0x0365, TryCatch #3 {Exception -> 0x0365, blocks: (B:34:0x00b3, B:44:0x00f2, B:120:0x024a, B:122:0x0253, B:124:0x025b, B:126:0x0261, B:128:0x0270, B:130:0x0278, B:137:0x028b, B:133:0x0283, B:161:0x0335, B:162:0x0345, B:163:0x034c, B:160:0x0331, B:138:0x0291, B:140:0x0297, B:149:0x02f0, B:151:0x02fa, B:153:0x0303, B:155:0x0309, B:158:0x0315, B:159:0x032e, B:143:0x02a7, B:148:0x02de, B:144:0x02b8, B:146:0x02c0, B:147:0x02d3, B:164:0x034d, B:166:0x0353, B:168:0x035d, B:169:0x0362), top: B:220:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0331 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A1P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Exception {
        Class cls;
        String strA1N;
        Object objA0A;
        C53921Qiw c53921Qiw;
        AbstractC38111ku abstractC38111ku;
        String str;
        Object[] objArr;
        String str2;
        C39121mv c39121mv;
        Object objA0F;
        AnonymousClass581 anonymousClass581;
        Object objA02;
        C54706RJl c54706RJl = this._objectIdReader;
        if (!this._nonStandardCreation) {
            Object objA0A2 = this._valueInstantiator.A0A(c4mv);
            abstractC78133k5.A1O(objA0A2);
            if (abstractC78133k5.A1P()) {
                Object objA1D = abstractC78133k5.A1D();
                if (objA1D != null) {
                    A1H(abstractC78133k5, c4mv, objA0A2, objA1D);
                }
            } else {
                C54706RJl c54706RJl2 = this._objectIdReader;
                if (c54706RJl2 != null && abstractC78133k5.A1Z(2) && c4mv.A0r(EnumC38931mE.A0H)) {
                    c4mv.A0g(c54706RJl2, objA0A2);
                }
            }
            if (this._injectables != null) {
                A1L(c4mv);
            }
            if (this._needViewProcesing && (cls = c4mv._view) != null) {
                A03(abstractC78133k5, c4mv, cls, objA0A2);
                return objA0A2;
            }
            if (!abstractC78133k5.A1Z(5)) {
                return objA0A2;
            }
            String strA1p = abstractC78133k5.A1p();
            do {
                abstractC78133k5.A22();
                AnonymousClass581 anonymousClass581A02 = this._beanProperties.A02(strA1p);
                if (anonymousClass581A02 != null) {
                    try {
                        anonymousClass581A02.A0O(objA0A2, abstractC78133k5, c4mv);
                    } catch (Exception e) {
                        A1N(c4mv, objA0A2, strA1p, e);
                    }
                } else {
                    A1K(abstractC78133k5, c4mv, objA0A2, strA1p);
                }
                strA1p = abstractC78133k5.A26();
            } while (strA1p != null);
            return objA0A2;
        }
        try {
            try {
                if (this._unwrappedPropertyHandler != null) {
                    JsonDeserializer jsonDeserializer = this._delegateDeserializer;
                    if (jsonDeserializer != null) {
                        return this._valueInstantiator.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
                    }
                    QZZ qzz = this._propertyBasedCreator;
                    if (qzz == null) {
                        C39121mv c39121mv2 = new C39121mv(abstractC78133k5);
                        c39121mv2.A0m();
                        Object objA0A3 = this._valueInstantiator.A0A(c4mv);
                        abstractC78133k5.A1O(objA0A3);
                        if (this._injectables != null) {
                            A1L(c4mv);
                        }
                        Class cls2 = this._needViewProcesing ? c4mv._view : null;
                        String strA1p2 = abstractC78133k5.A1Z(5) ? abstractC78133k5.A1p() : null;
                        while (strA1p2 != null) {
                            abstractC78133k5.A22();
                            AnonymousClass581 anonymousClass581A022 = this._beanProperties.A02(strA1p2);
                            if (anonymousClass581A022 != null) {
                                if (cls2 == null || anonymousClass581A022.A0V(cls2)) {
                                    try {
                                        anonymousClass581A022.A0O(objA0A3, abstractC78133k5, c4mv);
                                    } catch (Exception e2) {
                                        A1N(c4mv, objA0A3, strA1p2, e2);
                                    }
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (AnonymousClass583.A01(strA1p2, this._ignorableProps, this._includableProps)) {
                                A1I(abstractC78133k5, c4mv, objA0A3, strA1p2);
                            } else if (this._anySetter == null) {
                                c39121mv2.A16(strA1p2);
                                c39121mv2.A1N(abstractC78133k5);
                            } else {
                                C39121mv c39121mv3 = new C39121mv(abstractC78133k5);
                                c39121mv3.A1N(abstractC78133k5);
                                c39121mv2.A16(strA1p2);
                                c39121mv2.A1P(c39121mv3);
                                AbstractC54710RJq abstractC54710RJq = this._anySetter;
                                C105484xK c105484xKA00 = C39121mv.A00(c39121mv3.A02, c39121mv3);
                                c105484xKA00.A22();
                                abstractC54710RJq.A06(c105484xKA00, c4mv, objA0A3, strA1p2);
                            }
                            strA1p2 = abstractC78133k5.A26();
                        }
                        c39121mv2.A0j();
                        this._unwrappedPropertyHandler.A00(abstractC78133k5, c4mv, c39121mv2, objA0A3);
                        return objA0A3;
                    }
                    C53772Qal c53772QalA01 = qzz.A01(abstractC78133k5, c4mv, c54706RJl);
                    C39121mv c39121mv4 = new C39121mv(abstractC78133k5);
                    c39121mv4.A0m();
                    EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
                    while (true) {
                        EnumC39391nP enumC39391nP = EnumC39391nP.A03;
                        if (enumC39391nPA2C != enumC39391nP) {
                            objA02 = qzz.A02(c4mv, c53772QalA01);
                            break;
                        }
                        String strA1p3 = abstractC78133k5.A1p();
                        abstractC78133k5.A22();
                        AnonymousClass581 anonymousClass5812 = (AnonymousClass581) qzz.A01.get(strA1p3);
                        if (!c53772QalA01.A04(strA1p3) || anonymousClass5812 != null) {
                            if (anonymousClass5812 == null) {
                                AnonymousClass581 anonymousClass581A023 = this._beanProperties.A02(strA1p3);
                                if (anonymousClass581A023 != null) {
                                    c53772QalA01.A02(anonymousClass581A023, A01(abstractC78133k5, c4mv, anonymousClass581A023));
                                } else if (AnonymousClass583.A01(strA1p3, this._ignorableProps, this._includableProps)) {
                                    A1I(abstractC78133k5, c4mv, this._beanType._class, strA1p3);
                                } else if (this._anySetter == null) {
                                    c39121mv4.A16(strA1p3);
                                    c39121mv4.A1N(abstractC78133k5);
                                } else {
                                    C39121mv c39121mv5 = new C39121mv(abstractC78133k5);
                                    c39121mv5.A1N(abstractC78133k5);
                                    c39121mv4.A16(strA1p3);
                                    c39121mv4.A1P(c39121mv5);
                                    AbstractC54710RJq abstractC54710RJq2 = this._anySetter;
                                    C105484xK c105484xKA002 = C39121mv.A00(c39121mv5.A02, c39121mv5);
                                    c105484xKA002.A22();
                                    c53772QalA01.A01(abstractC54710RJq2, abstractC54710RJq2.A05(c105484xKA002, c4mv), strA1p3);
                                }
                            } else if (c53772QalA01.A03(anonymousClass5812, A01(abstractC78133k5, c4mv, anonymousClass5812))) {
                                EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                                objA02 = qzz.A02(c4mv, c53772QalA01);
                                abstractC78133k5.A1O(objA02);
                                while (enumC39391nPA22 == enumC39391nP) {
                                    c39121mv4.A1N(abstractC78133k5);
                                    enumC39391nPA22 = abstractC78133k5.A22();
                                }
                                EnumC39391nP enumC39391nP2 = EnumC39391nP.A02;
                                if (enumC39391nPA22 != enumC39391nP2) {
                                    c4mv.A0a(enumC39391nP2, this, "Attempted to unwrap '%s' value", this._beanType._class.getName());
                                } else {
                                    c39121mv4.A0j();
                                    if (objA02.getClass() != this._beanType._class) {
                                        c4mv.A0b(anonymousClass5812, "Cannot create polymorphic instances with unwrapped values", new Object[0]);
                                    }
                                }
                            }
                        }
                        enumC39391nPA2C = abstractC78133k5.A22();
                    }
                    this._unwrappedPropertyHandler.A00(abstractC78133k5, c4mv, c39121mv4, objA02);
                    return objA02;
                }
                C53921Qiw c53921Qiw2 = this._externalTypeIdHandler;
                if (c53921Qiw2 == null) {
                    return A1F(abstractC78133k5, c4mv);
                }
                QZZ qzz2 = this._propertyBasedCreator;
                if (qzz2 != null) {
                    c53921Qiw = new C53921Qiw(c53921Qiw2);
                    C53772Qal c53772QalA012 = qzz2.A01(abstractC78133k5, c4mv, c54706RJl);
                    Class cls3 = this._needViewProcesing ? c4mv._view : null;
                    EnumC39391nP enumC39391nPA2C2 = abstractC78133k5.A2C();
                    while (enumC39391nPA2C2 == EnumC39391nP.A03) {
                        String strA1p4 = abstractC78133k5.A1p();
                        EnumC39391nP enumC39391nPA222 = abstractC78133k5.A22();
                        AnonymousClass581 anonymousClass5813 = (AnonymousClass581) qzz2.A01.get(strA1p4);
                        if (!c53772QalA012.A04(strA1p4) || anonymousClass5813 != null) {
                            if (anonymousClass5813 == null) {
                                AnonymousClass581 anonymousClass581A024 = this._beanProperties.A02(strA1p4);
                                if (anonymousClass581A024 != null) {
                                    if (enumC39391nPA222._isScalar) {
                                        c53921Qiw.A01(abstractC78133k5, c4mv, null, strA1p4);
                                    }
                                    if (cls3 == null || anonymousClass581A024.A0V(cls3)) {
                                        c53772QalA012.A02(anonymousClass581A024, anonymousClass581A024.A0F(abstractC78133k5, c4mv));
                                    } else {
                                        abstractC78133k5.A2B();
                                    }
                                } else if (!c53921Qiw.A03(abstractC78133k5, c4mv, null, strA1p4)) {
                                    if (AnonymousClass583.A01(strA1p4, this._ignorableProps, this._includableProps)) {
                                        A1I(abstractC78133k5, c4mv, this._beanType._class, strA1p4);
                                    } else {
                                        AbstractC54710RJq abstractC54710RJq3 = this._anySetter;
                                        if (abstractC54710RJq3 != null) {
                                            c53772QalA012.A01(abstractC54710RJq3, abstractC54710RJq3.A05(abstractC78133k5, c4mv), strA1p4);
                                        } else {
                                            A1J(abstractC78133k5, c4mv, this._valueClass, strA1p4);
                                        }
                                    }
                                }
                            } else if (!c53921Qiw.A03(abstractC78133k5, c4mv, null, strA1p4) && c53772QalA012.A03(anonymousClass5813, A01(abstractC78133k5, c4mv, anonymousClass5813))) {
                                abstractC78133k5.A22();
                                objA0A = qzz2.A02(c4mv, c53772QalA012);
                                Class<?> cls4 = objA0A.getClass();
                                AbstractC38111ku abstractC38111ku2 = this._beanType;
                                if (cls4 != abstractC38111ku2._class) {
                                    c4mv.A0C(abstractC38111ku2, String.format("Cannot create polymorphic instances with external type ids (%s -> %s)", abstractC38111ku2, cls4));
                                }
                            }
                        }
                        enumC39391nPA2C2 = abstractC78133k5.A22();
                    }
                    C53484QJn[] c53484QJnArr = c53921Qiw.A01;
                    int length = c53484QJnArr.length;
                    Object[] objArr2 = new Object[length];
                    for (int i = 0; i < length; i++) {
                        String str3 = c53921Qiw.A03[i];
                        C53484QJn c53484QJn = c53484QJnArr[i];
                        String strBSs = str3;
                        if (str3 == null) {
                            C39121mv c39121mv6 = c53921Qiw.A02[i];
                            if (c39121mv6 == null) {
                                continue;
                            } else if (C105464xI.A04[((int) c39121mv6.A05.A00) & 15] == EnumC39391nP.A09) {
                                continue;
                            } else {
                                if (((PKK) c53484QJn.A02)._defaultImpl == null) {
                                    abstractC38111ku = c53921Qiw.A00;
                                    str = c53484QJn.A01._propName._simpleName;
                                    objArr = new Object[]{c53484QJn.A03};
                                    str2 = "Missing external type id property '%s'";
                                    c4mv.A0c(abstractC38111ku, str, str2, objArr);
                                    throw C0RU.createAndThrow();
                                }
                                PKK pkk = (PKK) c53484QJn.A02;
                                AbstractC38111ku abstractC38111ku3 = pkk._defaultImpl;
                                C39001mO[] c39001mOArr = C38991mN.A01;
                                Class cls5 = abstractC38111ku3 == null ? null : abstractC38111ku3._class;
                                strBSs = cls5 == null ? null : pkk._idResolver.BSs(cls5, null);
                            }
                        }
                        C39121mv[] c39121mvArr = c53921Qiw.A02;
                        if (c39121mvArr[i] != null) {
                            C105484xK c105484xKA1K = c39121mvArr[i].A1K(abstractC78133k5);
                            if (c105484xKA1K.A22() == EnumC39391nP.A09) {
                                objA0F = null;
                                objArr2[i] = objA0F;
                                anonymousClass581 = c53484QJn.A01;
                                if (anonymousClass581.A05() < 0) {
                                    c53772QalA012.A03(anonymousClass581, objArr2[i]);
                                    AnonymousClass581 anonymousClass5814 = c53484QJn.A00;
                                    if (anonymousClass5814 != null && anonymousClass5814.A05() >= 0) {
                                        Object objA0P = strBSs;
                                        if (!C18O.A1W(anonymousClass5814._type._class, String.class)) {
                                            C39121mv c39121mv7 = new C39121mv(abstractC78133k5);
                                            c39121mv7.A1A(strBSs);
                                            JsonDeserializer jsonDeserializerA06 = anonymousClass5814.A06();
                                            C105484xK c105484xKA003 = C39121mv.A00(c39121mv7.A02, c39121mv7);
                                            c105484xKA003.A22();
                                            objA0P = jsonDeserializerA06.A0P(c105484xKA003, c4mv);
                                        }
                                        c53772QalA012.A03(anonymousClass5814, objA0P);
                                    }
                                }
                            } else {
                                C39121mv c39121mv8 = new C39121mv(abstractC78133k5);
                                c39121mv8.A0l();
                                c39121mv8.A1A(strBSs);
                                c39121mv8.A1N(c105484xKA1K);
                                c39121mv = c39121mv8;
                            }
                        } else {
                            if (c4mv.A0r(EnumC38931mE.A09)) {
                                AnonymousClass581 anonymousClass5815 = c53484QJn.A01;
                                abstractC38111ku = c53921Qiw.A00;
                                str = anonymousClass5815._propName._simpleName;
                                objArr = new Object[]{str, c53484QJnArr[i].A03};
                                str2 = "Missing property '%s' for external type id '%s'";
                                c4mv.A0c(abstractC38111ku, str, str2, objArr);
                                throw C0RU.createAndThrow();
                            }
                            C39121mv c39121mv9 = new C39121mv(abstractC78133k5);
                            c39121mv9.A0l();
                            c39121mv9.A1A(strBSs);
                            c39121mv = c39121mv9;
                        }
                        c39121mv.A0i();
                        C105484xK c105484xKA1K2 = c39121mv.A1K(abstractC78133k5);
                        c105484xKA1K2.A22();
                        objA0F = c53484QJnArr[i].A01.A0F(c105484xKA1K2, c4mv);
                        objArr2[i] = objA0F;
                        anonymousClass581 = c53484QJn.A01;
                        if (anonymousClass581.A05() < 0) {
                        }
                    }
                    Object objA022 = qzz2.A02(c4mv, c53772QalA012);
                    for (int i2 = 0; i2 < length; i2++) {
                        AnonymousClass581 anonymousClass5816 = c53484QJnArr[i2].A01;
                        if (anonymousClass5816.A05() < 0) {
                            anonymousClass5816.A0P(objA022, objArr2[i2]);
                        }
                    }
                    return objA022;
                }
                JsonDeserializer jsonDeserializer2 = this._delegateDeserializer;
                AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
                if (jsonDeserializer2 != null) {
                    return abstractC50874OgB.A0G(c4mv, jsonDeserializer2.A0P(abstractC78133k5, c4mv));
                }
                objA0A = abstractC50874OgB.A0A(c4mv);
                c53921Qiw = new C53921Qiw(this._externalTypeIdHandler);
                A02(abstractC78133k5, c4mv, c53921Qiw, objA0A);
                return objA0A;
            } catch (Exception e3) {
                A1O(c4mv, e3);
            }
        } catch (Exception e4) {
            A1N(c4mv, this._beanType._class, strA1N, e4);
        }
        throw C0RU.createAndThrow();
    }
}
