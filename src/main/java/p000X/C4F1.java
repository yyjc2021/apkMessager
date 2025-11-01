package p000X;

/* renamed from: X.4F1, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4F1 extends AbstractC38111ku implements C4L4 {
    public static final C38131kw A00 = C38131kw.A00;
    public static final long serialVersionUID = 1;
    public final C38131kw _bindings;
    public final AbstractC38111ku _superClass;
    public final AbstractC38111ku[] _superInterfaces;

    public C4F1(C4F1 c4f1) {
        super(c4f1);
        this._superClass = c4f1._superClass;
        this._superInterfaces = c4f1._superInterfaces;
        this._bindings = c4f1._bindings;
    }

    public static void A08(Class cls, StringBuilder sb, boolean z) {
        char c;
        if (!cls.isPrimitive()) {
            sb.append('L');
            String name = cls.getName();
            int length = name.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = name.charAt(i);
                if (cCharAt == '.') {
                    cCharAt = '/';
                }
                sb.append(cCharAt);
            }
            if (!z) {
                return;
            } else {
                c = ';';
            }
        } else if (cls == Boolean.TYPE) {
            c = 'Z';
        } else if (cls == Byte.TYPE) {
            c = 'B';
        } else if (cls == Short.TYPE) {
            c = 'S';
        } else if (cls == Character.TYPE) {
            c = 'C';
        } else if (cls == Integer.TYPE) {
            c = 'I';
        } else if (cls == Long.TYPE) {
            c = 'J';
        } else if (cls == Float.TYPE) {
            c = 'F';
        } else if (cls == Double.TYPE) {
            c = 'D';
        } else {
            if (cls != Void.TYPE) {
                throw C18O.A0W("Unrecognized primitive type: ", cls.getName());
            }
            c = 'V';
        }
        sb.append(c);
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0E() {
        if (!(this instanceof C83683uZ)) {
            return this._superClass;
        }
        C83683uZ c83683uZ = (C83683uZ) this;
        AbstractC38111ku abstractC38111ku = c83683uZ._referencedType;
        return abstractC38111ku != null ? abstractC38111ku.A0E() : c83683uZ._superClass;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0G(int i) {
        C38131kw c38131kw = this._bindings;
        if (i < 0) {
            return null;
        }
        AbstractC38111ku[] abstractC38111kuArr = c38131kw._types;
        if (i >= abstractC38111kuArr.length) {
            return null;
        }
        AbstractC38111ku abstractC38111ku = abstractC38111kuArr[i];
        return abstractC38111ku == null ? C38101kt.A05 : abstractC38111ku;
    }

    @Override // p000X.AbstractC38111ku
    public final AbstractC38111ku A0K(Class cls) {
        AbstractC38111ku abstractC38111kuA0K;
        AbstractC38111ku[] abstractC38111kuArr;
        if (cls == this._class) {
            return this;
        }
        if (cls.isInterface() && (abstractC38111kuArr = this._superInterfaces) != null) {
            int length = abstractC38111kuArr.length;
            for (int i = 0; i < length; i++) {
                AbstractC38111ku abstractC38111kuA0K2 = this._superInterfaces[i].A0K(cls);
                if (abstractC38111kuA0K2 != null) {
                    return abstractC38111kuA0K2;
                }
            }
        }
        AbstractC38111ku abstractC38111ku = this._superClass;
        if (abstractC38111ku == null || (abstractC38111kuA0K = abstractC38111ku.A0K(cls)) == null) {
            return null;
        }
        return abstractC38111kuA0K;
    }

    @Override // p000X.AbstractC38111ku
    public C38131kw A0P() {
        return this._bindings;
    }

    public String A0e() {
        return this._class.getName();
    }

    @Override // p000X.C4L4
    public void Cvg(C4MK c4mk, AbstractC90784Lo abstractC90784Lo) {
        c4mk.A1A(A0e());
    }

    @Override // p000X.C4L4
    public void Cvi(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc) {
        EnumC39391nP enumC39391nP = EnumC39391nP.A0C;
        C4UL c4ul = new C4UL();
        c4ul.A03 = this;
        c4ul.A04 = null;
        c4ul.A00 = enumC39391nP;
        abstractC111145Jc.A01(c4mk, c4ul);
        Cvg(c4mk, abstractC90784Lo);
        abstractC111145Jc.A02(c4mk, c4ul);
    }

    public C4F1(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, Object obj, Object obj2, AbstractC38111ku[] abstractC38111kuArr, int i, boolean z) {
        super(cls, obj, obj2, i, z);
        this._bindings = c38131kw == null ? A00 : c38131kw;
        this._superClass = abstractC38111ku;
        this._superInterfaces = abstractC38111kuArr;
    }
}
