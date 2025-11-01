package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializerBase;
import p000X.AbstractC38111ku;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.AnonymousClass581;
import p000X.C0RU;
import p000X.C1084557k;
import p000X.C38981mM;
import p000X.C4MV;
import p000X.C4R4;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.QY7;

/* loaded from: classes10.dex */
public class BeanAsArrayBuilderDeserializer extends BeanDeserializerBase {
    public static final long serialVersionUID = 1;
    public final C1084557k _buildMethod;
    public final BeanDeserializerBase _delegate;
    public final AnonymousClass581[] _orderedProperties;
    public final AbstractC38111ku _targetType;

    public BeanAsArrayBuilderDeserializer(AbstractC38111ku abstractC38111ku, BeanDeserializerBase beanDeserializerBase, C1084557k c1084557k, AnonymousClass581[] anonymousClass581Arr) {
        super(beanDeserializerBase, beanDeserializerBase._ignoreAllUnknown);
        this._delegate = beanDeserializerBase;
        this._targetType = abstractC38111ku;
        this._orderedProperties = anonymousClass581Arr;
        this._buildMethod = c1084557k;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public JsonDeserializer A0N(QY7 qy7) {
        return this._delegate.A0N(qy7);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        Object objA0A;
        C38981mM c38981mM;
        if (!abstractC78133k5.A1W()) {
            AbstractC38111ku abstractC38111kuA0f = A0f(c4mv);
            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
            c4mv.A0V(abstractC78133k5, enumC39391nPA2C, abstractC38111kuA0f, "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array", this._beanType._class.getName(), enumC39391nPA2C);
        } else {
            if (this._vanillaProcessing) {
                objA0A = this._valueInstantiator.A0A(c4mv);
                AnonymousClass581[] anonymousClass581Arr = this._orderedProperties;
                int length = anonymousClass581Arr.length;
                int i = 0;
                while (true) {
                    EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                    EnumC39391nP enumC39391nP = EnumC39391nP.A01;
                    if (enumC39391nPA22 != enumC39391nP) {
                        if (i != length) {
                            AnonymousClass581 anonymousClass581 = anonymousClass581Arr[i];
                            if (anonymousClass581 != null) {
                                try {
                                    objA0A = anonymousClass581.A0G(abstractC78133k5, c4mv, objA0A);
                                } catch (Exception e) {
                                    e = e;
                                    c38981mM = anonymousClass581._propName;
                                    A1N(c4mv, objA0A, c38981mM._simpleName, e);
                                    throw C0RU.createAndThrow();
                                }
                            } else {
                                abstractC78133k5.A2B();
                            }
                            i++;
                        } else if (this._ignoreAllUnknown || !c4mv.A0r(EnumC38931mE.A0G)) {
                            while (abstractC78133k5.A22() != enumC39391nP) {
                                abstractC78133k5.A2B();
                            }
                        } else {
                            c4mv.A0n(this._beanType._class, "Unexpected JSON values; expected at most %d properties (in JSON Array)", AnonymousClass001.A1Z(length));
                        }
                    }
                }
                return this._buildMethod.A00.invoke(objA0A, null);
            }
            if (this._nonStandardCreation) {
                objA0A = A1F(abstractC78133k5, c4mv);
            } else {
                objA0A = this._valueInstantiator.A0A(c4mv);
                if (this._injectables != null) {
                    A1L(c4mv);
                }
                Class cls = this._needViewProcesing ? c4mv._view : null;
                AnonymousClass581[] anonymousClass581Arr2 = this._orderedProperties;
                int length2 = anonymousClass581Arr2.length;
                int i2 = 0;
                while (true) {
                    EnumC39391nP enumC39391nPA222 = abstractC78133k5.A22();
                    EnumC39391nP enumC39391nP2 = EnumC39391nP.A01;
                    if (enumC39391nPA222 != enumC39391nP2) {
                        if (i2 != length2) {
                            AnonymousClass581 anonymousClass5812 = anonymousClass581Arr2[i2];
                            i2++;
                            if (anonymousClass5812 == null || !(cls == null || anonymousClass5812.A0V(cls))) {
                                abstractC78133k5.A2B();
                            } else {
                                try {
                                    anonymousClass5812.A0G(abstractC78133k5, c4mv, objA0A);
                                } catch (Exception e2) {
                                    e = e2;
                                    c38981mM = anonymousClass5812._propName;
                                    A1N(c4mv, objA0A, c38981mM._simpleName, e);
                                    throw C0RU.createAndThrow();
                                }
                            }
                        } else if (this._ignoreAllUnknown || !c4mv.A0r(EnumC38931mE.A0G)) {
                            while (abstractC78133k5.A22() != enumC39391nP2) {
                                abstractC78133k5.A2B();
                            }
                        } else {
                            c4mv.A0a(enumC39391nP2, this, "Unexpected JSON value(s); expected at most %d properties (in JSON Array)", AnonymousClass001.A1Z(length2));
                        }
                    }
                }
            }
            try {
                return this._buildMethod.A00.invoke(objA0A, null);
            } catch (Exception e3) {
                A1O(c4mv, e3);
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        return this._delegate.A0R(abstractC78133k5, c4mv, obj);
    }
}
