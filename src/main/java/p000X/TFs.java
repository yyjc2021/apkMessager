package p000X;

/* loaded from: classes11.dex */
public final class TFs {
    public Integer A00;
    public Integer A01;
    public Long A02;
    public Long A03;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof TFs) {
                TFs tFs = (TFs) obj;
                Long l = this.A03;
                Long l2 = tFs.A03;
                if (l == null ? l2 == null : l.equals(l2)) {
                    Integer num = this.A01;
                    Integer num2 = tFs.A01;
                    if (num != null) {
                        if (!num.equals(num2)) {
                            return false;
                        }
                    } else if (num2 == null) {
                    }
                    Integer num3 = this.A00;
                    Integer num4 = tFs.A00;
                    if (num3 != null) {
                        if (!num3.equals(num4)) {
                            return false;
                        }
                    } else if (num4 == null) {
                    }
                    Long l3 = this.A02;
                    Long l4 = tFs.A02;
                    if (l3 != null) {
                        if (!l3.equals(l4)) {
                            return false;
                        }
                    } else if (l4 == null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0K = AbstractC56225RyY.A0K(this.A00, AbstractC56225RyY.A0K(this.A01, AbstractC56226RyZ.A0L(this.A03)));
        Long l = this.A02;
        return l != null ? C18N.A07(l, iA0K * 31) : iA0K;
    }
}
