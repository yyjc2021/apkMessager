package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.MEe */
/* loaded from: classes9.dex */
public final class C46532MEe extends MNI {
    public MGA A00;
    public Integer A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46532MEe) {
                C46532MEe c46532MEe = (C46532MEe) obj;
                if (this.A00 != c46532MEe.A00 || this.A01 != c46532MEe.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA06 = C18N.A06(this.A00);
        int iIntValue = this.A01.intValue();
        switch (iIntValue) {
            case 1:
                str = "BIOMETRIC_VERIFIED";
                break;
            case 2:
                str = "DEVICE_VERIFIED";
                break;
            default:
                str = "UNAVAILABLE";
                break;
        }
        return iA06 + str.hashCode() + iIntValue;
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AuthenticationSuccess(userVerificationResult=");
        sbA0k.append(this.A00);
        sbA0k.append(", userVerificationType=");
        Integer num = this.A01;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "BIOMETRIC_VERIFIED";
                    break;
                case 2:
                    str = "DEVICE_VERIFIED";
                    break;
                default:
                    str = "UNAVAILABLE";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        return AbstractC22360AkL.A0t(str, sbA0k);
    }
}
