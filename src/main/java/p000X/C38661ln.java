package p000X;

import java.io.Serializable;

/* renamed from: X.1ln */
/* loaded from: classes2.dex */
public final class C38661ln implements Serializable {
    public static final C38661ln A00;
    public static final long serialVersionUID = 1;
    public final Class _contentFilter;
    public final EnumC38671lo _contentInclusion;
    public final Class _valueFilter;
    public final EnumC38671lo _valueInclusion;

    static {
        EnumC38671lo enumC38671lo = EnumC38671lo.USE_DEFAULTS;
        A00 = new C38661ln(enumC38671lo, enumC38671lo, null, null);
    }

    public C38661ln(EnumC38671lo enumC38671lo, EnumC38671lo enumC38671lo2, Class cls, Class cls2) {
        this._valueInclusion = enumC38671lo == null ? EnumC38671lo.USE_DEFAULTS : enumC38671lo;
        this._contentInclusion = enumC38671lo2 == null ? EnumC38671lo.USE_DEFAULTS : enumC38671lo2;
        this._valueFilter = cls == Void.class ? null : cls;
        this._contentFilter = cls2 == Void.class ? null : cls2;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C38661ln A00(C38661ln c38661ln) {
        if (c38661ln != null && c38661ln != A00) {
            EnumC38671lo enumC38671lo = c38661ln._valueInclusion;
            EnumC38671lo enumC38671lo2 = c38661ln._contentInclusion;
            Class cls = c38661ln._valueFilter;
            Class cls2 = c38661ln._contentFilter;
            EnumC38671lo enumC38671lo3 = this._valueInclusion;
            boolean z = true;
            if (enumC38671lo != enumC38671lo3) {
                boolean z2 = enumC38671lo != EnumC38671lo.USE_DEFAULTS;
                EnumC38671lo enumC38671lo4 = this._contentInclusion;
                if (enumC38671lo2 != enumC38671lo4) {
                    boolean z3 = enumC38671lo2 != EnumC38671lo.USE_DEFAULTS;
                    Class cls3 = this._valueFilter;
                    if (cls == cls3 && cls2 == cls3) {
                        z = false;
                    }
                    if (z2) {
                        return z3 ? new C38661ln(enumC38671lo, enumC38671lo2, cls, cls2) : new C38661ln(enumC38671lo, enumC38671lo4, cls, cls2);
                    }
                    if (z3) {
                        return new C38661ln(enumC38671lo3, enumC38671lo2, cls, cls2);
                    }
                    if (z) {
                        return new C38661ln(enumC38671lo3, enumC38671lo4, cls, cls2);
                    }
                }
            }
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C38661ln c38661ln = (C38661ln) obj;
                if (c38661ln._valueInclusion != this._valueInclusion || c38661ln._contentInclusion != this._contentInclusion || c38661ln._valueFilter != this._valueFilter || c38661ln._contentFilter != this._contentFilter) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this._contentInclusion, this._valueInclusion.hashCode() << 2);
    }

    public Object readResolve() {
        EnumC38671lo enumC38671lo = this._valueInclusion;
        EnumC38671lo enumC38671lo2 = EnumC38671lo.USE_DEFAULTS;
        return (enumC38671lo == enumC38671lo2 && this._contentInclusion == enumC38671lo2 && this._valueFilter == null && this._contentFilter == null) ? A00 : this;
    }

    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(80);
        sbA0l.append("JsonInclude.Value(value=");
        sbA0l.append(this._valueInclusion);
        sbA0l.append(",content=");
        sbA0l.append(this._contentInclusion);
        Class cls = this._valueFilter;
        if (cls != null) {
            C18P.A1G(cls, ",valueFilter=", sbA0l);
            sbA0l.append(".class");
        }
        Class cls2 = this._contentFilter;
        if (cls2 != null) {
            C18P.A1G(cls2, ",contentFilter=", sbA0l);
            sbA0l.append(".class");
        }
        return C18P.A0o(sbA0l);
    }
}
