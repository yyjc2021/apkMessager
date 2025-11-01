package p000X;

import com.facebook.acra.util.JavaProcFileReader;
import com.google.common.collect.ImmutableMap;
import java.lang.reflect.TypeVariable;

/* renamed from: X.3uR */
/* loaded from: classes3.dex */
public final class C83603uR extends C63862uu {
    public static final long serialVersionUID = 1;

    @Override // p000X.C63862uu
    /* renamed from: A02 */
    public C83603uR A0F() {
        if (this._asStatic) {
            return this;
        }
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83603uR(this._superClass, this._keyType.A0F(), this._valueType.A0F(), c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, true);
    }

    @Deprecated
    public static C83603uR A03(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2) {
        TypeVariable[] typeParameters = ImmutableMap.class.getTypeParameters();
        return new C83603uR(ImmutableMap.class.getSuperclass() == null ? null : C38101kt.A05, abstractC38111ku, abstractC38111ku2, (typeParameters == null || typeParameters.length != 2) ? C38131kw.A00 : C38131kw.A00(abstractC38111ku, abstractC38111ku2, ImmutableMap.class), ImmutableMap.class, null, null, null, false);
    }

    @Override // p000X.C63862uu
    /* renamed from: A04 */
    public C83603uR A0L(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83603uR(this._superClass, this._keyType, this._valueType.A0N(obj), c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63862uu
    /* renamed from: A05 */
    public C83603uR A0M(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83603uR(this._superClass, this._keyType, this._valueType.A0O(obj), c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63862uu
    /* renamed from: A06 */
    public C83603uR A0N(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83603uR(this._superClass, this._keyType, this._valueType, c38131kw, cls, this._valueHandler, obj, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63862uu
    /* renamed from: A07 */
    public C83603uR A0O(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83603uR(this._superClass, this._keyType, this._valueType, c38131kw, cls, obj, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63862uu, p000X.AbstractC38111ku
    public AbstractC38111ku A0I(AbstractC38111ku abstractC38111ku) {
        if (this._valueType == abstractC38111ku) {
            return this;
        }
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83603uR(this._superClass, this._keyType, abstractC38111ku, c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63862uu, p000X.AbstractC38111ku
    public AbstractC38111ku A0J(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, AbstractC38111ku[] abstractC38111kuArr) {
        return new C83603uR(abstractC38111ku, this._keyType, this._valueType, c38131kw, cls, this._valueHandler, this._typeHandler, abstractC38111kuArr, this._asStatic);
    }

    @Override // p000X.C63862uu
    public /* bridge */ /* synthetic */ C63862uu A0g(AbstractC38111ku abstractC38111ku) {
        if (abstractC38111ku == this._keyType) {
            return this;
        }
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83603uR(this._superClass, abstractC38111ku, this._valueType, c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63862uu
    public /* bridge */ /* synthetic */ C63862uu A0j(Object obj) {
        Class cls = this._class;
        C38131kw c38131kw = this._bindings;
        return new C83603uR(this._superClass, this._keyType.A0O(obj), this._valueType, c38131kw, cls, this._valueHandler, this._typeHandler, this._superInterfaces, this._asStatic);
    }

    @Override // p000X.C63862uu, p000X.AbstractC38111ku
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[map type; class ");
        sb.append(this._class.getName());
        sb.append(", ");
        sb.append(this._keyType);
        sb.append(JavaProcFileReader.LS_SYMLINK_ARROW);
        sb.append(this._valueType);
        sb.append("]");
        return sb.toString();
    }
}
