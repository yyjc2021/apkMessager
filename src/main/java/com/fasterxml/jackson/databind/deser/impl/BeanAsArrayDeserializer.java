package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializerBase;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.AnonymousClass581;
import p000X.C0RU;
import p000X.C38991mN;
import p000X.C4MV;
import p000X.C4R4;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.QY7;

/* loaded from: classes10.dex */
public class BeanAsArrayDeserializer extends BeanDeserializerBase {
    public static final long serialVersionUID = 1;
    public final BeanDeserializerBase _delegate;
    public final AnonymousClass581[] _orderedProperties;

    public BeanAsArrayDeserializer(BeanDeserializerBase beanDeserializerBase, AnonymousClass581[] anonymousClass581Arr) {
        super(beanDeserializerBase, beanDeserializerBase._ignoreAllUnknown);
        this._delegate = beanDeserializerBase;
        this._orderedProperties = anonymousClass581Arr;
    }

    private void A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        c4mv.A0V(abstractC78133k5, abstractC78133k5.A2C(), A0f(c4mv), "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array", C38991mN.A04(this._beanType), abstractC78133k5.A2C());
        throw C0RU.createAndThrow();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public JsonDeserializer A0N(QY7 qy7) {
        return this._delegate.A0N(qy7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x007d, code lost:
    
        if (r9.A0r(p000X.EnumC38931mE.A0G) != false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x007f, code lost:
    
        r9.A0a(r3, r7, "Unexpected JSON values; expected at most %d properties (in JSON Array)", p000X.AnonymousClass001.A1Z(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x00ae, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0041, code lost:
    
        if (r7._ignoreAllUnknown == false) goto L114;
     */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00a2: IGET (r0 I:X.1mM) = (r3 I:X.581) X.581._propName X.1mM, block:B:124:0x00a2 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00a6: INVOKE 
      (r7v0 ?? I:com.fasterxml.jackson.databind.deser.BeanDeserializerBase)
      (r9v0 ?? I:X.4MV)
      (r4 I:java.lang.Object)
      (r0 I:java.lang.String)
      (r1 I:java.lang.Throwable)
     VIRTUAL call: com.fasterxml.jackson.databind.deser.BeanDeserializerBase.A1N(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void A[MD:(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void (m)], block:B:124:0x00a2 */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.581] */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        ?? r3;
        Object objA1N;
        Object objA0A;
        int length;
        EnumC39391nP enumC39391nP;
        if (abstractC78133k5.A1W()) {
            try {
                if (this._vanillaProcessing) {
                    objA0A = this._valueInstantiator.A0A(c4mv);
                    abstractC78133k5.A1O(objA0A);
                    AnonymousClass581[] anonymousClass581Arr = this._orderedProperties;
                    length = anonymousClass581Arr.length;
                    int i = 0;
                    while (true) {
                        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                        enumC39391nP = EnumC39391nP.A01;
                        if (enumC39391nPA22 == enumC39391nP) {
                            break;
                        }
                        if (i != length) {
                            AnonymousClass581 anonymousClass581 = anonymousClass581Arr[i];
                            if (anonymousClass581 != null) {
                                anonymousClass581.A0O(objA0A, abstractC78133k5, c4mv);
                            } else {
                                abstractC78133k5.A2B();
                            }
                            i++;
                        } else if (!this._ignoreAllUnknown) {
                        }
                    }
                    do {
                        abstractC78133k5.A2B();
                    } while (abstractC78133k5.A22() != enumC39391nP);
                    return objA0A;
                }
                if (this._nonStandardCreation) {
                    return A1F(abstractC78133k5, c4mv);
                }
                objA0A = this._valueInstantiator.A0A(c4mv);
                abstractC78133k5.A1O(objA0A);
                if (this._injectables != null) {
                    A1L(c4mv);
                }
                Class cls = this._needViewProcesing ? c4mv._view : null;
                AnonymousClass581[] anonymousClass581Arr2 = this._orderedProperties;
                length = anonymousClass581Arr2.length;
                int i2 = 0;
                while (true) {
                    EnumC39391nP enumC39391nPA222 = abstractC78133k5.A22();
                    enumC39391nP = EnumC39391nP.A01;
                    if (enumC39391nPA222 == enumC39391nP) {
                        break;
                    }
                    if (i2 != length) {
                        AnonymousClass581 anonymousClass5812 = anonymousClass581Arr2[i2];
                        i2++;
                        if (anonymousClass5812 == null || !(cls == null || anonymousClass5812.A0V(cls))) {
                            abstractC78133k5.A2B();
                        } else {
                            anonymousClass5812.A0O(objA0A, abstractC78133k5, c4mv);
                        }
                    }
                }
                do {
                    abstractC78133k5.A2B();
                } while (abstractC78133k5.A22() != enumC39391nP);
                return objA0A;
            } catch (Exception e) {
                A1N(c4mv, objA1N, r3._propName._simpleName, e);
                throw C0RU.createAndThrow();
            }
        }
        A00(abstractC78133k5, c4mv);
        throw C0RU.createAndThrow();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws C4R4 {
        abstractC78133k5.A1O(obj);
        if (abstractC78133k5.A1W()) {
            if (this._injectables != null) {
                A1L(c4mv);
            }
            AnonymousClass581[] anonymousClass581Arr = this._orderedProperties;
            int length = anonymousClass581Arr.length;
            int i = 0;
            while (true) {
                EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                EnumC39391nP enumC39391nP = EnumC39391nP.A01;
                if (enumC39391nPA22 == enumC39391nP) {
                    return obj;
                }
                if (i != length) {
                    AnonymousClass581 anonymousClass581 = anonymousClass581Arr[i];
                    if (anonymousClass581 != null) {
                        try {
                            anonymousClass581.A0O(obj, abstractC78133k5, c4mv);
                        } catch (Exception e) {
                            A1N(c4mv, obj, anonymousClass581._propName._simpleName, e);
                            throw C0RU.createAndThrow();
                        }
                    } else {
                        abstractC78133k5.A2B();
                    }
                    i++;
                } else {
                    if (this._ignoreAllUnknown || !c4mv.A0r(EnumC38931mE.A0G)) {
                        do {
                            abstractC78133k5.A2B();
                        } while (abstractC78133k5.A22() != enumC39391nP);
                        return obj;
                    }
                    c4mv.A0a(enumC39391nP, this, "Unexpected JSON values; expected at most %d properties (in JSON Array)", AnonymousClass001.A1Z(length));
                }
            }
        } else {
            A00(abstractC78133k5, c4mv);
        }
        throw C0RU.createAndThrow();
    }
}
