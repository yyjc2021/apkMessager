package p000X;

/* renamed from: X.TFm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58439TFm {
    public Long A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C58439TFm) {
                C58439TFm c58439TFm = (C58439TFm) obj;
                Long l = this.A00;
                Long l2 = c58439TFm.A00;
                if (l == null ? l2 == null : l.equals(l2)) {
                    String str = this.A02;
                    String str2 = c58439TFm.A02;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 == null) {
                    }
                    String str3 = this.A01;
                    String str4 = c58439TFm.A01;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 == null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0L = AbstractC56225RyY.A0L(this.A02, AbstractC56226RyZ.A0L(this.A00));
        String str = this.A01;
        return str != null ? AbstractC93734aB.A05(str, iA0L * 31) : iA0L;
    }
}
