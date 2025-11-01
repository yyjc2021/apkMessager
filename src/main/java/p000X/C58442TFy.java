package p000X;

/* renamed from: X.TFy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58442TFy {
    public Long A00;
    public Long A01;
    public Long A02;
    public Long A03;
    public Long A04;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C58442TFy) {
                C58442TFy c58442TFy = (C58442TFy) obj;
                Long l = this.A00;
                Long l2 = c58442TFy.A00;
                if (l == null ? l2 == null : l.equals(l2)) {
                    Long l3 = this.A01;
                    Long l4 = c58442TFy.A01;
                    if (l3 != null) {
                        if (!l3.equals(l4)) {
                            return false;
                        }
                    } else if (l4 == null) {
                    }
                    Long l5 = this.A02;
                    Long l6 = c58442TFy.A02;
                    if (l5 != null) {
                        if (!l5.equals(l6)) {
                            return false;
                        }
                    } else if (l6 == null) {
                    }
                    Long l7 = this.A03;
                    Long l8 = c58442TFy.A03;
                    if (l7 != null) {
                        if (!l7.equals(l8)) {
                            return false;
                        }
                    } else if (l8 == null) {
                    }
                    Long l9 = this.A04;
                    Long l10 = c58442TFy.A04;
                    if (l9 != null) {
                        if (!l9.equals(l10)) {
                            return false;
                        }
                    } else if (l10 == null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0K = AbstractC56225RyY.A0K(this.A03, AbstractC56225RyY.A0K(this.A02, AbstractC56225RyY.A0K(this.A01, AbstractC56226RyZ.A0L(this.A00))));
        Long l = this.A04;
        return l != null ? C18N.A07(l, iA0K * 31) : iA0K;
    }
}
