package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2uu */
/* loaded from: classes2.dex */
public class C63862uu extends C4F1 {
    public static final long serialVersionUID = 1;
    public final AbstractC38111ku _keyType;
    public final AbstractC38111ku _valueType;

    @NeverInline
    public C63862uu(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2, C4F1 c4f1) {
        super(c4f1);
        this._keyType = abstractC38111ku;
        this._valueType = abstractC38111ku2;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0B() {
        return this._valueType;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0C() {
        return this._keyType;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0H(AbstractC38111ku abstractC38111ku) {
        AbstractC38111ku abstractC38111kuA0H;
        AbstractC38111ku abstractC38111kuA0H2;
        AbstractC38111ku abstractC38111kuA0H3 = super.A0H(abstractC38111ku);
        AbstractC38111ku abstractC38111kuA0C = abstractC38111ku.A0C();
        if ((abstractC38111kuA0H3 instanceof C63862uu) && abstractC38111kuA0C != null && (abstractC38111kuA0H2 = this._keyType.A0H(abstractC38111kuA0C)) != this._keyType) {
            abstractC38111kuA0H3 = ((C63862uu) abstractC38111kuA0H3).A0g(abstractC38111kuA0H2);
        }
        AbstractC38111ku abstractC38111kuA0B = abstractC38111ku.A0B();
        return (abstractC38111kuA0B == null || (abstractC38111kuA0H = this._valueType.A0H(abstractC38111kuA0B)) == this._valueType) ? abstractC38111kuA0H3 : abstractC38111kuA0H3.A0I(abstractC38111kuA0H);
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0I(AbstractC38111ku abstractC38111ku) {
        if (this._valueType == abstractC38111ku) {
            return this;
        }
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63862uu(this._superClass, this._keyType, abstractC38111ku, c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0J(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, AbstractC38111ku[] abstractC38111kuArr) {
        return new C63862uu(abstractC38111ku, this._keyType, this._valueType, c38131kw, cls, this._valueHandler, this._typeHandler, abstractC38111kuArr, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public StringBuilder A0Q(StringBuilder sb) {
        C4F1.A08(this._class, sb, true);
        return sb;
    }

    @Override // p000X.AbstractC38111ku
    public StringBuilder A0R(StringBuilder sb) {
        C4F1.A08(this._class, sb, false);
        sb.append('<');
        this._keyType.A0R(sb);
        this._valueType.A0R(sb);
        sb.append(">;");
        return sb;
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0U() {
        return super.A0U() || this._valueType.A0U() || this._keyType.A0U();
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0Z() {
        return true;
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0c() {
        return true;
    }

    @Override // p000X.C4F1
    public String A0e() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Class cls = this._class;
        sbA0k.append(cls.getName());
        if (this._keyType != null && cls.getTypeParameters().length == 2) {
            sbA0k.append('<');
            sbA0k.append(((C4F1) this._keyType).A0e());
            sbA0k.append(',');
            AbstractC38111ku.A01(sbA0k, this._valueType);
        }
        return sbA0k.toString();
    }

    @Override // p000X.AbstractC38111ku
    /* renamed from: A0f */
    public C63862uu A0F() {
        if (this._asStatic) {
            return this;
        }
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63862uu(this._superClass, this._keyType, this._valueType.A0F(), c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, true);
    }

    public C63862uu A0g(AbstractC38111ku abstractC38111ku) {
        if (abstractC38111ku == this._keyType) {
            return this;
        }
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63862uu(this._superClass, abstractC38111ku, this._valueType, c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    /* renamed from: A0h */
    public C63862uu A0L(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63862uu(this._superClass, this._keyType, this._valueType.A0N(obj), c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    /* renamed from: A0i */
    public C63862uu A0M(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63862uu(this._superClass, this._keyType, this._valueType.A0O(obj), c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    public C63862uu A0j(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63862uu(this._superClass, this._keyType.A0O(obj), this._valueType, c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    /* renamed from: A0k */
    public C63862uu A0N(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63862uu(this._superClass, this._keyType, this._valueType, c38131kw, cls, this._valueHandler, obj, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    /* renamed from: A0l */
    public C63862uu A0O(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63862uu(this._superClass, this._keyType, this._valueType, c38131kw, cls, obj, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C63862uu c63862uu = (C63862uu) obj;
                if (this._class != c63862uu._class || !this._keyType.equals(c63862uu._keyType) || !this._valueType.equals(c63862uu._valueType)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC38111ku
    public String toString() {
        return String.format("[map-like type; class %s, %s -> %s]", this._class.getName(), this._keyType, this._valueType);
    }

    public C63862uu(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2, AbstractC38111ku abstractC38111ku3, C38131kw c38131kw, Class cls, Object obj, Object obj2, AbstractC38111ku[] abstractC38111kuArr, boolean z) {
        super(abstractC38111ku, c38131kw, cls, obj, obj2, abstractC38111kuArr, (abstractC38111ku2.hashCode() * 31) + abstractC38111ku3.hashCode(), z);
        this._keyType = abstractC38111ku2;
        this._valueType = abstractC38111ku3;
    }
}
