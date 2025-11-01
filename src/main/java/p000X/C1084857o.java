package p000X;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;

/* renamed from: X.57o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1084857o extends AbstractC65052x4 {
    public static final long serialVersionUID = 1;
    public final Constructor _constructor;
    public C21488AOq _serialization;

    public C1084857o(C21488AOq c21488AOq) {
        super(null, null, null);
        this._constructor = null;
        this._serialization = c21488AOq;
    }

    @Override // p000X.C3K1
    public int A03() {
        return this._constructor.getModifiers();
    }

    @Override // p000X.C3K1
    public AbstractC38111ku A04() {
        return this.A01.CsO(this._constructor.getDeclaringClass());
    }

    @Override // p000X.C3K1
    public Class A05() {
        return this._constructor.getDeclaringClass();
    }

    @Override // p000X.C3K1
    public String A06() {
        return this._constructor.getName();
    }

    @Override // p000X.C3K1
    public /* bridge */ /* synthetic */ AnnotatedElement A08() {
        return this._constructor;
    }

    @Override // p000X.AbstractC65042x3
    public /* bridge */ /* synthetic */ C3K1 A09(C57T c57t) {
        return new C1084857o(c57t, this.A01, this._constructor, this._paramAnnotations);
    }

    @Override // p000X.AbstractC65042x3
    public Class A0A() {
        return this._constructor.getDeclaringClass();
    }

    @Override // p000X.AbstractC65042x3
    public Object A0B(Object obj) {
        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Cannot call getValue() on constructor of ", this._constructor.getDeclaringClass().getName()));
    }

    @Override // p000X.AbstractC65042x3
    public Member A0D() {
        return this._constructor;
    }

    @Override // p000X.AbstractC65052x4
    public int A0F() {
        return this._constructor.getParameterCount();
    }

    @Override // p000X.AbstractC65052x4
    public AbstractC38111ku A0G(int i) {
        Type[] genericParameterTypes = this._constructor.getGenericParameterTypes();
        if (i >= genericParameterTypes.length) {
            return null;
        }
        return this.A01.CsO(genericParameterTypes[i]);
    }

    @Override // p000X.AbstractC65052x4
    public Class A0I(int i) {
        Class<?>[] parameterTypes = this._constructor.getParameterTypes();
        if (i >= parameterTypes.length) {
            return null;
        }
        return parameterTypes[i];
    }

    @Override // p000X.AbstractC65052x4
    public final Object A0J() {
        return this._constructor.newInstance(null);
    }

    @Override // p000X.AbstractC65052x4
    public final Object A0K(Object obj) {
        return this._constructor.newInstance(obj);
    }

    @Override // p000X.AbstractC65052x4
    public final Object A0L(Object[] objArr) {
        return this._constructor.newInstance(objArr);
    }

    @Override // p000X.C3K1
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (C38991mN.A0M(getClass(), obj)) {
            return AbstractC57752iI.A00(this._constructor, ((C1084857o) obj)._constructor);
        }
        return false;
    }

    @Override // p000X.C3K1
    public int hashCode() {
        Constructor constructor = this._constructor;
        if (constructor == null) {
            return 0;
        }
        return constructor.hashCode();
    }

    public Object readResolve() throws NoSuchMethodException, SecurityException {
        C21488AOq c21488AOq = this._serialization;
        Class cls = c21488AOq.clazz;
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(c21488AOq.args);
            if (!declaredConstructor.isAccessible()) {
                C38991mN.A0J(declaredConstructor, false);
            }
            return new C1084857o(null, null, declaredConstructor, null);
        } catch (Exception unused) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0F(this._serialization.args.length, "Could not find constructor with ", " args from Class '", cls.getName()));
        }
    }

    @Override // p000X.C3K1
    public String toString() {
        int parameterCount = this._constructor.getParameterCount();
        return String.format("[constructor for %s (%d arg%s), annotations: %s", C38991mN.A06(this._constructor.getDeclaringClass()), Integer.valueOf(parameterCount), parameterCount == 1 ? "" : MDp.__redex_internal_original_name, this.A00);
    }

    public Object writeReplace() {
        Constructor constructor = this._constructor;
        C21488AOq c21488AOq = new C21488AOq();
        c21488AOq.clazz = constructor.getDeclaringClass();
        c21488AOq.args = constructor.getParameterTypes();
        return new C1084857o(c21488AOq);
    }

    public C1084857o(C57T c57t, C4BL c4bl, Constructor constructor, C57T[] c57tArr) {
        super(c57t, c4bl, c57tArr);
        constructor.getClass();
        this._constructor = constructor;
    }
}
