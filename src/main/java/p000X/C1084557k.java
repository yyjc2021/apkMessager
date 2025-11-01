package p000X;

import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* renamed from: X.57k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1084557k extends AbstractC65052x4 implements Serializable {
    public static final long serialVersionUID = 1;
    public final transient Method A00;
    public Class[] _paramClasses;
    public C21490AOs _serialization;

    public C1084557k(C21490AOs c21490AOs) {
        super(null, null, null);
        this.A00 = null;
        this._serialization = c21490AOs;
    }

    @Override // p000X.C3K1
    public int A03() {
        return this.A00.getModifiers();
    }

    @Override // p000X.C3K1
    public AbstractC38111ku A04() {
        return this.A01.CsO(this.A00.getGenericReturnType());
    }

    @Override // p000X.C3K1
    public Class A05() {
        return this.A00.getReturnType();
    }

    @Override // p000X.C3K1
    public String A06() {
        return this.A00.getName();
    }

    @Override // p000X.C3K1
    public /* bridge */ /* synthetic */ AnnotatedElement A08() {
        return this.A00;
    }

    @Override // p000X.AbstractC65042x3
    public /* bridge */ /* synthetic */ C3K1 A09(C57T c57t) {
        return new C1084557k(c57t, this.A01, this.A00, this._paramAnnotations);
    }

    @Override // p000X.AbstractC65042x3
    public Class A0A() {
        return this.A00.getDeclaringClass();
    }

    @Override // p000X.AbstractC65042x3
    public Object A0B(Object obj) {
        try {
            return this.A00.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new IllegalArgumentException(AbstractC10760Rg.A0x("Failed to getValue() with method ", A0C(), ": ", C38991mN.A0A(e)), e);
        }
    }

    @Override // p000X.AbstractC65042x3
    public String A0C() {
        StringBuilder sbA0n;
        String str;
        String strA0C = super.A0C();
        Method method = this.A00;
        int length = method.getParameterTypes().length;
        if (length == 0) {
            sbA0n = AnonymousClass001.A0n(strA0C);
            str = "()";
        } else {
            if (length != 1) {
                return String.format("%s(%d params)", AnonymousClass001.A1a(super.A0C(), method.getParameterTypes().length));
            }
            sbA0n = AnonymousClass001.A0n(strA0C);
            sbA0n.append("(");
            sbA0n.append(A0I(0).getName());
            str = ")";
        }
        return AnonymousClass001.A0e(str, sbA0n);
    }

    @Override // p000X.AbstractC65042x3
    public /* bridge */ /* synthetic */ Member A0D() {
        return this.A00;
    }

    @Override // p000X.AbstractC65052x4
    public int A0F() {
        return this.A00.getParameterTypes().length;
    }

    @Override // p000X.AbstractC65052x4
    public AbstractC38111ku A0G(int i) {
        Type[] genericParameterTypes = this.A00.getGenericParameterTypes();
        if (i >= genericParameterTypes.length) {
            return null;
        }
        return this.A01.CsO(genericParameterTypes[i]);
    }

    @Override // p000X.AbstractC65052x4
    public Class A0I(int i) {
        Class<?>[] parameterTypes = this._paramClasses;
        if (parameterTypes == null) {
            parameterTypes = this.A00.getParameterTypes();
            this._paramClasses = parameterTypes;
        }
        if (i >= parameterTypes.length) {
            return null;
        }
        return parameterTypes[i];
    }

    @Override // p000X.AbstractC65052x4
    public final Object A0J() {
        return this.A00.invoke(null, null);
    }

    @Override // p000X.AbstractC65052x4
    public final Object A0K(Object obj) {
        return this.A00.invoke(null, obj);
    }

    @Override // p000X.AbstractC65052x4
    public final Object A0L(Object[] objArr) {
        return this.A00.invoke(null, objArr);
    }

    @Override // p000X.C3K1
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (C38991mN.A0M(getClass(), obj)) {
            return AbstractC57752iI.A00(this.A00, ((C1084557k) obj).A00);
        }
        return false;
    }

    @Override // p000X.C3K1
    public int hashCode() {
        return this.A00.hashCode();
    }

    public Object readResolve() throws NoSuchMethodException, SecurityException {
        C21490AOs c21490AOs = this._serialization;
        Class cls = c21490AOs.clazz;
        try {
            Method declaredMethod = cls.getDeclaredMethod(c21490AOs.name, c21490AOs.args);
            if (!declaredMethod.isAccessible()) {
                C38991mN.A0J(declaredMethod, false);
            }
            return new C1084557k(null, null, declaredMethod, null);
        } catch (Exception unused) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Could not find method '", this._serialization.name, "' from Class '", cls.getName()));
        }
    }

    @Override // p000X.C3K1
    public String toString() {
        return AbstractC10760Rg.A0k("[method ", A0C(), "]");
    }

    public Object writeReplace() {
        Method method = this.A00;
        C21490AOs c21490AOs = new C21490AOs();
        c21490AOs.clazz = method.getDeclaringClass();
        c21490AOs.name = method.getName();
        c21490AOs.args = method.getParameterTypes();
        return new C1084557k(c21490AOs);
    }

    public C1084557k(C57T c57t, C4BL c4bl, Method method, C57T[] c57tArr) {
        super(c57t, c4bl, c57tArr);
        if (method != null) {
            this.A00 = method;
            return;
        }
        throw AnonymousClass001.A0L("Cannot construct AnnotatedMethod with null Method");
    }
}
