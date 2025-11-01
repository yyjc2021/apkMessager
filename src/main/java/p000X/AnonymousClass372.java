package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.372 */
/* loaded from: classes2.dex */
public final class AnonymousClass372 extends C38151ky {
    public static final long serialVersionUID = 1;

    @Deprecated
    public AbstractC38111ku _anchorType;
    public AbstractC38111ku _referencedType;

    @NeverInline
    public AnonymousClass372(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2, AbstractC38111ku abstractC38111ku3, C38131kw c38131kw, Class cls, Object obj, Object obj2, AbstractC38111ku[] abstractC38111kuArr, boolean z) {
        super(abstractC38111ku, c38131kw, cls, obj, obj2, abstractC38111kuArr, AnonymousClass001.A00(abstractC38111ku2), z);
        this._referencedType = abstractC38111ku2;
        this._anchorType = abstractC38111ku3 == null ? this : abstractC38111ku3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public static AnonymousClass372 A02(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2) {
        if (!(abstractC38111ku instanceof C4F1)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(abstractC38111ku, "Cannot upgrade from an instance of ", sbA0k);
            throw C18O.A0R(sbA0k);
        }
        AnonymousClass372 anonymousClass372 = new AnonymousClass372((C4F1) abstractC38111ku);
        anonymousClass372._referencedType = abstractC38111ku2;
        anonymousClass372._anchorType = anonymousClass372;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass372;
    }

    @Override // p000X.AbstractC38111ku, p000X.AnonymousClass490
    public /* bridge */ /* synthetic */ AnonymousClass490 A09() {
        return this._referencedType;
    }

    @Override // p000X.AnonymousClass490
    public boolean A0A() {
        return true;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0B() {
        return this._referencedType;
    }

    @Override // p000X.AbstractC38111ku
    /* renamed from: A0D */
    public AbstractC38111ku A09() {
        return this._referencedType;
    }

    @Override // p000X.C38151ky, p000X.AbstractC38111ku
    public AbstractC38111ku A0J(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, AbstractC38111ku[] abstractC38111kuArr) {
        return new AnonymousClass372(abstractC38111ku, this._referencedType, this._anchorType, this._bindings, cls, this._valueHandler, this._typeHandler, abstractC38111kuArr, this._asStatic);
    }

    @Override // p000X.C38151ky, p000X.AbstractC38111ku
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        AnonymousClass372 anonymousClass372 = (AnonymousClass372) obj;
        if (anonymousClass372._class == this._class) {
            return this._referencedType.equals(anonymousClass372._referencedType);
        }
        return false;
    }

    @Override // p000X.C38151ky, p000X.AbstractC38111ku
    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(40);
        sbA0l.append("[reference type, class ");
        sbA0l.append(A0e());
        sbA0l.append('<');
        sbA0l.append(this._referencedType);
        sbA0l.append('>');
        return C18P.A0p(sbA0l);
    }
}
