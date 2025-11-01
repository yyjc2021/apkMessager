package p000X;

import java.util.Collection;
import java.util.Map;

/* renamed from: X.1ky */
/* loaded from: classes2.dex */
public class C38151ky extends C4F1 {
    public static final long serialVersionUID = 1;

    public C38151ky(Class cls) {
        this(null, C38131kw.A00, cls, null, null, null, false);
    }

    public static C38151ky A02(C38131kw c38131kw, Class cls) {
        if (cls == null) {
            return null;
        }
        return cls == Object.class ? C38101kt.A05 : new C38151ky(A02(c38131kw, cls.getSuperclass()), c38131kw, cls, null, null, null, false);
    }

    @Deprecated
    public static C38151ky A03(Class cls) {
        if (Map.class.isAssignableFrom(cls)) {
            throw C18O.A0S("Cannot construct SimpleType for a Map (class: ", cls.getName(), ")");
        }
        if (Collection.class.isAssignableFrom(cls)) {
            throw C18O.A0S("Cannot construct SimpleType for a Collection (class: ", cls.getName(), ")");
        }
        if (cls.isArray()) {
            throw C18O.A0S("Cannot construct SimpleType for an array (class: ", cls.getName(), ")");
        }
        C38131kw c38131kw = C38131kw.A00;
        return new C38151ky(A02(c38131kw, cls.getSuperclass()), c38131kw, cls, null, null, null, false);
    }

    @Override // p000X.AbstractC38111ku
    public /* bridge */ /* synthetic */ AbstractC38111ku A0F() {
        if (this instanceof AnonymousClass372) {
            AnonymousClass372 anonymousClass372 = (AnonymousClass372) this;
            if (anonymousClass372._asStatic) {
                return anonymousClass372;
            }
            Class cls = anonymousClass372._class;
            C38131kw c38131kw = anonymousClass372._bindings;
            return new AnonymousClass372(anonymousClass372._superClass, anonymousClass372._referencedType.A0F(), anonymousClass372._anchorType, c38131kw, cls, anonymousClass372._valueHandler, anonymousClass372._typeHandler, anonymousClass372._superInterfaces, true);
        }
        if (!(this instanceof AnonymousClass371)) {
            if (this._asStatic) {
                return this;
            }
            Class cls2 = this._class;
            C38131kw c38131kw2 = this._bindings;
            return new C38151ky(this._superClass, c38131kw2, cls2, this._valueHandler, this._typeHandler, this._superInterfaces, true);
        }
        AnonymousClass371 anonymousClass371 = (AnonymousClass371) this;
        if (anonymousClass371._asStatic) {
            return anonymousClass371;
        }
        Class cls3 = anonymousClass371._class;
        C38131kw c38131kw3 = anonymousClass371._bindings;
        return new AnonymousClass371(anonymousClass371._superClass, anonymousClass371._iteratedType.A0F(), c38131kw3, cls3, anonymousClass371._valueHandler, anonymousClass371._typeHandler, anonymousClass371._superInterfaces, true);
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0I(AbstractC38111ku abstractC38111ku) {
        if (this instanceof AnonymousClass372) {
            AnonymousClass372 anonymousClass372 = (AnonymousClass372) this;
            if (anonymousClass372._referencedType == abstractC38111ku) {
                return anonymousClass372;
            }
            Class cls = anonymousClass372._class;
            C38131kw c38131kw = anonymousClass372._bindings;
            return new AnonymousClass372(anonymousClass372._superClass, abstractC38111ku, anonymousClass372._anchorType, c38131kw, cls, anonymousClass372._valueHandler, anonymousClass372._typeHandler, anonymousClass372._superInterfaces, anonymousClass372._asStatic);
        }
        if (!(this instanceof AnonymousClass371)) {
            throw AnonymousClass001.A0L("Simple types have no content types; cannot call withContentType()");
        }
        AnonymousClass371 anonymousClass371 = (AnonymousClass371) this;
        if (anonymousClass371._iteratedType == abstractC38111ku) {
            return anonymousClass371;
        }
        Class cls2 = anonymousClass371._class;
        C38131kw c38131kw2 = anonymousClass371._bindings;
        return new AnonymousClass371(anonymousClass371._superClass, abstractC38111ku, c38131kw2, cls2, anonymousClass371._valueHandler, anonymousClass371._typeHandler, anonymousClass371._superInterfaces, anonymousClass371._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0J(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, AbstractC38111ku[] abstractC38111kuArr) {
        return null;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0L(Object obj) {
        if (this instanceof AnonymousClass372) {
            AnonymousClass372 anonymousClass372 = (AnonymousClass372) this;
            AbstractC38111ku abstractC38111ku = anonymousClass372._referencedType;
            if (obj == abstractC38111ku._typeHandler) {
                return anonymousClass372;
            }
            Class cls = anonymousClass372._class;
            C38131kw c38131kw = anonymousClass372._bindings;
            return new AnonymousClass372(anonymousClass372._superClass, abstractC38111ku.A0N(obj), anonymousClass372._anchorType, c38131kw, cls, anonymousClass372._valueHandler, anonymousClass372._typeHandler, anonymousClass372._superInterfaces, anonymousClass372._asStatic);
        }
        if (!(this instanceof AnonymousClass371)) {
            throw AnonymousClass001.A0L("Simple types have no content types; cannot call withContenTypeHandler()");
        }
        AnonymousClass371 anonymousClass371 = (AnonymousClass371) this;
        AbstractC38111ku abstractC38111ku2 = anonymousClass371._iteratedType;
        if (obj == abstractC38111ku2._typeHandler) {
            return anonymousClass371;
        }
        Class cls2 = anonymousClass371._class;
        C38131kw c38131kw2 = anonymousClass371._bindings;
        return new AnonymousClass371(anonymousClass371._superClass, abstractC38111ku2.A0N(obj), c38131kw2, cls2, anonymousClass371._valueHandler, anonymousClass371._typeHandler, anonymousClass371._superInterfaces, anonymousClass371._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public /* bridge */ /* synthetic */ AbstractC38111ku A0M(Object obj) {
        if (this instanceof AnonymousClass372) {
            AnonymousClass372 anonymousClass372 = (AnonymousClass372) this;
            AbstractC38111ku abstractC38111ku = anonymousClass372._referencedType;
            if (obj == abstractC38111ku._valueHandler) {
                return anonymousClass372;
            }
            Class cls = anonymousClass372._class;
            C38131kw c38131kw = anonymousClass372._bindings;
            return new AnonymousClass372(anonymousClass372._superClass, abstractC38111ku.A0O(obj), anonymousClass372._anchorType, c38131kw, cls, anonymousClass372._valueHandler, anonymousClass372._typeHandler, anonymousClass372._superInterfaces, anonymousClass372._asStatic);
        }
        if (!(this instanceof AnonymousClass371)) {
            throw AnonymousClass001.A0L("Simple types have no content types; cannot call withContenValueHandler()");
        }
        AnonymousClass371 anonymousClass371 = (AnonymousClass371) this;
        AbstractC38111ku abstractC38111ku2 = anonymousClass371._iteratedType;
        if (obj == abstractC38111ku2._valueHandler) {
            return anonymousClass371;
        }
        Class cls2 = anonymousClass371._class;
        C38131kw c38131kw2 = anonymousClass371._bindings;
        return new AnonymousClass371(anonymousClass371._superClass, abstractC38111ku2.A0O(obj), c38131kw2, cls2, anonymousClass371._valueHandler, anonymousClass371._typeHandler, anonymousClass371._superInterfaces, anonymousClass371._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public /* bridge */ /* synthetic */ AbstractC38111ku A0N(Object obj) {
        if (this instanceof AnonymousClass372) {
            AnonymousClass372 anonymousClass372 = (AnonymousClass372) this;
            if (obj == anonymousClass372._typeHandler) {
                return anonymousClass372;
            }
            Class cls = anonymousClass372._class;
            C38131kw c38131kw = anonymousClass372._bindings;
            return new AnonymousClass372(anonymousClass372._superClass, anonymousClass372._referencedType, anonymousClass372._anchorType, c38131kw, cls, anonymousClass372._valueHandler, obj, anonymousClass372._superInterfaces, anonymousClass372._asStatic);
        }
        if (!(this instanceof AnonymousClass371)) {
            if (this._typeHandler == obj) {
                return this;
            }
            Class cls2 = this._class;
            C38131kw c38131kw2 = this._bindings;
            return new C38151ky(this._superClass, c38131kw2, cls2, this._valueHandler, obj, this._superInterfaces, this._asStatic);
        }
        AnonymousClass371 anonymousClass371 = (AnonymousClass371) this;
        if (obj == anonymousClass371._typeHandler) {
            return anonymousClass371;
        }
        Class cls3 = anonymousClass371._class;
        C38131kw c38131kw3 = anonymousClass371._bindings;
        return new AnonymousClass371(anonymousClass371._superClass, anonymousClass371._iteratedType, c38131kw3, cls3, anonymousClass371._valueHandler, obj, anonymousClass371._superInterfaces, anonymousClass371._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public /* bridge */ /* synthetic */ AbstractC38111ku A0O(Object obj) {
        if (this instanceof AnonymousClass372) {
            AnonymousClass372 anonymousClass372 = (AnonymousClass372) this;
            if (obj == anonymousClass372._valueHandler) {
                return anonymousClass372;
            }
            Class cls = anonymousClass372._class;
            C38131kw c38131kw = anonymousClass372._bindings;
            return new AnonymousClass372(anonymousClass372._superClass, anonymousClass372._referencedType, anonymousClass372._anchorType, c38131kw, cls, obj, anonymousClass372._typeHandler, anonymousClass372._superInterfaces, anonymousClass372._asStatic);
        }
        if (!(this instanceof AnonymousClass371)) {
            if (obj == this._valueHandler) {
                return this;
            }
            Class cls2 = this._class;
            C38131kw c38131kw2 = this._bindings;
            return new C38151ky(this._superClass, c38131kw2, cls2, obj, this._typeHandler, this._superInterfaces, this._asStatic);
        }
        AnonymousClass371 anonymousClass371 = (AnonymousClass371) this;
        if (obj == anonymousClass371._valueHandler) {
            return anonymousClass371;
        }
        Class cls3 = anonymousClass371._class;
        C38131kw c38131kw3 = anonymousClass371._bindings;
        return new AnonymousClass371(anonymousClass371._superClass, anonymousClass371._iteratedType, c38131kw3, cls3, obj, anonymousClass371._typeHandler, anonymousClass371._superInterfaces, anonymousClass371._asStatic);
    }

    @Override // p000X.AbstractC38111ku
    public StringBuilder A0Q(StringBuilder sb) {
        C4F1.A08(this._class, sb, true);
        return sb;
    }

    @Override // p000X.AbstractC38111ku
    public StringBuilder A0R(StringBuilder sb) {
        AbstractC38111ku abstractC38111ku;
        if (this instanceof AnonymousClass372) {
            AnonymousClass372 anonymousClass372 = (AnonymousClass372) this;
            C4F1.A08(anonymousClass372._class, sb, false);
            sb.append('<');
            abstractC38111ku = anonymousClass372._referencedType;
        } else {
            if (!(this instanceof AnonymousClass371)) {
                int i = 0;
                C4F1.A08(this._class, sb, false);
                int length = this._bindings._types.length;
                if (length > 0) {
                    sb.append('<');
                    do {
                        sb = A0G(i).A0R(sb);
                        i++;
                    } while (i < length);
                    sb.append('>');
                }
                sb.append(';');
                return sb;
            }
            AnonymousClass371 anonymousClass371 = (AnonymousClass371) this;
            C4F1.A08(anonymousClass371._class, sb, false);
            sb.append('<');
            abstractC38111ku = anonymousClass371._iteratedType;
        }
        StringBuilder sbA0R = abstractC38111ku.A0R(sb);
        sbA0R.append(">;");
        return sbA0R;
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0S() {
        return (this instanceof AnonymousClass372) || (this instanceof AnonymousClass371);
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0c() {
        return false;
    }

    @Override // p000X.C4F1
    public String A0e() {
        StringBuilder sb;
        if (this instanceof AnonymousClass372) {
            AnonymousClass372 anonymousClass372 = (AnonymousClass372) this;
            sb = new StringBuilder();
            Class cls = anonymousClass372._class;
            sb.append(cls.getName());
            if (anonymousClass372._referencedType != null && cls.getTypeParameters().length == 1) {
                sb.append('<');
                AbstractC38111ku.A01(sb, anonymousClass372._referencedType);
            }
        } else if (this instanceof AnonymousClass371) {
            AnonymousClass371 anonymousClass371 = (AnonymousClass371) this;
            sb = new StringBuilder();
            Class cls2 = anonymousClass371._class;
            sb.append(cls2.getName());
            if (anonymousClass371._iteratedType != null && cls2.getTypeParameters().length == 1) {
                sb.append('<');
                AbstractC38111ku.A01(sb, anonymousClass371._iteratedType);
            }
        } else {
            sb = new StringBuilder();
            Class cls3 = this._class;
            sb.append(cls3.getName());
            int length = this._bindings._types.length;
            if (length > 0 && cls3.getTypeParameters().length == length) {
                sb.append('<');
                int i = 0;
                do {
                    AbstractC38111ku abstractC38111kuA0G = A0G(i);
                    if (i > 0) {
                        sb.append(',');
                    }
                    sb.append(((C4F1) abstractC38111kuA0G).A0e());
                    i++;
                } while (i < length);
                sb.append('>');
            }
        }
        return sb.toString();
    }

    @Override // p000X.AbstractC38111ku
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C4F1 c4f1 = (C4F1) obj;
        if (c4f1._class == this._class) {
            return this._bindings.equals(c4f1._bindings);
        }
        return false;
    }

    @Override // p000X.AbstractC38111ku
    public String toString() {
        StringBuilder sb = new StringBuilder(40);
        sb.append("[simple type, class ");
        sb.append(A0e());
        sb.append(']');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C38151ky(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, Object obj, Object obj2, AbstractC38111ku[] abstractC38111kuArr, boolean z) {
        C38131kw c38131kw2;
        if (c38131kw == null) {
            c38131kw2 = C38131kw.A00;
        } else {
            c38131kw2 = c38131kw;
        }
        super(abstractC38111ku, c38131kw, cls, obj, obj2, abstractC38111kuArr, c38131kw2.hashCode(), z);
    }
}
