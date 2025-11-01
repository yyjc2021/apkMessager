package p000X;

/* loaded from: classes11.dex */
public final class TG5 {
    public Boolean A00;
    public Integer A01;
    public Integer A02;
    public Long A03;
    public Long A04;
    public Long A05;
    public Long A06;
    public Long A07;
    public Long A08;
    public String A09;
    public String A0A;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof TG5) {
                TG5 tg5 = (TG5) obj;
                Integer num = this.A02;
                Integer num2 = tg5.A02;
                if (num == null ? num2 == null : num.equals(num2)) {
                    String str = this.A09;
                    String str2 = tg5.A09;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 == null) {
                    }
                    Long l = this.A08;
                    Long l2 = tg5.A08;
                    if (l != null) {
                        if (!l.equals(l2)) {
                            return false;
                        }
                    } else if (l2 == null) {
                    }
                    Long l3 = this.A04;
                    Long l4 = tg5.A04;
                    if (l3 != null) {
                        if (!l3.equals(l4)) {
                            return false;
                        }
                    } else if (l4 == null) {
                    }
                    Long l5 = this.A06;
                    Long l6 = tg5.A06;
                    if (l5 != null) {
                        if (!l5.equals(l6)) {
                            return false;
                        }
                    } else if (l6 == null) {
                    }
                    Long l7 = this.A07;
                    Long l8 = tg5.A07;
                    if (l7 != null) {
                        if (!l7.equals(l8)) {
                            return false;
                        }
                    } else if (l8 == null) {
                    }
                    Long l9 = this.A05;
                    Long l10 = tg5.A05;
                    if (l9 != null) {
                        if (!l9.equals(l10)) {
                            return false;
                        }
                    } else if (l10 == null) {
                    }
                    Integer num3 = this.A01;
                    Integer num4 = tg5.A01;
                    if (num3 != null) {
                        if (!num3.equals(num4)) {
                            return false;
                        }
                    } else if (num4 == null) {
                    }
                    Long l11 = this.A03;
                    Long l12 = tg5.A03;
                    if (l11 != null) {
                        if (!l11.equals(l12)) {
                            return false;
                        }
                    } else if (l12 == null) {
                    }
                    Boolean bool = this.A00;
                    Boolean bool2 = tg5.A00;
                    if (bool != null) {
                        if (!bool.equals(bool2)) {
                            return false;
                        }
                    } else if (bool2 == null) {
                    }
                    String str3 = this.A0A;
                    String str4 = tg5.A0A;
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
        int iA0K = AbstractC56225RyY.A0K(this.A00, AbstractC56225RyY.A0K(this.A03, AbstractC56225RyY.A0K(this.A01, AbstractC56225RyY.A0K(this.A05, AbstractC56225RyY.A0K(this.A07, AbstractC56225RyY.A0K(this.A06, AbstractC56225RyY.A0K(this.A04, AbstractC56225RyY.A0K(this.A08, AbstractC56225RyY.A0L(this.A09, AbstractC56226RyZ.A0L(this.A02))))))))));
        String str = this.A0A;
        return str != null ? AbstractC93734aB.A05(str, iA0K * 31) : iA0K;
    }
}
