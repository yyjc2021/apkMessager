package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.JsonDeserializer;
import p000X.AbstractC38111ku;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50866Og1;
import p000X.AbstractC54710RJq;
import p000X.AbstractC78133k5;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass581;
import p000X.AnonymousClass583;
import p000X.C0RU;
import p000X.C1084557k;
import p000X.C18N;
import p000X.C38991mN;
import p000X.C39121mv;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C53772Qal;
import p000X.C53921Qiw;
import p000X.EnumC38731lu;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.QY7;
import p000X.QZZ;

/* loaded from: classes10.dex */
public class BuilderBasedDeserializer extends BeanDeserializerBase {
    public static final long serialVersionUID = 1;
    public C1084557k _buildMethod;
    public AbstractC38111ku _targetType;

    public static Object A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv, BuilderBasedDeserializer builderBasedDeserializer, C39121mv c39121mv, Object obj) throws Exception {
        Class cls = builderBasedDeserializer._needViewProcesing ? c4mv._view : null;
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        while (enumC39391nPA2C == EnumC39391nP.A03) {
            String strA1p = abstractC78133k5.A1p();
            AnonymousClass581 anonymousClass581A02 = builderBasedDeserializer._beanProperties.A02(strA1p);
            abstractC78133k5.A22();
            if (anonymousClass581A02 != null) {
                if (cls == null || anonymousClass581A02.A0V(cls)) {
                    try {
                        obj = anonymousClass581A02.A0G(abstractC78133k5, c4mv, obj);
                    } catch (Exception e) {
                        builderBasedDeserializer.A1N(c4mv, obj, strA1p, e);
                        throw C0RU.createAndThrow();
                    }
                } else {
                    abstractC78133k5.A2B();
                }
            } else if (AnonymousClass583.A01(strA1p, builderBasedDeserializer._ignorableProps, builderBasedDeserializer._includableProps)) {
                builderBasedDeserializer.A1I(abstractC78133k5, c4mv, obj, strA1p);
            } else {
                c39121mv.A16(strA1p);
                c39121mv.A1N(abstractC78133k5);
                AbstractC54710RJq abstractC54710RJq = builderBasedDeserializer._anySetter;
                if (abstractC54710RJq != null) {
                    abstractC54710RJq.A06(abstractC78133k5, c4mv, obj, strA1p);
                }
            }
            enumC39391nPA2C = abstractC78133k5.A22();
        }
        c39121mv.A0j();
        builderBasedDeserializer._unwrappedPropertyHandler.A00(abstractC78133k5, c4mv, c39121mv, obj);
        return obj;
    }

    public static final Object A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv, BuilderBasedDeserializer builderBasedDeserializer, Class cls, Object obj) throws C4R4 {
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        while (enumC39391nPA2C == EnumC39391nP.A03) {
            String strA1p = abstractC78133k5.A1p();
            abstractC78133k5.A22();
            AnonymousClass581 anonymousClass581A02 = builderBasedDeserializer._beanProperties.A02(strA1p);
            if (anonymousClass581A02 == null) {
                builderBasedDeserializer.A1K(abstractC78133k5, c4mv, obj, strA1p);
            } else if (anonymousClass581A02.A0V(cls)) {
                try {
                    obj = anonymousClass581A02.A0G(abstractC78133k5, c4mv, obj);
                } catch (Exception e) {
                    builderBasedDeserializer.A1N(c4mv, obj, strA1p, e);
                    throw C0RU.createAndThrow();
                }
            } else {
                if (c4mv.A0r(EnumC38931mE.A0F)) {
                    Class cls2 = builderBasedDeserializer._beanType._class;
                    c4mv.A0n(cls2, String.format(AbstractC93724aA.A00(731), C38991mN.A06(cls2), anonymousClass581A02._propName._simpleName, cls.getName()), new Object[0]);
                    throw C0RU.createAndThrow();
                }
                abstractC78133k5.A2B();
            }
            enumC39391nPA2C = abstractC78133k5.A22();
        }
        return obj;
    }

    public static Object A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv, BuilderBasedDeserializer builderBasedDeserializer, Object obj) throws Exception {
        Class cls = builderBasedDeserializer._needViewProcesing ? c4mv._view : null;
        C53921Qiw c53921Qiw = new C53921Qiw(builderBasedDeserializer._externalTypeIdHandler);
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        while (enumC39391nPA2C == EnumC39391nP.A03) {
            String strA1p = abstractC78133k5.A1p();
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            AnonymousClass581 anonymousClass581A02 = builderBasedDeserializer._beanProperties.A02(strA1p);
            if (anonymousClass581A02 != null) {
                if (enumC39391nPA22._isScalar) {
                    c53921Qiw.A01(abstractC78133k5, c4mv, obj, strA1p);
                }
                if (cls == null || anonymousClass581A02.A0V(cls)) {
                    try {
                        obj = anonymousClass581A02.A0G(abstractC78133k5, c4mv, obj);
                    } catch (Exception e) {
                        builderBasedDeserializer.A1N(c4mv, obj, strA1p, e);
                        throw C0RU.createAndThrow();
                    }
                } else {
                    abstractC78133k5.A2B();
                }
            } else if (AnonymousClass583.A01(strA1p, builderBasedDeserializer._ignorableProps, builderBasedDeserializer._includableProps)) {
                builderBasedDeserializer.A1I(abstractC78133k5, c4mv, obj, strA1p);
            } else if (!c53921Qiw.A03(abstractC78133k5, c4mv, obj, strA1p)) {
                AbstractC54710RJq abstractC54710RJq = builderBasedDeserializer._anySetter;
                if (abstractC54710RJq != null) {
                    abstractC54710RJq.A06(abstractC78133k5, c4mv, obj, strA1p);
                } else {
                    builderBasedDeserializer.A1J(abstractC78133k5, c4mv, obj, strA1p);
                }
            }
            enumC39391nPA2C = abstractC78133k5.A22();
        }
        c53921Qiw.A02(obj, abstractC78133k5, c4mv);
        return obj;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public JsonDeserializer A0N(QY7 qy7) {
        BuilderBasedDeserializer builderBasedDeserializer = new BuilderBasedDeserializer(this, qy7);
        AbstractC50866Og1.A1K(this, builderBasedDeserializer);
        return builderBasedDeserializer;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x01ea: INVOKE 
      (r12v0 ?? I:com.fasterxml.jackson.databind.deser.BeanDeserializerBase)
      (r14v0 ?? I:X.4MV)
      (r2v0 ?? I:java.lang.Object)
      (r1 I:java.lang.String)
      (r0 I:java.lang.Throwable)
     VIRTUAL call: com.fasterxml.jackson.databind.deser.BeanDeserializerBase.A1N(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void A[MD:(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void (m)], block:B:259:0x01ea */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x01ea: INVOKE 
      (r12v0 ?? I:com.fasterxml.jackson.databind.deser.BeanDeserializerBase)
      (r14v0 ?? I:X.4MV)
      (r2 I:java.lang.Object)
      (r1 I:java.lang.String)
      (r0 I:java.lang.Throwable)
     VIRTUAL call: com.fasterxml.jackson.databind.deser.BeanDeserializerBase.A1N(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void A[MD:(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void (m)], block:B:259:0x01ea */
    /* JADX WARN: Removed duplicated region for block: B:171:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0206 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0207 A[Catch: Exception -> 0x020f, TRY_ENTER, TryCatch #0 {Exception -> 0x020f, blocks: (B:267:0x0207, B:208:0x0109), top: B:275:0x0109 }] */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Exception {
        Object objA1N;
        String strA1N;
        Object objA1B;
        Class cls;
        try {
        } catch (Exception e) {
            A1N(c4mv, objA1N, strA1N, e);
        }
        if (abstractC78133k5.A1X()) {
            abstractC78133k5.A22();
            if (this._vanillaProcessing) {
                objA1B = this._valueInstantiator.A0A(c4mv);
                while (abstractC78133k5.A2C() == EnumC39391nP.A03) {
                    String strA1p = abstractC78133k5.A1p();
                    abstractC78133k5.A22();
                    AnonymousClass581 anonymousClass581A02 = this._beanProperties.A02(strA1p);
                    if (anonymousClass581A02 != null) {
                        objA1B = anonymousClass581A02.A0G(abstractC78133k5, c4mv, objA1B);
                    } else {
                        A1K(abstractC78133k5, c4mv, objA1B, strA1p);
                    }
                    abstractC78133k5.A22();
                }
            } else if (!this._nonStandardCreation) {
                objA1B = this._valueInstantiator.A0A(c4mv);
                if (this._injectables != null) {
                    A1L(c4mv);
                }
                if (!this._needViewProcesing || (cls = c4mv._view) == null) {
                    while (abstractC78133k5.A2C() == EnumC39391nP.A03) {
                        String strA1p2 = abstractC78133k5.A1p();
                        abstractC78133k5.A22();
                        AnonymousClass581 anonymousClass581A022 = this._beanProperties.A02(strA1p2);
                        if (anonymousClass581A022 != null) {
                            objA1B = anonymousClass581A022.A0G(abstractC78133k5, c4mv, objA1B);
                        } else {
                            A1K(abstractC78133k5, c4mv, objA1B, strA1p2);
                        }
                        abstractC78133k5.A22();
                    }
                } else {
                    objA1B = A01(abstractC78133k5, c4mv, this, cls, objA1B);
                }
            } else if (this._unwrappedPropertyHandler != null) {
                JsonDeserializer jsonDeserializer = this._delegateDeserializer;
                if (jsonDeserializer != null) {
                    objA1B = this._valueInstantiator.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
                } else {
                    QZZ qzz = this._propertyBasedCreator;
                    if (qzz != null) {
                        C53772Qal c53772QalA01 = qzz.A01(abstractC78133k5, c4mv, this._objectIdReader);
                        C39121mv c39121mv = new C39121mv(abstractC78133k5);
                        c39121mv.A0m();
                        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
                        while (true) {
                            if (enumC39391nPA2C == EnumC39391nP.A03) {
                                String strA1p3 = abstractC78133k5.A1p();
                                abstractC78133k5.A22();
                                AnonymousClass581 anonymousClass581 = (AnonymousClass581) qzz.A01.get(strA1p3);
                                if (!c53772QalA01.A04(strA1p3) || anonymousClass581 != null) {
                                    if (anonymousClass581 == null) {
                                        AnonymousClass581 anonymousClass581A023 = this._beanProperties.A02(strA1p3);
                                        if (anonymousClass581A023 != null) {
                                            c53772QalA01.A02(anonymousClass581A023, anonymousClass581A023.A0F(abstractC78133k5, c4mv));
                                        } else if (AnonymousClass583.A01(strA1p3, this._ignorableProps, this._includableProps)) {
                                            A1I(abstractC78133k5, c4mv, this._beanType._class, strA1p3);
                                        } else {
                                            c39121mv.A16(strA1p3);
                                            c39121mv.A1N(abstractC78133k5);
                                            AbstractC54710RJq abstractC54710RJq = this._anySetter;
                                            if (abstractC54710RJq != null) {
                                                c53772QalA01.A01(abstractC54710RJq, abstractC54710RJq.A05(abstractC78133k5, c4mv), strA1p3);
                                            }
                                        }
                                    } else if (c53772QalA01.A03(anonymousClass581, anonymousClass581.A0F(abstractC78133k5, c4mv))) {
                                        abstractC78133k5.A22();
                                        try {
                                            Object objA02 = qzz.A02(c4mv, c53772QalA01);
                                            objA1B = objA02.getClass() != this._beanType._class ? A19(abstractC78133k5, abstractC78133k5.A1A(), c4mv, c39121mv, objA02) : A00(abstractC78133k5, c4mv, this, c39121mv, objA02);
                                        } catch (Exception e2) {
                                            A1N(c4mv, this._beanType._class, strA1p3, e2);
                                        }
                                    }
                                }
                                enumC39391nPA2C = abstractC78133k5.A22();
                            } else {
                                c39121mv.A0j();
                                try {
                                    objA1B = qzz.A02(c4mv, c53772QalA01);
                                    this._unwrappedPropertyHandler.A00(abstractC78133k5, c4mv, c39121mv, objA1B);
                                } catch (Exception e3) {
                                    A1O(c4mv, e3);
                                }
                            }
                        }
                    } else {
                        C39121mv c39121mv2 = new C39121mv(abstractC78133k5);
                        c39121mv2.A0m();
                        objA1B = this._valueInstantiator.A0A(c4mv);
                        if (this._injectables != null) {
                            A1L(c4mv);
                        }
                        Class cls2 = this._needViewProcesing ? c4mv._view : null;
                        while (abstractC78133k5.A2C() == EnumC39391nP.A03) {
                            String strA1p4 = abstractC78133k5.A1p();
                            abstractC78133k5.A22();
                            AnonymousClass581 anonymousClass581A024 = this._beanProperties.A02(strA1p4);
                            if (anonymousClass581A024 != null) {
                                if (cls2 == null || anonymousClass581A024.A0V(cls2)) {
                                    try {
                                        objA1B = anonymousClass581A024.A0G(abstractC78133k5, c4mv, objA1B);
                                    } catch (Exception e4) {
                                        A1N(c4mv, objA1B, strA1p4, e4);
                                    }
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (AnonymousClass583.A01(strA1p4, this._ignorableProps, this._includableProps)) {
                                A1I(abstractC78133k5, c4mv, objA1B, strA1p4);
                            } else {
                                c39121mv2.A16(strA1p4);
                                c39121mv2.A1N(abstractC78133k5);
                                AbstractC54710RJq abstractC54710RJq2 = this._anySetter;
                                if (abstractC54710RJq2 != null) {
                                    abstractC54710RJq2.A06(abstractC78133k5, c4mv, objA1B, strA1p4);
                                }
                            }
                            abstractC78133k5.A22();
                        }
                        c39121mv2.A0j();
                        this._unwrappedPropertyHandler.A00(abstractC78133k5, c4mv, c39121mv2, objA1B);
                    }
                }
            } else if (this._externalTypeIdHandler == null) {
                objA1B = A1F(abstractC78133k5, c4mv);
            } else {
                if (this._propertyBasedCreator != null) {
                    AbstractC38111ku abstractC38111ku = this._targetType;
                    AbstractC50863Ofy.A1M(c4mv, abstractC38111ku, "Deserialization (of %s) with Builder, External type id, @JsonCreator not yet implemented", new Object[]{abstractC38111ku});
                    throw C0RU.createAndThrow();
                }
                objA1B = A02(abstractC78133k5, c4mv, this, this._valueInstantiator.A0A(c4mv));
            }
            C1084557k c1084557k = this._buildMethod;
            return c1084557k == null ? objA1B : c1084557k.A00.invoke(objA1B, null);
        }
        switch (abstractC78133k5.A14()) {
            case 2:
            case 5:
                break;
            case 3:
                return A0s(abstractC78133k5, c4mv);
            case 4:
            case 11:
            default:
                c4mv.A0W(abstractC78133k5, A0f(c4mv));
                throw C0RU.createAndThrow();
            case 6:
                objA1B = A1G(abstractC78133k5, c4mv);
                C1084557k c1084557k2 = this._buildMethod;
                if (c1084557k2 == null) {
                }
                break;
            case 7:
                objA1B = A1D(abstractC78133k5, c4mv);
                C1084557k c1084557k22 = this._buildMethod;
                if (c1084557k22 == null) {
                }
                break;
            case 8:
                objA1B = A1C(abstractC78133k5, c4mv);
                C1084557k c1084557k222 = this._buildMethod;
                if (c1084557k222 == null) {
                }
                break;
            case 9:
            case 10:
                objA1B = A1B(abstractC78133k5, c4mv);
                C1084557k c1084557k2222 = this._buildMethod;
                if (c1084557k2222 == null) {
                }
                break;
            case 12:
                return abstractC78133k5.A1o();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        String str;
        AbstractC38111ku abstractC38111ku = this._targetType;
        Class cls = this._beanType._class;
        Class<?> cls2 = obj.getClass();
        boolean zIsAssignableFrom = cls.isAssignableFrom(cls2);
        Object[] objArr = new Object[2];
        objArr[0] = abstractC38111ku;
        if (zIsAssignableFrom) {
            objArr[1] = cls.getName();
            str = "Deserialization of %s by passing existing Builder (%s) instance not supported";
        } else {
            objArr[1] = cls2.getName();
            str = "Deserialization of %s by passing existing instance (of %s) not supported";
        }
        AbstractC50863Ofy.A1M(c4mv, abstractC38111ku, str, objArr);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0052  */
    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0s(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        Object objA0F;
        JsonDeserializer jsonDeserializer = this._arrayDelegateDeserializer;
        if (jsonDeserializer == null && (jsonDeserializer = this._delegateDeserializer) == null) {
            EnumC38731lu enumC38731luA0i = A0i(c4mv);
            boolean zA0r = c4mv.A0r(EnumC38931mE.A0M);
            if (zA0r || enumC38731luA0i != EnumC38731lu.Fail) {
                EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                EnumC39391nP enumC39391nP = EnumC39391nP.A01;
                if (enumC39391nPA22 == enumC39391nP) {
                    int iOrdinal = enumC38731luA0i.ordinal();
                    if (iOrdinal == 3) {
                        return A0U(c4mv);
                    }
                    if (iOrdinal == 2 || iOrdinal == 1) {
                        return B2d(c4mv);
                    }
                    c4mv.A0V(abstractC78133k5, EnumC39391nP.A05, A0f(c4mv), null, C18N.A1Z());
                } else if (zA0r) {
                    objA0F = A0P(abstractC78133k5, c4mv);
                    if (abstractC78133k5.A22() != enumC39391nP) {
                        A0z(c4mv);
                    }
                } else {
                    c4mv.A0W(abstractC78133k5, A0f(c4mv));
                }
            }
            throw C0RU.createAndThrow();
        }
        objA0F = this._valueInstantiator.A0F(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
        if (this._injectables != null) {
            A1L(c4mv);
        }
        C1084557k c1084557k = this._buildMethod;
        if (c1084557k != null) {
            try {
                return c1084557k.A00.invoke(objA0F, null);
            } catch (Exception e) {
                A1O(c4mv, e);
                throw C0RU.createAndThrow();
            }
        }
        return objA0F;
    }
}
