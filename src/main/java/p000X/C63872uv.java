package p000X;

/* renamed from: X.2uv */
/* loaded from: classes2.dex */
public class C63872uv extends C4F1 {
    public static final long serialVersionUID = 1;
    public final AbstractC38111ku _elementType;

    public C63872uv(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2, C38131kw c38131kw, Class cls, Object obj, Object obj2, AbstractC38111ku[] abstractC38111kuArr, boolean z) {
        super(abstractC38111ku, c38131kw, cls, obj, obj2, abstractC38111kuArr, abstractC38111ku2.hashCode(), z);
        this._elementType = abstractC38111ku2;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0B() {
        return this._elementType;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0H(AbstractC38111ku abstractC38111ku) {
        AbstractC38111ku abstractC38111kuA0H;
        AbstractC38111ku abstractC38111kuA0H2 = super.A0H(abstractC38111ku);
        AbstractC38111ku abstractC38111kuA0B = abstractC38111ku.A0B();
        return (abstractC38111kuA0B == null || (abstractC38111kuA0H = this._elementType.A0H(abstractC38111kuA0B)) == this._elementType) ? abstractC38111kuA0H2 : abstractC38111kuA0H2.A0I(abstractC38111kuA0H);
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0I(AbstractC38111ku abstractC38111ku) {
        if (this._elementType == abstractC38111ku) {
            return this;
        }
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63872uv(this._superClass, abstractC38111ku, c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0J(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, AbstractC38111ku[] abstractC38111kuArr) {
        return new C63872uv(abstractC38111ku, this._elementType, c38131kw, cls, this._valueHandler, this._typeHandler, abstractC38111kuArr, this._asStatic);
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
        this._elementType.A0R(sb);
        sb.append(">;");
        return sb;
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0U() {
        return super.A0U() || this._elementType.A0U();
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0X() {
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
        if (this._elementType != null && cls.getTypeParameters().length == 1) {
            sbA0k.append('<');
            AbstractC38111ku.A01(sbA0k, this._elementType);
        }
        return sbA0k.toString();
    }

    @Override // p000X.AbstractC38111ku
    /* renamed from: A0f */
    public C63872uv A0F() {
        if (this._asStatic) {
            return this;
        }
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63872uv(this._superClass, this._elementType.A0F(), c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, true);
    }

    @Override // p000X.AbstractC38111ku
    /* renamed from: A0g */
    public C63872uv A0L(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63872uv(this._superClass, this._elementType.A0N(obj), c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    /* renamed from: A0h */
    public C63872uv A0M(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63872uv(this._superClass, this._elementType.A0O(obj), c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    /* renamed from: A0i */
    public C63872uv A0N(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63872uv(this._superClass, this._elementType, c38131kw, cls, this._valueHandler, obj, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    /* renamed from: A0j */
    public C63872uv A0O(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C63872uv(this._superClass, this._elementType, c38131kw, cls, obj, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C63872uv c63872uv = (C63872uv) obj;
                if (this._class != c63872uv._class || !this._elementType.equals(c63872uv._elementType)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC38111ku
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[collection-like type; class ");
        sbA0k.append(this._class.getName());
        sbA0k.append(", contains ");
        sbA0k.append(this._elementType);
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
