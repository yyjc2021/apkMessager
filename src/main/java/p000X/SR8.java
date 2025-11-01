package p000X;

import java.util.List;

/* loaded from: classes11.dex */
public final class SR8 extends AbstractC57715Stp {
    public long A00;
    public long A01;
    public AbstractC57713Stn A02;
    public SUX A03;
    public Integer A04;
    public String A05;
    public List A06;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC57715Stp) {
                SR8 sr8 = (SR8) ((AbstractC57715Stp) obj);
                if (this.A00 == sr8.A00 && this.A01 == sr8.A01) {
                    AbstractC57713Stn abstractC57713Stn = this.A02;
                    AbstractC57713Stn abstractC57713Stn2 = sr8.A02;
                    if (abstractC57713Stn != null ? abstractC57713Stn.equals(abstractC57713Stn2) : abstractC57713Stn2 == null) {
                        Integer num = this.A04;
                        Integer num2 = sr8.A04;
                        if (num != null ? num.equals(num2) : num2 == null) {
                            String str = this.A05;
                            String str2 = sr8.A05;
                            if (str != null ? str.equals(str2) : str2 == null) {
                                List list = this.A06;
                                List list2 = sr8.A06;
                                if (list != null ? list.equals(list2) : list2 == null) {
                                    SUX sux = this.A03;
                                    SUX sux2 = sr8.A03;
                                    if (sux == null) {
                                        if (sux2 == null) {
                                        }
                                    } else if (sux.equals(sux2)) {
                                        return true;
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
        long j = this.A00;
        int i = (1000003 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.A01;
        int iA00 = (((((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ AnonymousClass001.A00(this.A02)) * 1000003) ^ AnonymousClass001.A00(this.A04)) * 1000003) ^ C18P.A05(this.A05)) * 1000003;
        List list = this.A06;
        return ((iA00 ^ (list == null ? 0 : list.hashCode())) * 1000003) ^ AbstractC93734aB.A02(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LogRequest{requestTimeMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", requestUptimeMs=");
        sbA0k.append(this.A01);
        sbA0k.append(", clientInfo=");
        sbA0k.append(this.A02);
        sbA0k.append(", logSource=");
        sbA0k.append(this.A04);
        sbA0k.append(", logSourceName=");
        sbA0k.append(this.A05);
        sbA0k.append(", logEvents=");
        sbA0k.append(this.A06);
        sbA0k.append(", qosTier=");
        return AbstractC165637oT.A0v(this.A03, sbA0k);
    }
}
