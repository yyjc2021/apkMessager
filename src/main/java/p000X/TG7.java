package p000X;

/* loaded from: classes11.dex */
public final class TG7 {
    public Integer A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public Integer A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public Integer A0A;
    public Integer A0B;
    public Integer A0C;
    public Long A0D;
    public String A0E;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof TG7) {
                TG7 tg7 = (TG7) obj;
                Long l = this.A0D;
                Long l2 = tg7.A0D;
                if (l == null ? l2 == null : l.equals(l2)) {
                    String str = this.A0E;
                    String str2 = tg7.A0E;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 == null) {
                    }
                    Integer num = this.A04;
                    Integer num2 = tg7.A04;
                    if (num != null) {
                        if (!num.equals(num2)) {
                            return false;
                        }
                    } else if (num2 == null) {
                    }
                    Integer num3 = this.A05;
                    Integer num4 = tg7.A05;
                    if (num3 != null) {
                        if (!num3.equals(num4)) {
                            return false;
                        }
                    } else if (num4 == null) {
                    }
                    Integer num5 = this.A01;
                    Integer num6 = tg7.A01;
                    if (num5 != null) {
                        if (!num5.equals(num6)) {
                            return false;
                        }
                    } else if (num6 == null) {
                    }
                    Integer num7 = this.A02;
                    Integer num8 = tg7.A02;
                    if (num7 != null) {
                        if (!num7.equals(num8)) {
                            return false;
                        }
                    } else if (num8 == null) {
                    }
                    Integer num9 = this.A03;
                    Integer num10 = tg7.A03;
                    if (num9 != null) {
                        if (!num9.equals(num10)) {
                            return false;
                        }
                    } else if (num10 == null) {
                    }
                    Integer num11 = this.A0A;
                    Integer num12 = tg7.A0A;
                    if (num11 != null) {
                        if (!num11.equals(num12)) {
                            return false;
                        }
                    } else if (num12 == null) {
                    }
                    Integer num13 = this.A0B;
                    Integer num14 = tg7.A0B;
                    if (num13 != null) {
                        if (!num13.equals(num14)) {
                            return false;
                        }
                    } else if (num14 == null) {
                    }
                    Integer num15 = this.A0C;
                    Integer num16 = tg7.A0C;
                    if (num15 != null) {
                        if (!num15.equals(num16)) {
                            return false;
                        }
                    } else if (num16 == null) {
                    }
                    Integer num17 = this.A06;
                    Integer num18 = tg7.A06;
                    if (num17 != null) {
                        if (!num17.equals(num18)) {
                            return false;
                        }
                    } else if (num18 == null) {
                    }
                    Integer num19 = this.A07;
                    Integer num20 = tg7.A07;
                    if (num19 != null) {
                        if (!num19.equals(num20)) {
                            return false;
                        }
                    } else if (num20 == null) {
                    }
                    Integer num21 = this.A09;
                    Integer num22 = tg7.A09;
                    if (num21 != null) {
                        if (!num21.equals(num22)) {
                            return false;
                        }
                    } else if (num22 == null) {
                    }
                    Integer num23 = this.A08;
                    Integer num24 = tg7.A08;
                    if (num23 != null) {
                        if (!num23.equals(num24)) {
                            return false;
                        }
                    } else if (num24 == null) {
                    }
                    Integer num25 = this.A00;
                    Integer num26 = tg7.A00;
                    if (num25 != null) {
                        if (!num25.equals(num26)) {
                            return false;
                        }
                    } else if (num26 == null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0K = AbstractC56225RyY.A0K(this.A08, AbstractC56225RyY.A0K(this.A09, AbstractC56225RyY.A0K(this.A07, AbstractC56225RyY.A0K(this.A06, AbstractC56225RyY.A0K(this.A0C, AbstractC56225RyY.A0K(this.A0B, AbstractC56225RyY.A0K(this.A0A, AbstractC56225RyY.A0K(this.A03, AbstractC56225RyY.A0K(this.A02, AbstractC56225RyY.A0K(this.A01, AbstractC56225RyY.A0K(this.A05, AbstractC56225RyY.A0K(this.A04, AbstractC56225RyY.A0L(this.A0E, AbstractC56226RyZ.A0L(this.A0D))))))))))))));
        Integer num = this.A00;
        return num != null ? C18N.A07(num, iA0K * 31) : iA0K;
    }
}
