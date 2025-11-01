package p000X;

/* loaded from: classes9.dex */
public final class MYC {
    public int A00;
    public long A01;
    public Double A02;
    public Double A03;
    public Double A04;
    public Double A05;
    public String A06;
    public String A07;
    public String A08;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (r0 != null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                MYC myc = (MYC) obj;
                if (this.A01 == myc.A01 && this.A06.equals(myc.A06)) {
                    String str = this.A07;
                    String str2 = myc.A07;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    }
                    String str3 = this.A08;
                    String str4 = myc.A08;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (!str3.equals(str4)) {
                        return false;
                    }
                    Double d = this.A05;
                    Double d2 = myc.A05;
                    if (d == null) {
                        if (d2 != null) {
                            return false;
                        }
                    } else if (!d.equals(d2)) {
                        return false;
                    }
                    Double d3 = this.A03;
                    Double d4 = myc.A03;
                    if (d3 == null) {
                        if (d4 != null) {
                            return false;
                        }
                    } else if (!d3.equals(d4)) {
                        return false;
                    }
                    Double d5 = this.A02;
                    Double d6 = myc.A02;
                    if (d5 == null) {
                        if (d6 != null) {
                            return false;
                        }
                    } else if (!d5.equals(d6)) {
                        return false;
                    }
                    Double d7 = this.A04;
                    Double d8 = myc.A04;
                    if (d7 == null) {
                        if (d8 != null) {
                            return false;
                        }
                    } else if (!d7.equals(d8)) {
                        return false;
                    }
                    if (this.A00 != myc.A00) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
