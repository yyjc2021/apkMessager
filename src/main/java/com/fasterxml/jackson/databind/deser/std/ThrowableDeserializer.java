package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializer;
import java.util.Arrays;
import java.util.Set;
import p000X.AbstractC50874OgB;
import p000X.AbstractC76803hP;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass581;
import p000X.C0RU;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.QY7;

/* loaded from: classes10.dex */
public class ThrowableDeserializer extends BeanDeserializer {
    public static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public JsonDeserializer A0N(QY7 qy7) {
        if (getClass() != ThrowableDeserializer.class) {
            return this;
        }
        ThrowableDeserializer throwableDeserializer = new ThrowableDeserializer(this, qy7);
        throwableDeserializer._vanillaProcessing = false;
        return throwableDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializer
    public Object A1P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Exception {
        AbstractC50874OgB abstractC50874OgB;
        Object objA0A;
        Class cls;
        String str;
        if (this._propertyBasedCreator != null) {
            return A1A(abstractC78133k5, c4mv);
        }
        JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        if (jsonDeserializer != null) {
            return this._valueInstantiator.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
        }
        if (this._beanType.A0V()) {
            cls = this._beanType._class;
            abstractC50874OgB = this._valueInstantiator;
            str = "abstract type (need to add/enable type information?)";
        } else {
            abstractC50874OgB = this._valueInstantiator;
            boolean zA0T = abstractC50874OgB.A0T();
            boolean zA0V = abstractC50874OgB.A0V();
            if (zA0T || zA0V) {
                Throwable th = null;
                Object[] objArrCopyOf = null;
                Throwable[] thArr = null;
                int i = 0;
                while (!abstractC78133k5.A1b(EnumC39391nP.A02)) {
                    String strA1p = abstractC78133k5.A1p();
                    AnonymousClass581 anonymousClass581A02 = this._beanProperties.A02(strA1p);
                    abstractC78133k5.A22();
                    if (anonymousClass581A02 != null) {
                        if (!"cause".equals(anonymousClass581A02._propName._simpleName) || !abstractC78133k5.A1b(EnumC39391nP.A09)) {
                            if (th != null) {
                                anonymousClass581A02.A0O(th, abstractC78133k5, c4mv);
                            } else {
                                if (objArrCopyOf == null) {
                                    int i2 = this._beanProperties._size;
                                    objArrCopyOf = new Object[i2 + i2];
                                } else if (i == objArrCopyOf.length) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i + 16);
                                }
                                int i3 = i + 1;
                                objArrCopyOf[i] = anonymousClass581A02;
                                i = i3 + 1;
                                objArrCopyOf[i3] = anonymousClass581A02.A0F(abstractC78133k5, c4mv);
                            }
                        }
                    } else if ("message".equalsIgnoreCase(strA1p)) {
                        String strA25 = abstractC78133k5.A25();
                        AbstractC50874OgB abstractC50874OgB2 = this._valueInstantiator;
                        if (zA0T) {
                            if (strA25 == null) {
                                strA25 = null;
                            }
                            objA0A = abstractC50874OgB2.A0H(c4mv, strA25);
                        } else {
                            objA0A = abstractC50874OgB2.A0A(c4mv);
                        }
                        th = (Throwable) objA0A;
                    } else {
                        Set set = this._ignorableProps;
                        if (set != null && set.contains(strA1p)) {
                            abstractC78133k5.A2B();
                        } else if ("suppressed".equalsIgnoreCase(strA1p)) {
                            thArr = abstractC78133k5.A1b(EnumC39391nP.A09) ? null : (Throwable[]) c4mv.A0J(AbstractC76803hP.A0D(c4mv._config, Throwable[].class)).A0P(abstractC78133k5, c4mv);
                        } else if ("localizedMessage".equalsIgnoreCase(strA1p)) {
                            abstractC78133k5.A2B();
                        } else if (this._anySetter != null) {
                            if (th == null) {
                                AbstractC50874OgB abstractC50874OgB3 = this._valueInstantiator;
                                th = (Throwable) (zA0T ? abstractC50874OgB3.A0H(c4mv, null) : abstractC50874OgB3.A0A(c4mv));
                            }
                            this._anySetter.A06(abstractC78133k5, c4mv, th, strA1p);
                        } else {
                            A1J(abstractC78133k5, c4mv, th, strA1p);
                        }
                    }
                    abstractC78133k5.A22();
                }
                if (th == null) {
                    AbstractC50874OgB abstractC50874OgB4 = this._valueInstantiator;
                    th = (Throwable) (zA0T ? abstractC50874OgB4.A0H(c4mv, null) : abstractC50874OgB4.A0A(c4mv));
                }
                if (objArrCopyOf != null) {
                    for (int i4 = 0; i4 < i; i4 += 2) {
                        ((AnonymousClass581) objArrCopyOf[i4]).A0P(th, objArrCopyOf[i4 + 1]);
                    }
                }
                if (thArr == null) {
                    return th;
                }
                for (Throwable th2 : thArr) {
                    if (th2 != null) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                }
                return th;
            }
            cls = this._beanType._class;
            str = "Throwable needs a default constructor, a single-String-arg constructor; or explicit @JsonCreator";
        }
        c4mv.A0f(abstractC50874OgB, cls, str, new Object[0]);
        throw C0RU.createAndThrow();
    }
}
