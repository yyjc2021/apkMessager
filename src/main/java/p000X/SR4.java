package p000X;

/* loaded from: classes11.dex */
public final class SR4 extends AbstractC57711Stl {
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC57711Stl) {
                Integer num = this.A00;
                SR4 sr4 = (SR4) ((AbstractC57711Stl) obj);
                Integer num2 = sr4.A00;
                if (num != null ? num.equals(num2) : num2 == null) {
                    String str = this.A09;
                    String str2 = sr4.A09;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.A05;
                        String str4 = sr4.A05;
                        if (str3 != null ? str3.equals(str4) : str4 == null) {
                            String str5 = this.A03;
                            String str6 = sr4.A03;
                            if (str5 != null ? str5.equals(str6) : str6 == null) {
                                String str7 = this.A0B;
                                String str8 = sr4.A0B;
                                if (str7 != null ? str7.equals(str8) : str8 == null) {
                                    String str9 = this.A0A;
                                    String str10 = sr4.A0A;
                                    if (str9 != null ? str9.equals(str10) : str10 == null) {
                                        String str11 = this.A07;
                                        String str12 = sr4.A07;
                                        if (str11 != null ? str11.equals(str12) : str12 == null) {
                                            String str13 = this.A04;
                                            String str14 = sr4.A04;
                                            if (str13 != null ? str13.equals(str14) : str14 == null) {
                                                String str15 = this.A06;
                                                String str16 = sr4.A06;
                                                if (str15 != null ? str15.equals(str16) : str16 == null) {
                                                    String str17 = this.A02;
                                                    String str18 = sr4.A02;
                                                    if (str17 != null ? str17.equals(str18) : str18 == null) {
                                                        String str19 = this.A08;
                                                        String str20 = sr4.A08;
                                                        if (str19 != null ? str19.equals(str20) : str20 == null) {
                                                            String str21 = this.A01;
                                                            String str22 = sr4.A01;
                                                            if (str21 == null) {
                                                                if (str22 == null) {
                                                                }
                                                            } else if (str21.equals(str22)) {
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((((1000003 ^ AnonymousClass001.A00(this.A00)) * 1000003) ^ C18P.A05(this.A09)) * 1000003) ^ C18P.A05(this.A05)) * 1000003) ^ C18P.A05(this.A03)) * 1000003) ^ C18P.A05(this.A0B)) * 1000003) ^ C18P.A05(this.A0A)) * 1000003) ^ C18P.A05(this.A07)) * 1000003) ^ C18P.A05(this.A04)) * 1000003) ^ C18P.A05(this.A06)) * 1000003) ^ C18P.A05(this.A02)) * 1000003) ^ C18P.A05(this.A08)) * 1000003) ^ AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AndroidClientInfo{sdkVersion=");
        sbA0k.append(this.A00);
        sbA0k.append(", model=");
        sbA0k.append(this.A09);
        sbA0k.append(", hardware=");
        sbA0k.append(this.A05);
        sbA0k.append(", device=");
        sbA0k.append(this.A03);
        sbA0k.append(", product=");
        sbA0k.append(this.A0B);
        sbA0k.append(", osBuild=");
        sbA0k.append(this.A0A);
        sbA0k.append(", manufacturer=");
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC44809L6o.A00(172));
        sbA0k.append(this.A04);
        sbA0k.append(", locale=");
        sbA0k.append(this.A06);
        sbA0k.append(", country=");
        sbA0k.append(this.A02);
        sbA0k.append(", mccMnc=");
        sbA0k.append(this.A08);
        sbA0k.append(", applicationBuild=");
        return AbstractC165647oU.A0b(this.A01, sbA0k);
    }
}
