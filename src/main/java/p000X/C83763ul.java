package p000X;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;

@JacksonStdImpl
/* renamed from: X.3ul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83763ul extends AbstractC50874OgB implements Serializable {
    public static final long serialVersionUID = 1;
    public AnonymousClass581[] _arrayDelegateArguments;
    public AbstractC65052x4 _arrayDelegateCreator;
    public AbstractC38111ku _arrayDelegateType;
    public AnonymousClass581[] _constructorArguments;
    public AbstractC65052x4 _defaultCreator;
    public AnonymousClass581[] _delegateArguments;
    public AbstractC65052x4 _delegateCreator;
    public AbstractC38111ku _delegateType;
    public AbstractC65052x4 _fromBigDecimalCreator;
    public AbstractC65052x4 _fromBigIntegerCreator;
    public AbstractC65052x4 _fromBooleanCreator;
    public AbstractC65052x4 _fromDoubleCreator;
    public AbstractC65052x4 _fromIntCreator;
    public AbstractC65052x4 _fromLongCreator;
    public AbstractC65052x4 _fromStringCreator;
    public final Class _valueClass;
    public final String _valueTypeDesc;
    public AbstractC65052x4 _withArgsCreator;

    public C83763ul(AbstractC38111ku abstractC38111ku) {
        this._valueTypeDesc = abstractC38111ku == null ? "UNKNOWN TYPE" : abstractC38111ku.toString();
        this._valueClass = abstractC38111ku == null ? Object.class : abstractC38111ku._class;
    }

    private C79333mP A00(C4MV c4mv, Throwable th) {
        Throwable cause;
        if (((th instanceof ExceptionInInitializerError) || (th instanceof InvocationTargetException)) && (cause = th.getCause()) != null) {
            th = cause;
        }
        return th instanceof C79333mP ? (C79333mP) th : c4mv.A0R(this._valueClass, th);
    }

    private Object A01(C4MV c4mv, AbstractC65052x4 abstractC65052x4, Object obj, AnonymousClass581[] anonymousClass581Arr) throws C79333mP {
        if (abstractC65052x4 == null) {
            throw C18O.A0W("No delegate constructor for ", this._valueTypeDesc);
        }
        try {
            if (anonymousClass581Arr == null) {
                return abstractC65052x4.A0K(obj);
            }
            int length = anonymousClass581Arr.length;
            Object[] objArr = new Object[length];
            for (int i = 0; i < length; i++) {
                AnonymousClass581 anonymousClass581 = anonymousClass581Arr[i];
                if (anonymousClass581 != null) {
                    c4mv.A0p(anonymousClass581.A0E());
                    throw C0RU.createAndThrow();
                }
                objArr[i] = obj;
            }
            return abstractC65052x4.A0L(objArr);
        } catch (Exception e) {
            throw A00(c4mv, e);
        }
    }

    public static void A02(C4MV c4mv, C83763ul c83763ul, AbstractC65042x3 abstractC65042x3, Throwable th) throws Throwable {
        c4mv.A0o(abstractC65042x3.A0A(), c83763ul.A00(c4mv, th));
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC50874OgB
    public AbstractC38111ku A04() {
        return this._arrayDelegateType;
    }

    @Override // p000X.AbstractC50874OgB
    public AbstractC38111ku A05() {
        return this._delegateType;
    }

    @Override // p000X.AbstractC50874OgB
    public AbstractC65052x4 A06() {
        return this._arrayDelegateCreator;
    }

    @Override // p000X.AbstractC50874OgB
    public AbstractC65052x4 A07() {
        return this._defaultCreator;
    }

    @Override // p000X.AbstractC50874OgB
    public AbstractC65052x4 A08() {
        return this._delegateCreator;
    }

    @Override // p000X.AbstractC50874OgB
    public Class A09() {
        return this._valueClass;
    }

    @Override // p000X.AbstractC50874OgB
    public Object A0A(C4MV c4mv) throws Throwable {
        AbstractC65052x4 abstractC65052x4 = this._defaultCreator;
        if (abstractC65052x4 == null) {
            super.A0A(c4mv);
            throw C0RU.createAndThrow();
        }
        try {
            return abstractC65052x4.A0J();
        } catch (Exception e) {
            c4mv.A0o(this._valueClass, A00(c4mv, e));
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC50874OgB
    public Object A0B(C4MV c4mv) {
        if (this._defaultCreator != null) {
            return A0A(c4mv);
        }
        if (this._withArgsCreator != null) {
            return A0L(c4mv, new Object[this._constructorArguments.length]);
        }
        super.A0B(c4mv);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC50874OgB
    public Object A0C(C4MV c4mv, double d) throws Throwable {
        AbstractC65052x4 abstractC65052x4;
        AbstractC65052x4 abstractC65052x42 = this._fromDoubleCreator;
        if (abstractC65052x42 != null) {
            try {
                return abstractC65052x42.A0K(Double.valueOf(d));
            } catch (Exception e) {
                e = e;
                abstractC65052x4 = this._fromDoubleCreator;
            }
        } else {
            if (this._fromBigDecimalCreator == null) {
                super.A0C(c4mv, d);
                throw C0RU.createAndThrow();
            }
            try {
                return this._fromBigDecimalCreator.A0K(BigDecimal.valueOf(d));
            } catch (Exception e2) {
                e = e2;
                abstractC65052x4 = this._fromBigDecimalCreator;
            }
        }
        A02(c4mv, this, abstractC65052x4, e);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC50874OgB
    public Object A0D(C4MV c4mv, int i) throws Throwable {
        AbstractC65052x4 abstractC65052x4;
        AbstractC65052x4 abstractC65052x42 = this._fromIntCreator;
        if (abstractC65052x42 != null) {
            try {
                return abstractC65052x42.A0K(Integer.valueOf(i));
            } catch (Exception e) {
                e = e;
                abstractC65052x4 = this._fromIntCreator;
            }
        } else {
            AbstractC65052x4 abstractC65052x43 = this._fromLongCreator;
            if (abstractC65052x43 != null) {
                try {
                    return abstractC65052x43.A0K(Long.valueOf(i));
                } catch (Exception e2) {
                    e = e2;
                    abstractC65052x4 = this._fromLongCreator;
                }
            } else if (this._fromBigIntegerCreator != null) {
                try {
                    return this._fromBigIntegerCreator.A0K(BigInteger.valueOf(i));
                } catch (Exception e3) {
                    e = e3;
                    abstractC65052x4 = this._fromBigIntegerCreator;
                }
            } else {
                AbstractC65052x4 abstractC65052x44 = this._fromDoubleCreator;
                if (abstractC65052x44 == null) {
                    super.A0D(c4mv, i);
                    throw C0RU.createAndThrow();
                }
                try {
                    return abstractC65052x44.A0K(Double.valueOf(i));
                } catch (Exception e4) {
                    e = e4;
                    abstractC65052x4 = this._fromDoubleCreator;
                }
            }
        }
        A02(c4mv, this, abstractC65052x4, e);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC50874OgB
    public Object A0E(C4MV c4mv, long j) throws Throwable {
        AbstractC65052x4 abstractC65052x4;
        AbstractC65052x4 abstractC65052x42 = this._fromLongCreator;
        if (abstractC65052x42 != null) {
            try {
                return abstractC65052x42.A0K(Long.valueOf(j));
            } catch (Exception e) {
                e = e;
                abstractC65052x4 = this._fromLongCreator;
            }
        } else if (this._fromBigIntegerCreator != null) {
            try {
                return this._fromBigIntegerCreator.A0K(BigInteger.valueOf(j));
            } catch (Exception e2) {
                e = e2;
                abstractC65052x4 = this._fromBigIntegerCreator;
            }
        } else {
            AbstractC65052x4 abstractC65052x43 = this._fromDoubleCreator;
            if (abstractC65052x43 == null) {
                super.A0E(c4mv, j);
                throw C0RU.createAndThrow();
            }
            try {
                return abstractC65052x43.A0K(Double.valueOf(j));
            } catch (Exception e3) {
                e = e3;
                abstractC65052x4 = this._fromDoubleCreator;
            }
        }
        A02(c4mv, this, abstractC65052x4, e);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC50874OgB
    public Object A0F(C4MV c4mv, Object obj) {
        AbstractC65052x4 abstractC65052x4 = this._arrayDelegateCreator;
        return (abstractC65052x4 != null || this._delegateCreator == null) ? A01(c4mv, abstractC65052x4, obj, this._arrayDelegateArguments) : A0G(c4mv, obj);
    }

    @Override // p000X.AbstractC50874OgB
    public Object A0G(C4MV c4mv, Object obj) {
        AbstractC65052x4 abstractC65052x4;
        AbstractC65052x4 abstractC65052x42 = this._delegateCreator;
        return (abstractC65052x42 != null || (abstractC65052x4 = this._arrayDelegateCreator) == null) ? A01(c4mv, abstractC65052x42, obj, this._delegateArguments) : A01(c4mv, abstractC65052x4, obj, this._arrayDelegateArguments);
    }

    @Override // p000X.AbstractC50874OgB
    public Object A0H(C4MV c4mv, String str) throws Throwable {
        AbstractC65052x4 abstractC65052x4 = this._fromStringCreator;
        if (abstractC65052x4 == null) {
            super.A0H(c4mv, str);
            throw C0RU.createAndThrow();
        }
        try {
            return abstractC65052x4.A0K(str);
        } catch (Exception e) {
            A02(c4mv, this, this._fromStringCreator, e);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC50874OgB
    public Object A0I(C4MV c4mv, BigDecimal bigDecimal) throws Throwable {
        AbstractC65052x4 abstractC65052x4;
        AbstractC65052x4 abstractC65052x42 = this._fromBigDecimalCreator;
        if (abstractC65052x42 == null) {
            if (this._fromDoubleCreator != null) {
                double dDoubleValue = bigDecimal.doubleValue();
                Double dValueOf = Double.isInfinite(dDoubleValue) ? null : Double.valueOf(dDoubleValue);
                if (dValueOf != null) {
                    try {
                        return this._fromDoubleCreator.A0K(dValueOf);
                    } catch (Exception e) {
                        e = e;
                        abstractC65052x4 = this._fromDoubleCreator;
                    }
                }
            }
            super.A0I(c4mv, bigDecimal);
            throw C0RU.createAndThrow();
        }
        try {
            return abstractC65052x42.A0K(bigDecimal);
        } catch (Exception e2) {
            e = e2;
            abstractC65052x4 = this._fromBigDecimalCreator;
        }
        A02(c4mv, this, abstractC65052x4, e);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC50874OgB
    public Object A0J(C4MV c4mv, BigInteger bigInteger) throws Throwable {
        AbstractC65052x4 abstractC65052x4 = this._fromBigIntegerCreator;
        if (abstractC65052x4 == null) {
            super.A0J(c4mv, bigInteger);
            throw C0RU.createAndThrow();
        }
        try {
            return abstractC65052x4.A0K(bigInteger);
        } catch (Exception e) {
            A02(c4mv, this, this._fromBigIntegerCreator, e);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC50874OgB
    public Object A0K(C4MV c4mv, boolean z) throws Throwable {
        AbstractC65052x4 abstractC65052x4 = this._fromBooleanCreator;
        if (abstractC65052x4 == null) {
            super.A0K(c4mv, z);
            throw C0RU.createAndThrow();
        }
        try {
            return abstractC65052x4.A0K(Boolean.valueOf(z));
        } catch (Exception e) {
            A02(c4mv, this, this._fromBooleanCreator, e);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC50874OgB
    public Object A0L(C4MV c4mv, Object[] objArr) throws Throwable {
        AbstractC65052x4 abstractC65052x4 = this._withArgsCreator;
        if (abstractC65052x4 == null) {
            super.A0L(c4mv, objArr);
            throw C0RU.createAndThrow();
        }
        try {
            return abstractC65052x4.A0L(objArr);
        } catch (Exception e) {
            c4mv.A0o(this._valueClass, A00(c4mv, e));
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC50874OgB
    public boolean A0M() {
        return this._fromBigDecimalCreator != null;
    }

    @Override // p000X.AbstractC50874OgB
    public boolean A0N() {
        return this._fromBigIntegerCreator != null;
    }

    @Override // p000X.AbstractC50874OgB
    public boolean A0O() {
        return this._fromBooleanCreator != null;
    }

    @Override // p000X.AbstractC50874OgB
    public boolean A0P() {
        return this._fromDoubleCreator != null;
    }

    @Override // p000X.AbstractC50874OgB
    public boolean A0Q() {
        return this._fromIntCreator != null;
    }

    @Override // p000X.AbstractC50874OgB
    public boolean A0R() {
        return this._fromLongCreator != null;
    }

    @Override // p000X.AbstractC50874OgB
    public boolean A0S() {
        return this._withArgsCreator != null;
    }

    @Override // p000X.AbstractC50874OgB
    public boolean A0T() {
        return this._fromStringCreator != null;
    }

    @Override // p000X.AbstractC50874OgB
    public boolean A0U() {
        return this._arrayDelegateType != null;
    }

    @Override // p000X.AbstractC50874OgB
    public boolean A0V() {
        return this._defaultCreator != null;
    }

    @Override // p000X.AbstractC50874OgB
    public boolean A0W() {
        return this._delegateType != null;
    }

    @Override // p000X.AbstractC50874OgB
    public AnonymousClass581[] A0X(C38921mD c38921mD) {
        return this._constructorArguments;
    }
}
