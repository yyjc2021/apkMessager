package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.371, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass371 extends C38151ky {
    public static final long serialVersionUID = 1;
    public final AbstractC38111ku _iteratedType;

    @NeverInline
    public AnonymousClass371(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2, C38131kw c38131kw, Class cls, Object obj, Object obj2, AbstractC38111ku[] abstractC38111kuArr, boolean z) {
        super(abstractC38111ku, c38131kw, cls, obj, obj2, abstractC38111kuArr, AnonymousClass001.A00(abstractC38111ku2), z);
        this._iteratedType = abstractC38111ku2;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0B() {
        return this._iteratedType;
    }

    @Override // p000X.C38151ky, p000X.AbstractC38111ku
    public AbstractC38111ku A0J(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, AbstractC38111ku[] abstractC38111kuArr) {
        return new AnonymousClass371(abstractC38111ku, this._iteratedType, this._bindings, cls, this._valueHandler, this._typeHandler, abstractC38111kuArr, this._asStatic);
    }
}
