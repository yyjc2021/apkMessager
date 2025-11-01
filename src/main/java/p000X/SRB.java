package p000X;

import java.util.Map;

/* loaded from: classes11.dex */
public final class SRB extends AbstractC57227SjE {
    public long A00;
    public long A01;
    public TGZ A02;
    public Integer A03;
    public String A04;
    public Map A05;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC57227SjE) {
                SRB srb = (SRB) ((AbstractC57227SjE) obj);
                if (this.A04.equals(srb.A04)) {
                    Integer num = this.A03;
                    Integer num2 = srb.A03;
                    if (num != null ? num.equals(num2) : num2 == null) {
                        if (!this.A02.equals(srb.A02) || this.A00 != srb.A00 || this.A01 != srb.A01 || !this.A05.equals(srb.A05)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = (((((1000003 ^ this.A04.hashCode()) * 1000003) ^ AnonymousClass001.A00(this.A03)) * 1000003) ^ this.A02.hashCode()) * 1000003;
        long j = this.A00;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.A01;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.A05.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EventInternal{transportName=");
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC22351AkC.A00(89));
        sbA0k.append(this.A03);
        sbA0k.append(", encodedPayload=");
        sbA0k.append(this.A02);
        sbA0k.append(", eventMillis=");
        sbA0k.append(this.A00);
        sbA0k.append(", uptimeMillis=");
        sbA0k.append(this.A01);
        sbA0k.append(", autoMetadata=");
        return AbstractC165637oT.A0v(this.A05, sbA0k);
    }
}
