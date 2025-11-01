package p000X;

/* loaded from: classes11.dex */
public final class TFx {
    public Integer A00;
    public Integer A01;
    public Long A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof TFx) {
                TFx tFx = (TFx) obj;
                Long l = this.A02;
                Long l2 = tFx.A02;
                if (l == null ? l2 == null : l.equals(l2)) {
                    String str = this.A04;
                    String str2 = tFx.A04;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 == null) {
                    }
                    String str3 = this.A03;
                    String str4 = tFx.A03;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 == null) {
                    }
                    Integer num = this.A00;
                    Integer num2 = tFx.A00;
                    if (num != null) {
                        if (!num.equals(num2)) {
                            return false;
                        }
                    } else if (num2 == null) {
                    }
                    Integer num3 = this.A01;
                    Integer num4 = tFx.A01;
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
        int iA0K = AbstractC56225RyY.A0K(this.A00, AbstractC56225RyY.A0L(this.A03, AbstractC56225RyY.A0L(this.A04, AbstractC56226RyZ.A0L(this.A02))));
        Integer num = this.A01;
        return num != null ? C18N.A07(num, iA0K * 31) : iA0K;
    }
}
