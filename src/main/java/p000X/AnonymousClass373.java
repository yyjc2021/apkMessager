package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Array;

/* renamed from: X.373 */
/* loaded from: classes2.dex */
public final class AnonymousClass373 extends C4F1 {
    public static final long serialVersionUID = 1;
    public final AbstractC38111ku _componentType;
    public final Object _emptyArray;

    @NeverInline
    public AnonymousClass373(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Object obj, Object obj2, Object obj3, boolean z) {
        super(null, c38131kw, obj.getClass(), obj2, obj3, null, abstractC38111ku.hashCode(), z);
        this._componentType = abstractC38111ku;
        this._emptyArray = obj;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0B() {
        return this._componentType;
    }

    @Override // p000X.AbstractC38111ku
    public /* bridge */ /* synthetic */ AbstractC38111ku A0F() {
        return this._asStatic ? this : new AnonymousClass373(this._componentType.A0F(), this._bindings, this._emptyArray, this._valueHandler, this._typeHandler, true);
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0I(AbstractC38111ku abstractC38111ku) throws NegativeArraySizeException {
        return new AnonymousClass373(abstractC38111ku, this._bindings, Array.newInstance((Class<?>) abstractC38111ku._class, 0), this._valueHandler, this._typeHandler, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0J(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, AbstractC38111ku[] abstractC38111kuArr) {
        return null;
    }

    @Override // p000X.AbstractC38111ku
    public /* bridge */ /* synthetic */ AbstractC38111ku A0L(Object obj) {
        AbstractC38111ku abstractC38111ku = this._componentType;
        return obj == abstractC38111ku._typeHandler ? this : new AnonymousClass373(abstractC38111ku.A0N(obj), this._bindings, this._emptyArray, this._valueHandler, this._typeHandler, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public /* bridge */ /* synthetic */ AbstractC38111ku A0M(Object obj) {
        AbstractC38111ku abstractC38111ku = this._componentType;
        return obj == abstractC38111ku._valueHandler ? this : new AnonymousClass373(abstractC38111ku.A0O(obj), this._bindings, this._emptyArray, this._valueHandler, this._typeHandler, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public /* bridge */ /* synthetic */ AbstractC38111ku A0N(Object obj) {
        return obj == this._typeHandler ? this : new AnonymousClass373(this._componentType, this._bindings, this._emptyArray, this._valueHandler, obj, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public /* bridge */ /* synthetic */ AbstractC38111ku A0O(Object obj) {
        return obj == this._valueHandler ? this : new AnonymousClass373(this._componentType, this._bindings, this._emptyArray, obj, this._typeHandler, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public StringBuilder A0Q(StringBuilder sb) {
        sb.append('[');
        return this._componentType.A0Q(sb);
    }

    @Override // p000X.AbstractC38111ku
    public StringBuilder A0R(StringBuilder sb) {
        sb.append('[');
        return this._componentType.A0R(sb);
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0T() {
        return this._componentType.A0T();
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0U() {
        return super.A0U() || this._componentType.A0U();
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0V() {
        return false;
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0W() {
        return true;
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0Y() {
        return true;
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0c() {
        return true;
    }

    @Override // p000X.AbstractC38111ku
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return this._componentType.equals(((AnonymousClass373) obj)._componentType);
    }

    @Override // p000X.AbstractC38111ku
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[array type, component type: ");
        sbA0k.append(this._componentType);
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
