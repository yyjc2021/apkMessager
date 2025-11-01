package p000X;

import java.util.Arrays;

/* loaded from: classes11.dex */
public final class SR7 extends AbstractC57714Sto {
    public long A00;
    public long A01;
    public long A02;
    public AbstractC57716Stq A03;
    public Integer A04;
    public String A05;
    public byte[] A06;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC57714Sto) {
                SR7 sr7 = (SR7) ((AbstractC57714Sto) obj);
                if (this.A00 == sr7.A00) {
                    Integer num = this.A04;
                    Integer num2 = sr7.A04;
                    if (num != null ? num.equals(num2) : num2 == null) {
                        if (this.A01 == sr7.A01 && Arrays.equals(this.A06, sr7.A06)) {
                            String str = this.A05;
                            String str2 = sr7.A05;
                            if (str != null ? str.equals(str2) : str2 == null) {
                                if (this.A02 == sr7.A02) {
                                    AbstractC57716Stq abstractC57716Stq = this.A03;
                                    AbstractC57716Stq abstractC57716Stq2 = sr7.A03;
                                    if (abstractC57716Stq == null) {
                                        if (abstractC57716Stq2 == null) {
                                        }
                                    } else if (abstractC57716Stq.equals(abstractC57716Stq2)) {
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
        int iA00 = (((1000003 ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ AnonymousClass001.A00(this.A04)) * 1000003;
        long j2 = this.A01;
        int iHashCode = (((((iA00 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.A06)) * 1000003) ^ C18P.A05(this.A05)) * 1000003;
        long j3 = this.A02;
        return ((iHashCode ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ AbstractC93734aB.A02(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LogEvent{eventTimeMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", eventCode=");
        sbA0k.append(this.A04);
        sbA0k.append(", eventUptimeMs=");
        sbA0k.append(this.A01);
        sbA0k.append(", sourceExtension=");
        AbstractC56225RyY.A1L(sbA0k, this.A06);
        sbA0k.append(", sourceExtensionJsonProto3=");
        sbA0k.append(this.A05);
        sbA0k.append(", timezoneOffsetSeconds=");
        sbA0k.append(this.A02);
        sbA0k.append(", networkConnectionInfo=");
        return AbstractC165637oT.A0v(this.A03, sbA0k);
    }
}
