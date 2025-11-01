package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;

/* renamed from: X.1ku */
/* loaded from: classes2.dex */
public abstract class AbstractC38111ku extends AnonymousClass490 implements Serializable, Type {
    public static final long serialVersionUID = 1;
    public final boolean _asStatic;
    public final Class _class;
    public final int _hash;
    public final Object _typeHandler;
    public final Object _valueHandler;

    public AbstractC38111ku(AbstractC38111ku abstractC38111ku) {
        this._class = abstractC38111ku._class;
        this._hash = abstractC38111ku._hash;
        this._valueHandler = abstractC38111ku._valueHandler;
        this._typeHandler = abstractC38111ku._typeHandler;
        this._asStatic = abstractC38111ku._asStatic;
    }

    @NeverInline
    public static AbstractC38111ku A00(AbstractC38111ku abstractC38111ku, int i) {
        AbstractC38111ku abstractC38111kuA0G = abstractC38111ku.A0G(i);
        return abstractC38111kuA0G == null ? C38101kt.A05 : abstractC38111kuA0G;
    }

    @NeverInline
    public static void A01(StringBuilder sb, Object obj) {
        sb.append(((C4F1) obj).A0e());
        sb.append('>');
    }

    public AbstractC38111ku A0B() {
        return null;
    }

    public AbstractC38111ku A0C() {
        return null;
    }

    @Override // p000X.AnonymousClass490
    /* renamed from: A0D */
    public AbstractC38111ku A09() {
        return null;
    }

    public abstract AbstractC38111ku A0E();

    public abstract AbstractC38111ku A0F();

    public abstract AbstractC38111ku A0G(int i);

    public AbstractC38111ku A0H(AbstractC38111ku abstractC38111ku) {
        Object obj = abstractC38111ku._typeHandler;
        AbstractC38111ku abstractC38111kuA0N = obj != this._typeHandler ? A0N(obj) : this;
        Object obj2 = abstractC38111ku._valueHandler;
        return obj2 != this._valueHandler ? abstractC38111kuA0N.A0O(obj2) : abstractC38111kuA0N;
    }

    public abstract AbstractC38111ku A0I(AbstractC38111ku abstractC38111ku);

    public abstract AbstractC38111ku A0J(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, AbstractC38111ku[] abstractC38111kuArr);

    public abstract AbstractC38111ku A0K(Class cls);

    public abstract AbstractC38111ku A0L(Object obj);

    public abstract AbstractC38111ku A0M(Object obj);

    public abstract AbstractC38111ku A0N(Object obj);

    public abstract AbstractC38111ku A0O(Object obj);

    public abstract C38131kw A0P();

    public abstract StringBuilder A0Q(StringBuilder sb);

    public abstract StringBuilder A0R(StringBuilder sb);

    public boolean A0S() {
        return true;
    }

    public boolean A0T() {
        return ((C4F1) this)._bindings._types.length > 0;
    }

    public boolean A0U() {
        return (this._typeHandler == null && this._valueHandler == null) ? false : true;
    }

    public boolean A0V() {
        return Modifier.isAbstract(this._class.getModifiers());
    }

    public boolean A0W() {
        return false;
    }

    public boolean A0X() {
        return false;
    }

    public boolean A0Y() {
        if ((this._class.getModifiers() & 1536) == 0) {
            return true;
        }
        return this._class.isPrimitive();
    }

    public boolean A0Z() {
        return false;
    }

    public final boolean A0a() {
        Class cls = this._class;
        C39001mO[] c39001mOArr = C38991mN.A01;
        return Enum.class.isAssignableFrom(cls);
    }

    public final boolean A0b() {
        Class cls = this._class;
        C39001mO[] c39001mOArr = C38991mN.A01;
        Class superclass = cls.getSuperclass();
        return superclass != null && "java.lang.Record".equals(superclass.getName());
    }

    public abstract boolean A0c();

    @NeverInline
    public final boolean A0d(Class cls) {
        Class cls2 = this._class;
        return cls2 == cls || cls.isAssignableFrom(cls2);
    }

    public abstract boolean equals(Object obj);

    public int hashCode() {
        return this._hash;
    }

    public abstract String toString();

    public AbstractC38111ku(Class cls, Object obj, Object obj2, int i, boolean z) {
        this._class = cls;
        this._hash = (i * 31) + cls.hashCode();
        this._valueHandler = obj;
        this._typeHandler = obj2;
        this._asStatic = z;
    }
}
