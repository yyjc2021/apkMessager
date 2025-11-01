package p000X;

import java.io.Serializable;

/* renamed from: X.1lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38681lp implements Serializable {
    public static final C38681lp A00;
    public static final long serialVersionUID = 1;
    public final EnumC38691lq _contentNulls;
    public final EnumC38691lq _nulls;

    static {
        EnumC38691lq enumC38691lq = EnumC38691lq.DEFAULT;
        A00 = new C38681lp(enumC38691lq, enumC38691lq);
    }

    public C38681lp(EnumC38691lq enumC38691lq, EnumC38691lq enumC38691lq2) {
        this._nulls = enumC38691lq;
        this._contentNulls = enumC38691lq2;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C38681lp c38681lp = (C38681lp) obj;
                if (c38681lp._nulls != this._nulls || c38681lp._contentNulls != this._contentNulls) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this._nulls.ordinal() + (this._contentNulls.ordinal() << 2);
    }

    public Object readResolve() {
        EnumC38691lq enumC38691lq = this._nulls;
        EnumC38691lq enumC38691lq2 = this._contentNulls;
        EnumC38691lq enumC38691lq3 = EnumC38691lq.DEFAULT;
        return (enumC38691lq == enumC38691lq3 && enumC38691lq2 == enumC38691lq3) ? A00 : this;
    }

    public String toString() {
        return String.format("JsonSetter.Value(valueNulls=%s,contentNulls=%s)", this._nulls, this._contentNulls);
    }
}
