package p000X;

import java.util.Arrays;

/* renamed from: X.5Hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110805Hn {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04 = false;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C110805Hn c110805Hn = (C110805Hn) obj;
                if (this.A04 == c110805Hn.A04) {
                    String str = this.A03;
                    String str2 = c110805Hn.A03;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.A00;
                        String str4 = c110805Hn.A00;
                        if (str3 != null ? str3.equals(str4) : str4 == null) {
                            String str5 = this.A01;
                            String str6 = c110805Hn.A01;
                            if (str5 != null ? str5.equals(str6) : str6 == null) {
                                String str7 = this.A02;
                                String str8 = c110805Hn.A02;
                                if (str7 == null) {
                                    if (str8 == null) {
                                    }
                                } else if (str7.equals(str8)) {
                                    return true;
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
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A04), this.A03, this.A00, this.A01, this.A02});
    }
}
