package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* loaded from: classes8.dex */
public final class J9W {
    public Integer A00;
    public Integer A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9W) {
                J9W j9w = (J9W) obj;
                if (this.A00 != j9w.A00 || this.A01 != j9w.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        Integer num = this.A00;
        int iA03 = C18Q.A03(num, 1 - num.intValue() != 0 ? "COMPOSER" : "COMPOSER_PLUS") * 31;
        Integer num2 = this.A01;
        switch (num2.intValue()) {
            case 1:
                str = "GROUP";
                break;
            case 2:
                str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                break;
            default:
                str = "ONE_TO_ONE";
                break;
        }
        return iA03 + C18Q.A03(num2, str);
    }

    public String toString() {
        String str;
        Integer num = this.A00;
        String str2 = num != null ? 1 - num.intValue() != 0 ? "COMPOSER" : "COMPOSER_PLUS" : StrictModeDI.empty;
        Integer num2 = this.A01;
        if (num2 != null) {
            switch (num2.intValue()) {
                case 1:
                    str = "GROUP";
                    break;
                case 2:
                    str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    break;
                default:
                    str = "ONE_TO_ONE";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        return AbstractC36439HSu.A0s("MetaAIPromptSheetLoggingParams(entryPoint=", str2, ", threadType=", str);
    }
}
