package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes11.dex */
public final class SRD extends AbstractC56860SZc {
    public final long A00;
    public final Integer A01;

    public SRD(Integer num, long j) {
        this.A01 = num;
        this.A00 = j;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "TRANSIENT_ERROR";
            case 2:
                return "FATAL_ERROR";
            case 3:
                return "INVALID_PAYLOAD";
            default:
                return "OK";
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC56860SZc) {
                SRD srd = (SRD) ((AbstractC56860SZc) obj);
                if (!this.A01.equals(srd.A01) || this.A00 != srd.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return ((1000003 ^ (A00(num).hashCode() + num.intValue())) * 1000003) ^ C18O.A00(this.A00);
    }

    public String toString() {
        Integer num = this.A01;
        return AbstractC10760Rg.A11("BackendResponse{status=", num != null ? A00(num) : StrictModeDI.empty, ", nextRequestWaitMillis=", "}", this.A00);
    }
}
