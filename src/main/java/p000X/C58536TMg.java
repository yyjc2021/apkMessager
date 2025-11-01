package p000X;

/* renamed from: X.TMg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58536TMg {
    public Integer A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public Long A05;
    public Long A06;
    public String A07;
    public String A08;
    public String A09;

    public C58536TMg(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Long l, Long l2, String str, String str2, String str3) {
        this.A01 = num;
        this.A06 = l;
        this.A03 = num2;
        this.A04 = num3;
        this.A02 = num4;
        this.A00 = num5;
        this.A07 = str;
        this.A08 = str2;
        this.A09 = str3;
        this.A05 = l2;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C58536TMg) {
                C58536TMg c58536TMg = (C58536TMg) obj;
                Integer num = this.A01;
                Integer num2 = c58536TMg.A01;
                if (num == null ? num2 == null : num.equals(num2)) {
                    Long l = this.A06;
                    Long l2 = c58536TMg.A06;
                    if (l != null) {
                        if (!l.equals(l2)) {
                            return false;
                        }
                    } else if (l2 == null) {
                    }
                    Integer num3 = this.A03;
                    Integer num4 = c58536TMg.A03;
                    if (num3 != null) {
                        if (!num3.equals(num4)) {
                            return false;
                        }
                    } else if (num4 == null) {
                    }
                    Integer num5 = this.A04;
                    Integer num6 = c58536TMg.A04;
                    if (num5 != null) {
                        if (!num5.equals(num6)) {
                            return false;
                        }
                    } else if (num6 == null) {
                    }
                    Integer num7 = this.A02;
                    Integer num8 = c58536TMg.A02;
                    if (num7 != null) {
                        if (!num7.equals(num8)) {
                            return false;
                        }
                    } else if (num8 == null) {
                    }
                    Integer num9 = this.A00;
                    Integer num10 = c58536TMg.A00;
                    if (num9 != null) {
                        if (!num9.equals(num10)) {
                            return false;
                        }
                    } else if (num10 == null) {
                    }
                    String str = this.A07;
                    String str2 = c58536TMg.A07;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 == null) {
                    }
                    String str3 = this.A08;
                    String str4 = c58536TMg.A08;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 == null) {
                    }
                    String str5 = this.A09;
                    String str6 = c58536TMg.A09;
                    if (str5 != null) {
                        if (!str5.equals(str6)) {
                            return false;
                        }
                    } else if (str6 == null) {
                    }
                    Long l3 = this.A05;
                    Long l4 = c58536TMg.A05;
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
        int iA0L = AbstractC56225RyY.A0L(this.A09, AbstractC56225RyY.A0L(this.A08, AbstractC56225RyY.A0L(this.A07, AbstractC56225RyY.A0K(this.A00, AbstractC56225RyY.A0K(this.A02, AbstractC56225RyY.A0K(this.A04, AbstractC56225RyY.A0K(this.A03, AbstractC56225RyY.A0K(this.A06, AbstractC56226RyZ.A0L(this.A01)))))))));
        Long l = this.A05;
        return l != null ? C18N.A07(l, iA0L * 31) : iA0L;
    }

    public C58536TMg() {
    }
}
