package p000X;

/* renamed from: X.3us */
/* loaded from: classes3.dex */
public final class C83823us extends C63872uv {
    public static final long serialVersionUID = 1;

    @Override // p000X.C63872uv
    /* renamed from: A02 */
    public C83823us A0F() {
        if (this._asStatic) {
            return this;
        }
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83823us(this._superClass, this._elementType.A0F(), c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, true);
    }

    @Override // p000X.C63872uv
    /* renamed from: A03 */
    public C83823us A0L(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83823us(this._superClass, this._elementType.A0N(obj), c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63872uv
    /* renamed from: A04 */
    public C83823us A0M(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83823us(this._superClass, this._elementType.A0O(obj), c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63872uv, p000X.AbstractC38111ku
    public AbstractC38111ku A0I(AbstractC38111ku abstractC38111ku) {
        if (this._elementType == abstractC38111ku) {
            return this;
        }
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83823us(this._superClass, abstractC38111ku, c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63872uv, p000X.AbstractC38111ku
    public AbstractC38111ku A0J(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, AbstractC38111ku[] abstractC38111kuArr) {
        return new C83823us(abstractC38111ku, this._elementType, c38131kw, cls, this._valueHandler, this._typeHandler, abstractC38111kuArr, this._asStatic);
    }

    @Override // p000X.C63872uv, p000X.AbstractC38111ku
    public /* bridge */ /* synthetic */ AbstractC38111ku A0N(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83823us(this._superClass, this._elementType, c38131kw, cls, this._valueHandler, obj, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63872uv, p000X.AbstractC38111ku
    public /* bridge */ /* synthetic */ AbstractC38111ku A0O(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83823us(this._superClass, this._elementType, c38131kw, cls, obj, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63872uv
    /* renamed from: A0i */
    public /* bridge */ /* synthetic */ C63872uv A0N(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83823us(this._superClass, this._elementType, c38131kw, cls, this._valueHandler, obj, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63872uv
    /* renamed from: A0j */
    public /* bridge */ /* synthetic */ C63872uv A0O(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83823us(this._superClass, this._elementType, c38131kw, cls, obj, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63872uv, p000X.AbstractC38111ku
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[collection type; class ");
        sbA0k.append(this._class.getName());
        sbA0k.append(", contains ");
        sbA0k.append(this._elementType);
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
