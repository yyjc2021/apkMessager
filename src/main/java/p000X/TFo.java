package p000X;

/* loaded from: classes11.dex */
public final class TFo {
    public Integer A00;
    public Integer A01;
    public Long A02;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof TFo) {
                TFo tFo = (TFo) obj;
                Long l = this.A02;
                Long l2 = tFo.A02;
                if (l == null ? l2 == null : l.equals(l2)) {
                    Integer num = this.A01;
                    Integer num2 = tFo.A01;
                    if (num != null) {
                        if (!num.equals(num2)) {
                            return false;
                        }
                    } else if (num2 == null) {
                    }
                    Integer num3 = this.A00;
                    Integer num4 = tFo.A00;
                    if (num3 != null) {
                        if (!num3.equals(num4)) {
                            return false;
                        }
                    } else if (num4 == null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0K = AbstractC56225RyY.A0K(this.A01, AbstractC56226RyZ.A0L(this.A02));
        Integer num = this.A00;
        return num != null ? C18N.A07(num, iA0K * 31) : iA0K;
    }
}
