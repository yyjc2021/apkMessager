package p000X;

import android.telephony.PhoneNumberUtils;

/* loaded from: classes9.dex */
public final class O18 implements OV5 {
    @Override // p000X.OV5
    public String AVS(String str, String str2) {
        C24750yX.A0G(str2, 1);
        return PhoneNumberUtils.formatNumberToE164(str, str2);
    }
}
