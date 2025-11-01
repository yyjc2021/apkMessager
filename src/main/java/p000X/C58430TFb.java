package p000X;

/* renamed from: X.TFb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58430TFb {
    public Long A00;
    public String A01;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C58430TFb) {
                C58430TFb c58430TFb = (C58430TFb) obj;
                Long l = this.A00;
                Long l2 = c58430TFb.A00;
                if (l == null ? l2 == null : l.equals(l2)) {
                    String str = this.A01;
                    String str2 = c58430TFb.A01;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 == null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0L = AbstractC56226RyZ.A0L(this.A00);
        String str = this.A01;
        return str != null ? AbstractC93734aB.A05(str, iA0L * 31) : iA0L;
    }
}
