package p000X;

/* renamed from: X.TFn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58440TFn {
    public Float A00;
    public Long A01;
    public String A02;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C58440TFn) {
                C58440TFn c58440TFn = (C58440TFn) obj;
                Long l = this.A01;
                Long l2 = c58440TFn.A01;
                if (l == null ? l2 == null : l.equals(l2)) {
                    String str = this.A02;
                    String str2 = c58440TFn.A02;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 == null) {
                    }
                    Float f = this.A00;
                    Float f2 = c58440TFn.A00;
                    if (f != null) {
                        if (!f.equals(f2)) {
                            return false;
                        }
                    } else if (f2 == null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0L = AbstractC56225RyY.A0L(this.A02, AbstractC56226RyZ.A0L(this.A01));
        Float f = this.A00;
        return f != null ? C18N.A07(f, iA0L * 31) : iA0L;
    }
}
